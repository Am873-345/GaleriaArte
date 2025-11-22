package modelo;

public class Obra {

    // Atributos
    private String codigo;
    private String titulo;
    private String artista;
    private String tecnica;
    private double precio;
    private int anio;
    private String estado;
    private String categoria;

    // Constructor vacío
    public Obra() {
    }

    // Constructor con parámetros
    public Obra(String codigo, String titulo, String artista, String tecnica, double precio, int anio, String estado, String categoria) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.artista = artista;
        this.tecnica = tecnica;
        this.precio = precio;
        this.anio = anio;
        this.estado = estado;
        this.categoria = categoria;
    }

    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getTecnica() {
        return tecnica;
    }

    public void setTecnica(String tecnica) {
        this.tecnica = tecnica;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
