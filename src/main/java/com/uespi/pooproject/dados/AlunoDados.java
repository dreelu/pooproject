/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uespi.pooproject.dados;

import java.util.ArrayList;
import java.util.InputMismatchException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.uespi.pooproject.Bean.Aluno;
import com.uespi.pooproject.persistance.HibernateUtil;
import java.util.List;
import com.uespi.pooproject.utils.Utils;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ListIterator;

/**
 *
 * @author CTU
 */
public class AlunoDados {

    public List<Aluno> alunosLista = new ArrayList();
    public Utils u = new Utils();
    public RemocaoAlunoDAO rm = new RemocaoAlunoDAO();
    public SessionFactory factory = HibernateUtil.getSessionFactory();

    public void salvarAluno(Aluno a, int pos) {
        
        for (Aluno al : alunosLista) {
            if (al.getMatricula() == a.getMatricula()) {
                throw new InputMismatchException("Um aluno com essa matrícula já foi cadastrado.");
            }
        }
        
        Transaction transaction = null;

        try (Session session = factory.openSession()) {
            transaction = session.beginTransaction();

            session.persist(a); // Adiciona o aluno no banco de dados

            transaction.commit();

            // Apenas salva o aluno localmente quando o mesmo é adicionado no banco de dados
            if (pos == -1) { // Caso seja especificado posição
                alunosLista.add(a);
            } else if (pos >= 0){ // Caso não seja
                if (pos >= alunosLista.size()) alunosLista.add(a); 
                else alunosLista.add(pos, a);
            }
            

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback(); // Reverte a operação no banco de dados
                e.printStackTrace();
            }
        }
       
    }
 
    public boolean excluirAluno(Aluno a) {
        List lista = rm.removerAluno(alunosLista, a);
        
        Transaction transaction = null;
        
        try (Session session = factory.openSession()) {
            
            transaction = session.beginTransaction();
            
            session.remove(a); // Remove o aluno do banco de dados
            
            transaction.commit();
            
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback(); // Reverte a operação no banco de dados
                e.printStackTrace();
            }
        }
        
        
        if (lista == null) {
            return false;
        }
        else {
            alunosLista = lista;
            return true;
        }
    }

    public Aluno pesquisarAluno(int matricula) {
        for (Aluno a : alunosLista) {
            if (a.getMatricula() == matricula) {
                return a;
            }
        }
        return null;
    }
    
    public Aluno[] acharAlunosNovoVelho() {
        int idadeNovo = alunosLista.getFirst().getIdade();
        int idadeVelho = alunosLista.getFirst().getIdade();
        
        System.out.println(alunosLista.getFirst().getIdade());

        Aluno alunoNovo = null;
        Aluno alunoVelho = null;

        for (Aluno a : alunosLista) {
            if (a.getIdade() <= idadeNovo) {
                idadeNovo = a.getIdade();
                alunoNovo = a;
                
            }
            
            if (a.getIdade() >= idadeVelho) {
                idadeVelho = a.getIdade();
                alunoVelho = a;
            }
           
        }

        Aluno[] alunos = {alunoNovo, alunoVelho};
        return alunos;
    }
    
    public String listarAlunos() {
        List<String> linhas = new ArrayList<>();
        
        for (Aluno a : alunosLista) {
            String nascimento = u.DataParaString(a.getDataNasc());
        
            linhas.add("----------");
            linhas.add("Matrícula: " + a.getMatricula());
            linhas.add("Nome: " + a.getNome());
            linhas.add("Nascimento: " + nascimento);
            linhas.add("Idade " + a.getIdade());
            linhas.add("CPF: " + a.getCPF());
            linhas.add("Telefone: " + a.getTelefone());
            linhas.add("----------");
        }
        
        return String.join("\n", linhas);
    }

    public Aluno buscarAlunoPorPosicao(int posicao) {
        if (posicao < 0  || posicao > alunosLista.size()-1) {
            throw new ArrayIndexOutOfBoundsException("Posição inválida");
        }
        
        return alunosLista.get(posicao);
    }
    
    public boolean carregarAlunos() {
        try {
            Session session = factory.openSession();
        
            alunosLista = session.createQuery("FROM Aluno", Aluno.class).getResultList();
        
            session.close();
            return true;
            
        } catch (Exception e) {
            throw e;
        }

    }
    
    public boolean salvarCSV() {
        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("alunos.txt"))) {

            writer.write("Matricula,Nome,Data de Nascimento,Telefone,CPF");
            writer.newLine();

            for (Aluno aluno : alunosLista) {
                writer.write(
                    aluno.getMatricula() + ";" +
                    aluno.getNome() + ";" +
                    aluno.getDataNasc() + ";" +
                    aluno.getTelefone() + ";" +
                    aluno.getCPF()
                );

                writer.newLine();    
            }
            return true;
            

        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    public boolean atualizarAluno(int matricula, Aluno aSrc) {
        Aluno aTarg = pesquisarAluno(matricula);
        if (aTarg == null) {
            return false;
        }
        
        if (!aSrc.getNome().isBlank()) { aTarg.setNome(aSrc.getNome()); }
        if (!aSrc.getTelefone().isBlank()) { aTarg.setTelefone(aSrc.getCPF()); }
        if (!aSrc.getCPF().isBlank()) { aTarg.setCPF(aSrc.getCPF()); }
        if (aSrc.getDataNasc() != null) { aTarg.setDataNasc(aSrc.getDataNasc()); aTarg.setIdade(aSrc.getIdade()); }
        
        
        ListIterator<Aluno> li = alunosLista.listIterator();
        
        while (li.hasNext()) {
            Aluno a = li.next();
            
            if (a.getMatricula() == matricula) {
                li.set(aTarg);
                break;
            }
        }
                
        
        
        Transaction transaction = null;
        
        try (Session session = factory.openSession()) {
            transaction = session.beginTransaction();
            
            session.merge(aTarg);
                    
            transaction.commit();
            
            return true;
        } catch (Exception e) {
            if (transaction == null && transaction.isActive()) {
                transaction.rollback();
            }
            
            return false;
        }
    }
    
    public int tamanho() {
        return alunosLista.size();
    }
}
