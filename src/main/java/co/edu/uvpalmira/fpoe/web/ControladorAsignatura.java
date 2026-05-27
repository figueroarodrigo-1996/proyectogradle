/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.web;

import co.edu.uvpalmira.fpoe.logica.ILogica;
import co.edu.uvpalmira.fpoe.modelo.Asignatura;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;

/**
 *
 * @author rodrigofigueroa
 */

    
@Named (value = "asignCtrl")
@SessionScoped
public class ControladorAsignatura implements Serializable {
    
    private Asignatura asignatura = new Asignatura ("750014C", "FPOE", (byte)3, (byte)3);

    @Inject
    private ILogica logica;
    public Asignatura getAsignatura() {
        return asignatura;
    }
    
    public void guardar() throws Exception{
        this.logica.crearAsignatura(this.asignatura);
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("la asignatura esta guardada"));
    }
    
    
}    
    
