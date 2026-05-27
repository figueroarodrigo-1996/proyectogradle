/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.modelo;
import java.time.Month;
import java.time.Year;
/**
 *
 * @author rodrigofigueroa
 */
public class Periodo {
    
    private Month mesInicio;
    private Month mesFin;
    private Year anioInicio;
    private Year anioFin;

    public Periodo(Month mesInicio, Month mesFin, Year anioInicio, Year anioFin) {
        this.mesInicio = mesInicio;
        this.mesFin = mesFin;
        this.anioInicio = anioInicio;
        this.anioFin = anioFin;
    }
    
    
        
}
