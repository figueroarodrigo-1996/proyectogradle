/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.modelo;

import java.util.List;
/**
 *
 * @author rodrigofigueroa
 */
public class Curso {
    
    private short grupo;
    private short totalCupos;
    private Periodo periodo;
    private Docente docente;
    private Asignatura asignatura;
    private List<Horario> horario;
    private List<Cupo> cupo;

    public Curso(short grupo, short totalCupos, Periodo periodo, Docente docente, Asignatura asignatura, List<Horario> horario, List<Cupo> cupo) {
        this.grupo = grupo;
        this.totalCupos = totalCupos;
        this.periodo = periodo;
        this.docente = docente;
        this.horario = horario;
        this.cupo = cupo;
        this.asignatura = asignatura;
    }

    
    
}
