/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uespi.pooproject.dados;

import com.uespi.pooproject.interfaces.AlunoDAO;
import com.uespi.pooproject.Bean.Aluno;
import java.util.List;

/**
 *
 * @author andre
 */
public class RemocaoAlunoDAO implements AlunoDAO {
    public List removerAluno(List alunos, Aluno a) {
        if (!alunos.contains(a)) {
            return null;
        }
        
        alunos.remove(a);
        return alunos;
    }
}
