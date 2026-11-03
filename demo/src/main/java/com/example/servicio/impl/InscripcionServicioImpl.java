package com.example.servicio.impl;
//Cruz Martin Jorge
import java.util.ArrayList;
import java.util.regex.Pattern;

import com.example.DAO.InscripcionDAO;

import com.example.modelo.Inscripcion;

import com.example.servicio.InscripcionServicio;

public class InscripcionServicioImpl implements InscripcionServicio {
    

    @Override
    public Inscripcion registrarInscripcion(Inscripcion inscripcion, ArrayList<Inscripcion> listaInscripcion) {
        listaInscripcion.add(inscripcion);
        return inscripcion;

    }

    @Override
    public void guardarInscripcion(Inscripcion inscripcion, ArrayList<Inscripcion> listaInscripcion) throws java.sql.SQLException {
        InscripcionDAO inscripcionDAO = new InscripcionDAO();
        int idInscripcion = inscripcionDAO.insertarInscripcion(inscripcion);
        inscripcion.setIdInscripcion(idInscripcion);
        listaInscripcion.add(inscripcion);
    }

    @Override
    public void mostrarInscripcion(ArrayList<Inscripcion> listaInscripcion) {
        for (Inscripcion inscripcion : listaInscripcion) {
            System.out.println(inscripcion.toString());
        }
    }

    @Override
    public void validarInscripcion(String precio) {
        if (precio == null || !Pattern.matches("\\d{1,6}", precio.trim())) {
            throw new IllegalArgumentException(
                    "precio debe ser un número entero positivo (hasta 6 dígitos)");
        }
    }
}
