package com.example.zapateriafischer.model;

public class ZapatoFormal extends Calzado implements Garantia {
private static final double precio =35000;

private boolean tipoCierre;
private int alturaTacoCm;
//contructor


    public ZapatoFormal(boolean tipoCierre, int alturaTacoCm) {
        this.tipoCierre = tipoCierre;
        this.alturaTacoCm = alturaTacoCm;
    }

    public ZapatoFormal(String codigo, String estado, String marca, String material, String color, int talla, boolean tipoCierre, int alturaTacoCm) {
        super(codigo, estado, marca, material, color, talla);
        this.tipoCierre = tipoCierre;
        setAlturaTacoCm(alturaTacoCm);
    }
    //GGSS

    public boolean isTipoCierre() {
        return tipoCierre;
    }

    public void setTipoCierre(boolean tipoCierre) {
        this.tipoCierre = tipoCierre;
    }

    public int getAlturaTacoCm() {
        return alturaTacoCm;
    }

    public void setAlturaTacoCm(int alturaTacoCm) {
        if (alturaTacoCm < 1 || alturaTacoCm > 8) {
            throw new IllegalArgumentException("Los cm no pueden menores a 1 ni mayores a 8 ni nulos");
        }
        this.alturaTacoCm = alturaTacoCm;
    }

    //Metodos
    @Override
    public double calcularValorAlto() {
    if(tipoCierre){
        return 15000;
    }
        return 0;
    }

   @Override
   public double calcularValorBajo() {
       if (alturaTacoCm == 4) {
           return 2000;
       }
       if (alturaTacoCm == 5) {
           return 4000;
       }
       if (alturaTacoCm == 6) {
           return 6000;
       }
       if (alturaTacoCm == 7) {
           return 8000;
       }
       if (alturaTacoCm == 8) {
           return 10000;
       }
       return 0; 
   }

    public double calculoTotal() {
        return precio + calcularValorAlto() + calcularValorBajo();
    }
    //se arregla el impelemto
    @Override
    public int calcularMesesGarantia() {
        return 6;
    }
}
