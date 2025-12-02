package es.dam.streamingcatalog.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "estudios")
public class Estudio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private LocalDate fundacion;

    //Relacion uno a muchos de estudio con pelicula
    @OneToMany(
            mappedBy = "estudio",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<Pelicula> peliculas = new ArrayList<>();

    public Estudio() {}

    public Estudio(String nombre, LocalDate fundacion) {
        this.nombre = nombre;
        this.fundacion = fundacion;
    }

    // Helpers
    public void addPelicula(Pelicula p) {
        peliculas.add(p);
        p.setEstudio(this);
    }

    public void removePelicula(Pelicula p) {
        peliculas.remove(p);
        p.setEstudio(null);
    }

    // Getters/Setters
    public Long getId() { return id; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public LocalDate getFundacion() { return fundacion; }

    public void setFundacion(LocalDate fundacion) { this.fundacion = fundacion; }

    public List<Pelicula> getPeliculas() { return peliculas; }
}
