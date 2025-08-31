package ar.edu.unlu.poo.labo1.artefactos;

public class Artefacto {
  private String nombre;
  private int poder;
  private String tipo;

  public Artefacto(String unNombre, int cantidadDePoder, String unTipo) {
    nombre = unNombre;
    poder = cantidadDePoder;
    tipo = unTipo;
  }

  public String getNombre() {
    return nombre;
  }

  public int getPoder() {
    return poder;
  }
}
