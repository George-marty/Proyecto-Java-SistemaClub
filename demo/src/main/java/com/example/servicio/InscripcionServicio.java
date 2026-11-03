package com.example.servicio;
//Cruz Martin Jorge
import java.util.ArrayList;

import com.example.modelo.Inscripcion;

public interface InscripcionServicio {
    public Inscripcion registrarInscripcion(Inscripcion inscripcion,ArrayList<Inscripcion>listaInscripcion);
    public void guardarInscripcion(Inscripcion inscripcion,ArrayList<Inscripcion>listaInscripcion ) throws java.sql.SQLException;
    public void mostrarInscripcion(ArrayList<Inscripcion>listaInscripcion);
    public void validarInscripcion(String precio);
}
