/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.modelo;

/**
 *
 * @author rodrigofigueroa
 */
public class Estudiante extends Persona {
    
    private long codigo;
    private Programa programa;

    public Estudiante(long codigo, Persona persona, Programa programa, long nuip, String nombres, String apellidos, Genero genero) {
        super(nuip, nombres, apellidos, genero);
        this.codigo = codigo;
        this.programa = programa;
    }
    
    
    
}
