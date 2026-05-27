/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.modelo;

import java.time.LocalDateTime;

/**
 *
 * @author rodrigofigueroa
 */
public class Matricula {
    
    private LocalDateTime realizada;
    private LocalDateTime cancelada;
    private Curso curso;

    public Matricula(LocalDateTime realizada, LocalDateTime cancelada, Curso curso) {
        this.realizada = realizada;
        this.cancelada = cancelada;
        this.curso = curso;
    }
    
    
    
}
