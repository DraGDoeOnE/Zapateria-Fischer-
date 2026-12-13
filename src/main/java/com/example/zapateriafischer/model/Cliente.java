package com.example.zapateriafischer.model;

public class Cliente {

    //Atributos
    private String rut;
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String telefono;
    private String correo;

    //Cons vacio
    public Cliente() {
    }

    //Cons lleno modificado
    public Cliente(String rut, String nombres, String apellidoPaterno, String apellidoMaterno, String telefono, String correo) {
        setRut(rut);
        setNombres(nombres);
        setApellidoPaterno(apellidoPaterno);
        setApellidoMaterno(apellidoMaterno);
        setTelefono(telefono);
        setCorreo(correo);
    }

    //GG & SS
    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || !rut.trim().matches("^\\d{7,8}-[0-9Kk]$")) {
            throw new IllegalArgumentException("RUT inválido. Usa formato sin puntos y con guion (ej: 12345678-9 o 12345678-K).");
        }
        this.rut = rut.trim().toUpperCase();
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        if (nombres == null || nombres.isBlank()) {
            throw new IllegalArgumentException("Los nombres del cliente no pueden estar vacíos.");
        }
        this.nombres = nombres.trim();
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        if (apellidoPaterno == null || apellidoPaterno.isBlank()) {
            throw new IllegalArgumentException("El apellido paterno no puede estar vacío.");
        }
        this.apellidoPaterno = apellidoPaterno.trim();
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        if (apellidoMaterno == null || apellidoMaterno.isBlank()) {
            throw new IllegalArgumentException("El apellido materno no puede estar vacío.");
        }
        this.apellidoMaterno = apellidoMaterno.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.trim().matches("^\\d{9}$")) {
            throw new IllegalArgumentException("El teléfono debe tener exactamente 9 dígitos numéricos.");
        }
        this.telefono = telefono.trim();
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || !correo.trim().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Correo electrónico inválido (ej: ejemplo@gmail.com).");
        }
        this.correo = correo.trim();
    }

    //to String
    @Override
    public String toString() {
        return "Cliente{" +
                "rut='" + rut + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidoPaterno='" + apellidoPaterno + '\'' +
                ", apellidoMaterno='" + apellidoMaterno + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                '}';
    }
}