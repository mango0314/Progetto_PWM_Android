package it.unirc.pwm.biblioteca.model;


public class LibroJSONDAOFactory {

    private static LibroJSONDAO dao = null;

    private LibroJSONDAOFactory(){
    }

    public static synchronized LibroJSONDAO getDAO() { // centralizzo qui la scelta dell'operazione e basterà cambiare solo questa
        if ( dao == null ) {
            dao = new LibroJSONDAOImpl();
        }
        return dao;
    }
}