package org.example;

import java.util.ArrayList;
import java.util.List;

public class Canal {

    private String nombre;
    private List<Transmision> transmisionesHistoricas = new ArrayList<>();
    private Transmision transmisionEnCurso = null;
    private List<MuestraDeApoyo> muestrasDeApoyo = new ArrayList<>();
    private List<Canal> suscriptores = new ArrayList<Canal>();

    public Canal(String nombre) {
      this.nombre = nombre;
    }

    public Transmision iniciarTransmision(String titulo,List<Categoria> categorias) {
        this.transmisionEnCurso = new Transmision(titulo,categorias);
        return transmisionEnCurso;
    }

    public void detenerTransmision() {
        if (this.transmisionEnCurso != null) {
            this.transmisionEnCurso.detenerTransmision();
            this.addTransmisionHistorica(transmisionEnCurso);
            this.transmisionEnCurso = null;
            return;
        }
        throw  new RuntimeException("no hay transmision en curso");
    }

    private void addTransmisionHistorica(Transmision transmision) {
        this.transmisionesHistoricas.add(transmision);
    }


    public void suscribir(Canal suscriptor) {
        this.suscriptores.add(suscriptor);
    }

    public void desuscribir(Canal suscriptor) {
        this.suscriptores.remove(suscriptor);
    }

    public List<Transmision> listarTransmisionesHistoricas(){
        return this.transmisionesHistoricas;
    }

    public List<Canal> getSuscriptores(){
        return this.suscriptores;
    }

    public void recibirMuestraDeApoyo(MuestraDeApoyo muestraDeApoyo) {
        this.muestrasDeApoyo.add(muestraDeApoyo);
    }

    public Transmision getTransmisionEnCurso() {
        return transmisionEnCurso;
    }

    public boolean transmitiendo() {
        return this.transmisionEnCurso != null;
    }

    public List<MuestraDeApoyo> getMuestrasDeApoyo() {
        return muestrasDeApoyo;
    }
}

