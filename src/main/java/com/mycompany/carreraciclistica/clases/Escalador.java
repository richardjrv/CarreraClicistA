
package com.mycompany.carreraciclistica.clases;


public class Escalador extends Ciclista{
    // atributos
    private float aceleracionPromedioSubida;
    private float gradoRampaSoportada;
    // constructor

    public Escalador(float aceleracionPromedioSubida, float gradoRampaSoportada,int identificador, String nombreCiclista) {
        super(int identificador, String nombreCiclista);
        this.aceleracionPromedioSubida = aceleracionPromedioSubida;
        this.gradoRampaSoportada = gradoRampaSoportada;
    }
    // metodos set y get

    public float getAceleracionPromedioSubida() {
        return aceleracionPromedioSubida;
    }

    public void setAceleracionPromedioSubida(float aceleracionPromedioSubida) {
        this.aceleracionPromedioSubida = aceleracionPromedioSubida;
    }

    public float getGradoRampaSoportada() {
        return gradoRampaSoportada;
    }

    public void setGradoRampaSoportada(float gradoRampaSoportada) {
        this.gradoRampaSoportada = gradoRampaSoportada;
    }
        public String imrpimirTipo(){
        return "";
    }
}
