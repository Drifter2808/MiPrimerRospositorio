package com.mx.Celular;

public class Celular {
	private String Marca;
	private String Modelo;
	private String Color;
	private int imei;
	private String procesador;
	private int precios;
	
	public Celular() {
		
	}

	public Celular(String marca, String modelo, String color, int imei, String procesador, int precios) {
		super();
		this.Marca = marca;
		this.Modelo = modelo;
		this.Color = color;
		this.imei = imei;
		this.procesador = procesador;
		this.precios = precios;
	}

	public String getMarca() {
		return Marca;
	}

	public void setMarca(String marca) {
		Marca = marca;
	}

	public String getModelo() {
		return Modelo;
	}

	public void setModelo(String modelo) {
		Modelo = modelo;
	}

	public String getColor() {
		return Color;
	}

	public void setColor(String color) {
		Color = color;
	}

	public int getImei() {
		return imei;
	}

	public void setImei(int imei) {
		this.imei = imei;
	}

	public String getProcesador() {
		return procesador;
	}

	public void setProcesador(String procesador) {
		this.procesador = procesador;
	}

	public int getPrecios() {
		return precios;
	}

	public void setPrecios(int precios) {
		this.precios = precios;
	}

	@Override
	public String toString() {
		return "Celular [Marca=" + Marca + ", Modelo=" + Modelo + ", Color=" + Color + ", imei=" + imei
				+ ", procesador=" + procesador + ", precios=" + precios + "]\n";
	}
	
	
	
}
