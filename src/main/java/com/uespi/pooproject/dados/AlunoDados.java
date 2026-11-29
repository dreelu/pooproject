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


/**
 *
 * @author CTU
 */
public class AlunoDados {

    public ArrayList<Aluno> alunosLista = new ArrayList();
    public Utils u = new Utils();

    public void salvarAluno(Aluno a) {
        SessionFactory factory = HibernateUtil.getSessionFactory();
        
        for (Aluno al : alunosLista) {
            if (al.getMatricula() == a.getMatricula()) {
                throw new InputMismatchException("Um aluno com essa matrícula já foi cadastrado.");
            }
        }
        
        Transaction transaction = null;

        try (Session session = factory.openSession()) {
            transaction = session.beginTransaction();

            session.persist(a);

            transaction.commit();

            alunosLista.add(a); // Apenas salva o aluno localmente quando o mesmo é adicionado no banco de dados

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
                e.printStackTrace();
            }
        }
       
    }
 
    public boolean excluirAluno(int matricula) {
        for (int i = 0; i < alunosLista.size(); i++) {
            if (alunosLista.get(i).getMatricula() == matricula) {
                alunosLista.remove(i);
                return true;
            }
        }

        return false;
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
            
            System.out.println(a.getIdade());
           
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
            linhas.add("CPF: " + a.getCPF());
            linhas.add("Telefone: " + a.getTelefone());
            linhas.add("----------");
        }
        
        return String.join("\n", linhas);
    }

    public int tamanho() {
        return alunosLista.size();
    }
    

}
