package it.unirc.pwm.biblioteca.model;

import java.util.ArrayList;

public class Libro {

    private int id;
    private String titolo;
    private String descrizione;
    private String dataPubblicazione;
    private int numeroPagine;
    private boolean disponibilita;
    private String isbn;
    private String lingua;
    private String editore;
    private String categoria;
    private ArrayList<String> autori;

    public Libro(int id, String titolo, String descrizione, String dataPubblicazione,
                 int numeroPagine, boolean disponibilita, String isbn, String lingua,
                 String editore, String categoria, ArrayList<String> autori) {
        this.id = id;
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.dataPubblicazione = dataPubblicazione;
        this.numeroPagine = numeroPagine;
        this.disponibilita = disponibilita;
        this.isbn = isbn;
        this.lingua = lingua;
        this.editore = editore;
        this.categoria = categoria;
        this.autori = autori;
    }

    public int getId() { return id; }
    public String getTitolo() { return titolo; }
    public String getDescrizione() { return descrizione; }
    public String getDataPubblicazione() { return dataPubblicazione; }
    public int getNumeroPagine() { return numeroPagine; }
    public boolean isDisponibilita() { return disponibilita; }
    public String getIsbn() { return isbn; }
    public String getLingua() { return lingua; }
    public String getEditore() { return editore; }
    public String getCategoria() { return categoria; }
    public ArrayList<String> getAutori() { return autori; }

    @Override
    public String toString() {
        String autoriString = (autori != null) ? joinAutori(autori) : "";
        String stato = disponibilita ? "Disponibile" : "Non disponibile";
        return titolo + " - " + autoriString + " (" + stato + ")";
    }

    private static String joinAutori(ArrayList<String> lista) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lista.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(lista.get(i));
        }
        return sb.toString();
    }
}