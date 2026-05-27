/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package co.edu.uvpalmira.fpoe.persistencia;

import co.edu.uvpalmira.fpoe.modelo.Asignatura;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.junit.Assert;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author rodrigofigueroa
 */
public class AsignaturaDAOTest {

    private AsignaturaDAO asignaturaDAO;
    private Long id;

    public AsignaturaDAOTest() {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("persistence");
        this.asignaturaDAO = new AsignaturaDAO(emf);

    }

    /**
     * Test of buscarPorCodigo method, of class AsignaturaDAO.
     */
    @Test
    public void testBuscarPorCodigo() {
        try {
            System.out.println("insertar");

            Asignatura asig = new Asignatura("750014C", "FPOE", (byte) 3, (byte) 3);
            asignaturaDAO.create(asig);
            this.id = asig.getId();
            System.out.println(this.id);
            Assert.assertNotNull(asig.getId());
            
            System.out.println("Buscar");
            asig = null;
            asig = asignaturaDAO.buscarPorCodigo("750014C");
            Assert.assertEquals(id, asig);

            //System.out.println("buscarPorCodigo");
            //String codigo = "";
            //AsignaturaDAO instance = null;
            //Asignatura expResult = null;
            //Asignatura result = instance.buscarPorCodigo(codigo);
            //assertEquals(expResult, result);
            // TODO review the generated test code and remove the default call to fail.
            //fail("The test case is a prototype.");
        } catch (Exception ex) {
            Logger.getLogger(AsignaturaDAOTest.class.getName()).log(Level.SEVERE, null, ex);
            fail();

        }
    }
}
