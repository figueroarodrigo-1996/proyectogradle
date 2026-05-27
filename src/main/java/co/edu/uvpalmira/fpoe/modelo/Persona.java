/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.modelo;

/**
 *
 * @author rodrigofigueroa
 */
public class Persona {
    
    private long nuip;
    private String nombres;
    private String apellidos;
    private Genero genero;

    public Persona(long nuip, String nombres, String apellidos, Genero genero) {
        this.nuip = nuip;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.genero = genero;
    }
    
    
    
}
