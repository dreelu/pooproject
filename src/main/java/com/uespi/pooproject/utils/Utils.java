/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uespi.pooproject.utils;
import java.util.Date;
import java.util.Calendar;
import com.uespi.pooproject.Bean.Aluno;

/**
 *
 * @author andre
 */
public class Utils {
    public Date StringParaData(String data) {
        
        
        if (data.isBlank() || data.isEmpty()) return null;
        
        try {
            String[] partes = data.split("/"); // Divide a sting recebidad de data sempre que encontra uma barra

                    // Armazena cada parte da string dividida em uma posição do array pertes
            int dia = Integer.parseInt(partes[0]);
            int mes = Integer.parseInt(partes[1]);
            int ano = Integer.parseInt(partes[2]);

                    //Cria um objeto da classe calendário
            Calendar calendario = Calendar.getInstance();

            calendario.setLenient(false); // Desativa a correção automática de datas
            calendario.set(ano, mes - 1, dia); // define da data baseada nas partes dividas que foram armazenadas

            return calendario.getTime(); // Retorna um objeto do tipo date

        } catch (Exception e) {
            throw new IllegalArgumentException("Data inválida!");
        }
    }
    
    public String DataParaString(Date data) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(data);

        String nascimento = String.format("%02d/%02d/%d",
                cal.get(Calendar.DAY_OF_MONTH),
                cal.get(Calendar.MONTH) + 1,
                cal.get(Calendar.YEAR));
       
        return nascimento;
    } 
    
    public int calcularIdade(Date data) {
        
        if (data == null) return 0;
        
        try {
            Calendar calNascimento = Calendar.getInstance();
            calNascimento.setTime(data);
        
            Calendar calHoje = Calendar.getInstance();

            int idade = calHoje.get(Calendar.YEAR) - calNascimento.get(Calendar.YEAR);
        
            if (calHoje.get(Calendar.MONTH) < calNascimento.get(Calendar.MONTH)
                || (calHoje.get(Calendar.MONTH) == calNascimento.get(Calendar.MONTH)
                && calHoje.get(Calendar.DAY_OF_MONTH) < calNascimento.get(Calendar.DAY_OF_MONTH))) {
                    idade--;
                }
            
            return idade;
        } catch (Exception e) {
            throw new IllegalArgumentException("Data inválida!");
        }
    }
    
    public String limparString(String s) {
        return s.replaceAll("[.()\\-]", "");
    }
}
