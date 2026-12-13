package com.example.zapateriafischer.model;

public class Zapatilla extends Calzado implements Garantia{

    public static final String TIPO = "Zapatilla";
    private static final int PRECIO_BASE = 25000;
    private static final int RECARGO_USO = 10000;
    private static final int RECARGO_AMORTIGUACION = 8000;

    //Atributos
    private String tipoUso;
    private String amortiguacion;

    //Constructores
    public Zapatilla() {
    }

    public Zapatilla(String codigo, String estado, String marca, String material, String color, int talla, Cliente cliente, String tipoUso, String amortiguacion) {
        super(codigo, estado, marca, material, color, talla, cliente);
        setTipoUso(tipoUso);
        setAmortiguacion(amortiguacion);
    }

    public String getTipoUso() {
        return tipoUso;
    }

    public void setTipoUso(String tipoUso) {
        if (tipoUso == null || (!tipoUso.equals("Urbana")
                && !tipoUso.equals("Running")
                && !tipoUso.equals("Deportiva"))) {
            throw new IllegalArgumentException("Tipo de uso inválido.");
        }
        this.tipoUso = tipoUso;
    }

    public String getAmortiguacion() {
        return amortiguacion;
    }

    public void setAmortiguacion(String amortiguacion) {
        if (amortiguacion == null || (!amortiguacion.equals("Basica")
                && !amortiguacion.equals("Aire")
                && !amortiguacion.equals("Gel"))) {
            throw new IllegalArgumentException("Amortiguación inválida.");
        }
        this.amortiguacion = amortiguacion;
    }

    //metodos
    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calculoTotal() {
        int precio = PRECIO_BASE;
        if (tipoUso.equals("Running") || tipoUso.equals("Deportiva")) {
            precio += RECARGO_USO;
        }
        if (amortiguacion.equals("Aire") || amortiguacion.equals("Gel")) {
            precio += RECARGO_AMORTIGUACION;
        }
        return precio;
    }

    //se agrega garantia
    @Override
    public int calcularMesesGarantia() {
        return 6;
    }
}