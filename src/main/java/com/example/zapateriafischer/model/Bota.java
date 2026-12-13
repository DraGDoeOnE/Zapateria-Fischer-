package com.example.zapateriafischer.model;

public class Bota extends Calzado implements Garantia {

    public static final String TIPO = "Bota";
    private static final int PRECIO_BASE = 45000;
    private static final int RECARGO_IMPERMEABLE = 10000;
    private static final int RECARGO_CANA_ALTA = 8000;

    //Atributos
    private String alturaCana; //alturacaña
    private boolean impermeable;

    //Contructor
    public Bota() {
    }

    public Bota(String codigo, String estado, String marca, String material, String color, int talla, Cliente cliente, String alturaCana, boolean impermeable) {
        super(codigo, estado, marca,material, color, talla, cliente);
        setAlturaCana(alturaCana);
        this.impermeable = impermeable;
    }

    //GG & SS
    public String getAlturaCana() {
        return alturaCana;
    }

    public void setAlturaCana(String alturaCana) {
        if (alturaCana == null) {
            throw new IllegalArgumentException("La altura de caña no puede estar vacia.");
        }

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
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calculoTotal() {
        int precio = PRECIO_BASE;
        if (impermeable) {
            precio += RECARGO_IMPERMEABLE;
        }
        if (alturaCana.equals("Alta")) {
            precio += RECARGO_CANA_ALTA;
        }
        return precio;
    }

    //se agrega garantia
    @Override
    public int calcularMesesGarantia() {
        return 12;
    }
}