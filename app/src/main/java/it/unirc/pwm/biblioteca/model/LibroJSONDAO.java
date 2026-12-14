package it.unirc.pwm.biblioteca.model;

import java.util.ArrayList;

public interface LibroJSONDAO {
    public abstract ArrayList<Libro> getLibri(String jsonString);
}