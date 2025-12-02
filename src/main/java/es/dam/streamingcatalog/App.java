package es.dam.streamingcatalog;

import java.time.LocalDate;

import es.dam.streamingcatalog.model.Critica;
import es.dam.streamingcatalog.model.Estudio;
import es.dam.streamingcatalog.model.Pelicula;
import es.dam.streamingcatalog.repository.CriticaRepository;
import es.dam.streamingcatalog.repository.EstudioRepository;
import es.dam.streamingcatalog.repository.PeliculaRepository;

public class App {
    public static void main(String[] args) {
        EstudioRepository estudioRepo = new EstudioRepository();
        PeliculaRepository peliculaRepo = new PeliculaRepository();
        CriticaRepository criticaRepo = new CriticaRepository();

        // Crear un estudio
        Estudio estudio = new Estudio("DreamWorks", LocalDate.of(1994, 10, 12));
        estudioRepo.save(estudio);

        // Crear una película
        Pelicula pelicula = new Pelicula("Shrek", 2001, "Animación"); 
        pelicula.setEstudio(estudio);
        peliculaRepo.save(pelicula);
        // Creo otra pelicula
        Pelicula pelicula2 = new Pelicula("War of the Worlds", 2005, "Accion");
        pelicula2.setEstudio(estudio);
        peliculaRepo.save(pelicula2);

        // Crear una crítica
        Critica critica = new Critica("Pedro", 9, "Una obra maestra divertida");
        critica.setPelicula(pelicula);
        criticaRepo.save(critica);

        // Consultar películas
        System.out.println("Películas en la BD:");
        for (Pelicula p : peliculaRepo.findAll()) {
            System.out.println("- " + p.getTitulo() + " (" + p.getAnioLanzamiento() + ")");
        }

        // Peliculas con anio mayor que
        System.out.println("Peliculas con anio mayor que 2004");
        peliculaRepo.findByAnioMayorQue(2004);

        //Actualizar el anio de una pelicula
        for (Pelicula p2 : peliculaRepo.findAll()){
            if (p2.equals(pelicula2)) {
                pelicula2.setAnioLanzamiento(2008);
            }
        }
    }
}

