package com.example.zapateriafischer.model;

public abstract class Calzado {

    private String codigo;
    private String estado;
    private String marca;
    private String material;
    private String color;
    private int talla;
    private Cliente cliente;

    //Cons vacio
    public Calzado() {
    }

    //Cons lleno
    protected Calzado(String codigo, String estado, String marca, String material, String color, int talla, Cliente cliente) {
        if (codigo == null || !codigo.trim().matches("^ZAP-\\d{4}$")){
            throw new IllegalArgumentException("El codigo debe tener el formato ZAP-0000.");
        }
        this.codigo = codigo.trim().toUpperCase();
        setEstado(estado);
        setMarca(marca);
        setTalla(talla);
        setColor(color);
        setMaterial(material);
        setCliente(cliente);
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
        if (talla < 30 || talla > 46) {
            throw new IllegalArgumentException("La talla debe estar entre 30 y 46.");
        }
        this.talla = talla;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (color == null || (!color.equals("Negro")
                && !color.equals("Blanco")
                && !color.equals("Cafe")
                && !color.equals("Azul")
                && !color.equals("Gris")
                && !color.equals("Rojo"))) {
            throw new IllegalArgumentException("Color inválido.");
        }
        this.color = color;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        if (material == null || (!material.equals("Cuero")
                && !material.equals("Sintetico")
                && !material.equals("Tela"))) {
            throw new IllegalArgumentException("Material inválido.");
        }
        this.material = material;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || (!marca.equals("Generica")
                && !marca.equals("Nacional")
                && !marca.equals("Reconocida"))) {
            throw new IllegalArgumentException("Marca inválida.");
        }
        this.marca = marca;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || (!estado.equals("Solicitado")
                && !estado.equals("En preparacion")
                && !estado.equals("Listo para retiro")
                && !estado.equals("Entregado"))) {
            throw new IllegalArgumentException("Estado inválido.");
        }
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Debe asociar un cliente al pedido.");
        }
        this.cliente = cliente;
    }

    //metos astactos
    public abstract String getTipo();

    public abstract double calcularValorAlto();

    public abstract double calcularValorBajo();

    public abstract double calculoTotal();









}
