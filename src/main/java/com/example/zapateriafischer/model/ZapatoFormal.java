package com.example.zapateriafischer.model;

public class ZapatoFormal extends Calzado implements Garantia {

    public static final String TIPO = "ZapatoFormal";
    private static final int PRECIO_BASE = 35000;
    private static final int RECARGO_CUERO = 15000;
    private static final int RECARGO_POR_CM = 2000;

    //Atributos
    private String tipoCierre;
    private int alturaTaco;

    //contructor
    public ZapatoFormal() {
    }

    public ZapatoFormal(String codigo, String estado, String marca, String material, String color, int talla, Cliente cliente, String tipoCierre, int alturaTaco) {
        super(codigo, estado, marca,material, color, talla, cliente);
        setTipoCierre(tipoCierre);
        setAlturaTaco(alturaTaco);
    }

    //GG & SS
    public String getTipoCierre() {
        return tipoCierre;
    }

    public void setTipoCierre(String tipoCierre) {
        if (tipoCierre == null || (!tipoCierre.equals("Cordones")
                && !tipoCierre.equals("Hebilla")
                && !tipoCierre.equals("Sin cordones"))) {
            throw new IllegalArgumentException("Tipo de cierre inválido.");
        }
        this.tipoCierre = tipoCierre;
    }

    public int getAlturaTaco() {
        return alturaTaco;
    }

    public void setAlturaTaco(int alturaTaco) {
        if (alturaTaco < 1 || alturaTaco > 8) {
            throw new IllegalArgumentException("La altura del taco debe estar entre 1 y 8 cm.");
        }
        this.alturaTaco = alturaTaco;
    }

    //Metodos
    @Override
    public String getTipo() {
        return TIPO;
    }

    public double calculoTotal() {
        int precio = PRECIO_BASE;
        if (getMaterial().equals("Cuero")) {
            precio += RECARGO_CUERO;
        }
        if (alturaTaco > 3) {
            precio += (alturaTaco - 3) * RECARGO_POR_CM;
        }
        return precio;
    }

    //se agrega garantia
    @Override
    public int calcularMesesGarantia() {
        return 6;
    }
}