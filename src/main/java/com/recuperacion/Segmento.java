package com.recuperacion;

public class Segmento {
    private Punto inicio;
    private Punto fin;

    public Segmento(Punto inicio, Punto fin) {
        this.inicio = inicio;
        this.fin = fin;
    }

    public Punto getInicio() {
        return inicio;
    }

    public void setInicio(Punto inicio) {
        this.inicio = inicio;
    }

    public Punto getFin() {
        return fin;
    }

    public void setFin(Punto fin) {
        this.fin = fin;
    }


    public double longitud() {
        double deltaX = fin.getX() - inicio.getX();
        double deltaY = fin.getY() - inicio.getY();
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }
}
