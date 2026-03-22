/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package promediotresnotas;

/**
 *
 * @author PC-ENV
 */
public class PromedioTresNotas {
    // Método que calcula el promedio
    public static double calcularPromedio(double n1, double n2, double n3) {
    double promedio = (n1 + n2 + n3) / 3;
    return promedio;
    }
    
    public static void main(String[] args) {
    
    double nota1 = 8.0; 
    double nota2 = 9.0;
    double nota3 = 10.0;
    
    double resultado = calcularPromedio(nota1, nota2, nota3);
    
    System.out.println("El promedio es:" + resultado);
    }  
}
