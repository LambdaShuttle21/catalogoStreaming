package es.dam.streamingcatalog.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "peliculas")
public class Pelicula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private int anioLanzamiento;

    private String genero;

    //Relacion uno a muchos de pelicula con estudio 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudio_id")
    private Estudio estudio;

    //Relacion uno a muchos de pelicula con critica
    @OneToMany(
            mappedBy = "pelicula",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<Critica> criticas = new ArrayList<>();

    public Pelicula() {}

    public Pelicula(String titulo, int anioLanzamiento, String genero) {
        this.titulo = titulo;
        this.anioLanzamiento = anioLanzamiento;
        this.genero = genero;
    }

    //Helpers?
    public void addCritica(Critica c) {
        criticas.add(c);
        c.setPelicula(this);
    }

    public void removeCritica(Critica c) {
        criticas.remove(c);
        c.setPelicula(null);
    }

    // Getters/Setters
    public Long getId() { return id; }

    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) { this.titulo = titulo; }

    public int getAnioLanzamiento() { return anioLanzamiento; }

    public void setAnioLanzamiento(int anioLanzamiento) { this.anioLanzamiento = anioLanzamiento; }

    public String getGenero() { return genero; }

    public void setGenero(String genero) { this.genero = genero; }

    public Estudio getEstudio() { return estudio; }

    public void setEstudio(Estudio estudio) { this.estudio = estudio; }

    public List<Critica> getCriticas() { return criticas; }
}

