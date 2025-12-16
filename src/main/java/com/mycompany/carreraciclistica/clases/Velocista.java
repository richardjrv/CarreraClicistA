
package com.mycompany.carreraciclistica.clases;


public class Velocista extends Ciclista{
    // atributos
    private double potenciaPromedio;// vatios
    private double velocidadPromedio;// km/h
    //
    // constructor
    public Velocista(double potenciaPromedio,double velocidadPromedio,int identificador, String nombreCiclista ) {
        super(int identificador, String nombreCiclista);
        this.potenciaPromedio = potenciaPromedio;
        this.velocidadPromedio = velocidadPromedio;
    }
    // metodos set y get
    public double getPotenciaPromedio() {
        return potenciaPromedio;
    }

    public void setPotenciaPromedio(double potenciaPromedio) {
        this.potenciaPromedio = potenciaPromedio;
    }

    public double getVelocidadPromedio() {
        return velocidadPromedio;
    }

    public void setVelocidadPromedio(double velocidadPromedio) {
        this.velocidadPromedio = velocidadPromedio;
    }
    // metodos abstractos
    @Override
    public  String imprimirTipo();
    
}
