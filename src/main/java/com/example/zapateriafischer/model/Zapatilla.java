package com.example.zapateriafischer.model;

public class Zapatilla extends Calzado implements Garantia{

//Atributos
    private boolean tipoUso,nivelAmortiguacion;
    private static final double precio = 25000;

//Constructores

    public Zapatilla(String codigo, String estado, String marca, String material, String color, int talla, boolean tipoUso, boolean nivelAmortiguacion) {
        super(codigo, estado, marca, material, color, talla);
        this.tipoUso = tipoUso;
        this.nivelAmortiguacion = nivelAmortiguacion;
    }

    public Zapatilla(boolean tipoUso, boolean nivelAmortiguacion) {
        this.tipoUso = tipoUso;
        this.nivelAmortiguacion = nivelAmortiguacion;
    }
    //metodo
    // El metodo zapatilla (deportiva) bien el precio base de la zapatilla es $25 mil pesos
    // se suman $10 mill pesos si el uso es Running o Deportiva
    @Override
    public double calcularValorAlto() {
        if(tipoUso){
            return 10000;
        }
        return 0;
    }
    //$8 mil pesos si le ponen amortiguacion los cuales son Aire o gel
    @Override
    public double calcularValorBajo() {
        if(nivelAmortiguacion){
            return 8000;
        }
        return 0;
    }
    //ahora juntamos los dos metodos en uno
    @Override
    public double calculoTotal() {
        return precio + calcularValorAlto() + calcularValorBajo();
    }
    //se arregla el impelemto
    @Override
    public int calcularMesesGarantia() {
        return 6;
    }
}
