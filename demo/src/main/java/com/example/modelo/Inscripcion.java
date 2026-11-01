package com.example.modelo;
//Cruz Martin Jorge
public class Inscripcion{
    private int idInscripcion;
    private Club club;
    private Actividad actividad;
    private int precios;
    public Inscripcion() {
    }
    public Inscripcion(Club club, Actividad actividad, int precios) {
        this.club = club;
        this.actividad = actividad;
        this.precios = precios;
    }
    public Inscripcion(int idInscripcion, Club club, Actividad actividad, int precios) {
        this.idInscripcion = idInscripcion;
        this.club = club;
        this.actividad = actividad;
        this.precios = precios;
    }
    public int getIdInscripcion() {
        return idInscripcion;
    }
    public void setIdInscripcion(int idInscripcion) {
        this.idInscripcion = idInscripcion;
    }
    public Club getClub() {
        return club;
    }
    public void setClub(Club club) {
        this.club = club;
    }
    public Actividad getActividad() {
        return actividad;
    }
    public void setActividad(Actividad actividad) {
        this.actividad = actividad;
    }
    public int getPrecios() {
        return precios;
    }
    public void setPrecios(int precios) {
        this.precios = precios;
    }
    @Override
    public String toString() {
        return this.idInscripcion+"-"+this.club.getNombre()+"-"+this.actividad.getNombre();
    }

    

    
}
