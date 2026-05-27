/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.edu.uvpalmira.fpoe.logica;

import co.edu.uvpalmira.fpoe.jpalib.NonexistentEntityException;
import co.edu.uvpalmira.fpoe.modelo.Asignatura;
import java.util.List;
import java.sql.SQLIntegrityConstraintViolationException;
/**
 *
 * @author rodrigofigueroa
 */
public interface ILogica {
    
    public void crearAsignatura(Asignatura asignatura) throws SQLIntegrityConstraintViolationException, Exception;
    public void modificarAsignatura(Asignatura asignatura)throws NonexistentEntityException, Exception;
    public Asignatura buscarAsignatura (String codigo) throws SQLIntegrityConstraintViolationException;
    public List<Asignatura> buscarAsignatura() throws SQLIntegrityConstraintViolationException;
    
}
