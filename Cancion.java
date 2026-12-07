public class Cancion {
    private int id;
    private String titulo;
    private String artista;
    private int duracionSegundos;

    public Cancion(int id, String titulo, String artista, int duracionSegundos) {
        if (id <= 0) throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("El título no puede estar vacío.");
        if (artista == null || artista.isBlank()) throw new IllegalArgumentException("El artista no puede estar vacío.");
        if (duracionSegundos <= 0) throw new IllegalArgumentException("La duración debe ser mayor que cero.");
        this.id = id;
        this.titulo = titulo.trim();
        this.artista = artista.trim();
        this.duracionSegundos = duracionSegundos;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracionSegundos() { return duracionSegundos; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("El título no puede estar vacío.");
        this.titulo = titulo.trim();
    }

    public void setArtista(String artista) {
        if (artista == null || artista.isBlank()) throw new IllegalArgumentException("El artista no puede estar vacío.");
        this.artista = artista.trim();
    }

    public void setDuracionSegundos(int duracionSegundos) {
        if (duracionSegundos <= 0) throw new IllegalArgumentException("La duración debe ser mayor que cero.");
        this.duracionSegundos = duracionSegundos;
    }

    @Override
    public String toString() {
        int minutos = duracionSegundos / 60;
        int segundos = duracionSegundos % 60;
        return "ID: " + id + " | " + titulo + " - " + artista
                + " | Duración: " + String.format("%02d:%02d", minutos, segundos);
    }
}
