/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author javie
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //mi primer poreyecto
        
        Estudiante a1 = new Estudiante();
        a1.nombre  = "Mario";
        a1.apellido = "Palma";
        a1.cedula = 1234567890;
        a1.carrera = "Software";
        
        a1.imprimir();
        
        Maestro m1 = new Maestro();
        m1.nombre = "Esteban";
        m1.sueldo = 455.67;
        
        m1.imprimir();
    }
    
}
