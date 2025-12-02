package es.dam.streamingcatalog.model;

import jakarta.persistence.*;

@Entity
@Table(name = "criticas")
public class Critica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String autor;

    private int puntuacion;

    @Column(length = 1000)
    private String comentario;

    //Relacion muchos a uno de critica con pelicula
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pelicula_id")
    private Pelicula pelicula;

    public Critica() {}

    public Critica(String autor, int puntuacion, String comentario) {
        this.autor = autor;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
    }

    // Getters/Setters
    public Long getId() { return id; }

    public String getAutor() { return autor; }

    public void setAutor(String autor) { this.autor = autor; }

    public int getPuntuacion() { return puntuacion; }

    public void setPuntuacion(int puntuacion) { this.puntuacion = puntuacion; }

    public String getComentario() { return comentario; }

    public void setComentario(String comentario) { this.comentario = comentario; }

    public Pelicula getPelicula() { return pelicula; }
    
    public void setPelicula(Pelicula pelicula) { this.pelicula = pelicula; }
}

