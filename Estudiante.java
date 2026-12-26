/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author javie
 */
public class Estudiante {
    
    String nombre; 
    String apellido;
    int cedula;
    String carrera;
    
    public void imprimir(){
        System.out.println("El nombre del estudiantes es: "+nombre);
        System.out.println("El apeliido del estudiante es: "+apellido);
        System.out.println("Su Cedula es: "+cedula);
        System.out.println("Su carrera es: "+carrera);
        System.out.println("\n");
    }
}
