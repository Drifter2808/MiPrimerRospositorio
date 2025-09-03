package com.mx.Autobuses;

public class Autobus {
	private String marca;
    private String modelo;
    private int capacidadPasajeros;
    private String color;

    public Autobus() {
    	
    }
    
    public Autobus(String marca, String modelo, int capacidadPasajeros, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.capacidadPasajeros = capacidadPasajeros;
        this.color = color;
    }

    
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

	@Override
	public String toString() {
		return "Autobus [marca=" + marca + ", modelo=" + modelo + ", capacidadPasajeros=" + capacidadPasajeros
				+ ", color=" + color + "]\n";
	}
    
}
