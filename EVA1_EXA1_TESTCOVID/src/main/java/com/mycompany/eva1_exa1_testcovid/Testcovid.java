/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eva1_exa1_testcovid;

/**
 *
 * @author bisonte
 */
public class Testcovid {
    private int edad;
    private String cronico;
    private double peso;
    private double estatura;
    
    public Testcovid(int edad, String cronico, double peso, double estatura){
this.edad = edad;
this.cronico = cronico;
this.peso = peso;
this.estatura = estatura;
}
    
    public int getEdad(){
    return edad;
    }
    
    public void setEdad(int valor){
    edad = valor;
    }
    
        public String getCronico(){
    return cronico;
    }
        
    public void setCronico(String valor){
    cronico = valor;
    }
    
        public double getPeso(){
    return peso;
    }
        
    public void setPeso(double valor){
    peso = valor;
    }
    
        public double getEstatura(){
    return estatura;
    }
        
    public void setEstatura(double valor){
    estatura = valor;
    }
    
    public void calcularPersonaRiesgo(){
   if(this.edad >= 65){
   if(cronico.equals("si")){
   calcularIMC();
       System.out.println("----------------------------");
       System.out.println("PERSONA DE RIESGO");
   }   
   }else
       System.out.println("PERSONA SIN RIESGO");
   
    }
    
    private void calcularIMC(){
    double valor;
    valor = (this.peso) / (estatura * estatura);
        System.out.println(valor);
    }
    
    public void imprimirDatos(){
        System.out.println("Su edad es de: " + this.edad);
        System.out.println("Tiene una enfermedad cronica? " + this.cronico);
        System.out.println("Su peso es de: " + this.peso);
        System.out.println("Su estatura es de: " + this.estatura);
        System.out.println("--------IMC--------");
        System.out.print("Su IMC es de: ");
        calcularPersonaRiesgo();
        
    }
}
