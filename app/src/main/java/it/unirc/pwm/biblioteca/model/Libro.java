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
        String autoriString = (autori != null && !autori.isEmpty()) ? joinAutori(autori) : "";
        String stato = disponibilita ? "Disponibile" : "Non disponibile";

        StringBuilder riga1 = new StringBuilder();
        riga1.append(titolo != null ? titolo : "");
        if (!autoriString.isEmpty()) {
            riga1.append(" — ").append(autoriString);
        }

        StringBuilder riga2 = new StringBuilder();
        if (categoria != null && !categoria.trim().isEmpty()) {
            riga2.append(categoria.trim()).append(" • ");
        }
        if (lingua != null && !lingua.trim().isEmpty()) {
            riga2.append(lingua.trim()).append(" • ");
        }
        riga2.append(stato);

        return riga1.toString() + "\n" + riga2.toString();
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
