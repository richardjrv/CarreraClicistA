
package com.mycompany.carreraciclistica.clases;

public class Contrarrelojista extends Cliclista{
    // atributos
    private int velocidadMaxima;
    //constructor
    
    public Contrarrelojista(int velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }
    // metodos sset and get
    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(int velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }
    public String imrpimirTipo(){
        return "";
    }
}
