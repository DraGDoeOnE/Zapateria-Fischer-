package com.example.zapateriafischer.model;

public abstract class Calzado {

    private String codigo;
    private String estado;
    private String marca;
    private String material;
    private String color;
    private int talla;

    //Cons vacio
    public Calzado() {
    }

    //Cons lleno
    public Calzado(String codigo, String estado, String marca, String material, String color, int talla) {
        this.codigo = codigo;
        this.estado = estado;
        this.marca = marca;
        this.material = material;
        this.color = color;
        this.talla = talla;
    }

    //GGSS
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getTalla() {
        return talla;
    }

    public void setTalla(int talla) {
        this.talla = talla;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

//metos astactos
    public abstract double calcularValorAlto();

    public abstract double calcularValorBajo();

    public abstract double calculoTotal();









}
