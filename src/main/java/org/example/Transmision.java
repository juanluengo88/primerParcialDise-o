package org.example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Transmision {
    private String titulo;
    private List<Categoria> categorias;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Integer numMaximoDeParticipantes;
    private Boolean enCurso;
    private List<Canal> visualizadores;
    private List<Mensaje> chat;

    public Transmision(String titulo,List<Categoria> categorias){
        this.titulo = titulo;
        this.categorias = categorias;
        this.fechaInicio = LocalDate.now();
        this.numMaximoDeParticipantes = 0;
        this.enCurso = true;
        this.visualizadores = new ArrayList<>();
        this.chat = new ArrayList<>();
    }

    public void detenerTransmision(){
        this.fechaFin = LocalDate.now();
        this.enCurso =false;
    }

    public List<Canal> getVisualizadores(){
        return visualizadores;
    }

    public void addVisualizador(Canal canal){
        this.visualizadores.add(canal);

        int cantidadDeVisualizadoresActuales = visualizadores.size();

        if(cantidadDeVisualizadoresActuales > numMaximoDeParticipantes){
            this.actualizarMaximoParticipantes(cantidadDeVisualizadoresActuales);
        }
    }

    private void actualizarMaximoParticipantes(int cantidadDeParticipantes){
        this.numMaximoDeParticipantes = cantidadDeParticipantes;
    }

    public void removeVisualizador(Canal canal){
        this.visualizadores.remove(canal);
    }

    public void addChat(Mensaje mensaje){
        this.chat.add(mensaje);
    }

    public List<Mensaje> getChat(){
        return this.chat;
    }

    public Boolean contieneCategoria(Categoria categoria){
        return this.categorias.contains(categoria);
    }

    public Boolean enCurso(){
        return this.enCurso;
    }
}
