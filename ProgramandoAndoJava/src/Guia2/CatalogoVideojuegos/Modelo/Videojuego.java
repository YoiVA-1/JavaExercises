package Guia2.CatalogoVideojuegos.Modelo;

public class Videojuego {
    private int id;
    private String titulo;
    private String genero;
    private String plataforma;
    private double precio;

    public Videojuego(String titulo, String genero, String plataforma, double precio) {
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.precio = precio;
    }

    public Videojuego(int id, String titulo, String genero, String plataforma, double precio) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.precio = precio;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
}