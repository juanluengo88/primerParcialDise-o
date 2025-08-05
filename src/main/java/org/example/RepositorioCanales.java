package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RepositorioCanales {

  private static final RepositorioCanales instancia = new RepositorioCanales();
  List<Canal> listaCanales;

  private RepositorioCanales() {
    listaCanales = new ArrayList<>();
  }

  public static RepositorioCanales getInstancia() {
    return instancia;
  }

  public void addCanal(Canal canal) {
    listaCanales.add(canal);
  }

  public List<Transmision> listarTransmisionesEnCurso() {
    return  listaCanales.stream().filter(Canal::transmitiendo).map(Canal::getTransmisionEnCurso).collect(Collectors.toList());
  }

  public List<Canal> listarCanales() {
    return listaCanales;
  }
}
