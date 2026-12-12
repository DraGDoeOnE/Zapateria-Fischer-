package com.example.zapateriafischer.model;

public class Bota extends Calzado implements Garantia {

    private String alturaCana; //alturacaña
    private boolean impermeable;
    private static final double precio = 45000;

    //contructor


    public Bota(String alturaCana, boolean impermeable) {
        this.alturaCana = alturaCana;
        this.impermeable = impermeable;
    }

    public Bota(String codigo, String estado, String marca, String material, String color, int talla, String alturaCana, boolean impermeable) {
        super(codigo, estado, marca, material, color, talla);
        this.alturaCana = alturaCana;
        this.impermeable = impermeable;
    }
//GGSS
    public String getAlturaCana() {
        return alturaCana;
    }

    public void setAlturaCana(String alturaCana) {
        boolean valida = alturaCana.equalsIgnoreCase("Baja")
                || alturaCana.equalsIgnoreCase("Media")
                || alturaCana.equalsIgnoreCase("Alta");

        if (!valida) {
            throw new IllegalArgumentException("Caña no válida: " + alturaCana);
        }

        this.alturaCana = alturaCana;
    }

    public boolean isImpermeable() {
        return impermeable;
    }

    public void setImpermeable(boolean impermeable) {
        this.impermeable = impermeable;
    }
    //METODOS
    @Override
    public double calcularValorAlto() {
        if(impermeable){
            return 10000;
        }
        return 0;
    }

    @Override
    public double calcularValorBajo() {
        if (alturaCana.equalsIgnoreCase("Alta")) {
            return 8000;
        }
        return 0;
    }

    @Override
    public double calculoTotal() {
        return precio + calcularValorAlto() + calcularValorBajo();
    }
    //se arregla el impelemto
    @Override
    public int calcularMesesGarantia() {
        return 12;
    }
}
