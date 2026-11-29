/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uespi.pooproject.Bean;

import java.util.Date;
import com.uespi.pooproject.utils.Utils;
import jakarta.persistence.*;
/**
 *
 * @author CTU
 */

@Entity
@Table(name = "aluno")
public class Aluno {
    public Aluno(){};
    
    @Transient
    final private Utils u = new Utils();
    
    // Atributos
    @Id
    private int matricula;
    
    @Column (
            name = "nome",
            nullable = false,
            length = 100
    )
    private String nome;
    
    @Temporal(TemporalType.DATE)
    @Column (
            name = "dataNascimento",
            nullable = false,
            length = 8    
    )
    private Date dataNascimento;
    
    @Column (
            name = "idade",
            nullable = false
    )
    private int idade;
            
    @Column (
            name = "telefone",
            nullable = false,
            length = 14
    )
    private String telefone;
    
    @Column (
            name = "cpf",
            nullable = false,
            length = 14
    )
    private String cpf; 
    
    // Getters
    public int getMatricula() { return matricula; }
    public String getNome() { return nome; }
    public Date getDataNasc() { return dataNascimento; }
    public String getTelefone() { return telefone; }
    public String getCPF() { return cpf; }
    public int getIdade() {return idade; }
    
    // Setters
    public void setMatricula(int matricula) { this.matricula = matricula; }
    public void setNome(String nome) { this.nome = nome; }
    public void setDataNasc(Date dataNascimento) { this.dataNascimento = dataNascimento; }
    public void setIdade(int idade) { this.idade = idade; }
    public void setTelefone(String telefone) { this.telefone = telefone; } 
    public void setCPF(String CPF) { this.cpf = CPF; }
    
    
    
}
