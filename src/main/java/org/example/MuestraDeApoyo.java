package org.example;

public class MuestraDeApoyo {

  public int valor;

  public MuestraDeApoyo(int valor) {
    validarMuestraDeApoyo(valor);
    this.valor = valor;
  }

  public int getMuestraDeApoyo() {
    return valor;
  }

  public void validarMuestraDeApoyo(int valor) {
    if (valor > 10 || valor < 1) {
      throw new IllegalArgumentException("No es un valor entre 1 y 10");
    }
  }

}
