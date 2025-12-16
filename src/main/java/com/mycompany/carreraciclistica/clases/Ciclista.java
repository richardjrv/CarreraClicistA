
package com.mycompany.carreraciclistica.clases;


public abstract class Ciclista {
        // atributos privados
    private int identificador;
    private String nombreCiclista;
    private int tiempoAcumuladoDeCarrera = 0;
    // constructor

    public Ciclista(int identificador, String nombreCiclista) {
        this.identificador = identificador;
        this.nombreCiclista = nombreCiclista;
        
    }

    // metodos abstractos
    public abstract String imprimirTipo();
}
