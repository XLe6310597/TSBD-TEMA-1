package com.aldrichsystems.canciones.entidad;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "canciones")
public class Cancion {

    @Id
    private String id;

    private String titulo;
    private String artista;
    private String album;
    private int anio;

    public Cancion() {}

    public Cancion(String titulo, String artista, String album, int anio) {
        this.titulo = titulo;
        this.artista = artista;
        this.album = album;
        this.anio = anio;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
}
