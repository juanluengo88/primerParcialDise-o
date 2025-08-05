package org.example;

public class Mensaje {
  private String mensaje;
  private Canal usuario;
  public Mensaje(String mensaje, Canal usuario) {
    this.mensaje = mensaje;
    this.usuario = usuario;
  }

  public Canal getUsuario() {
    return usuario;
  }

  public String getMensaje() {
    return mensaje;
  }
}
