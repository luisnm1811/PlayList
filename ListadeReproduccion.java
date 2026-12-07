public class ListaReproduccion {
    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;
    private int tamanio;

    public ListaReproduccion() {
        cabeza = null;
        cola = null;
        actual = null;
        tamanio = 0;
    }

    public boolean estaVacia() { return cabeza == null; }
    public int getTamanio() { return tamanio; }

    public boolean existeId(int id) {
        Nodo auxiliar = cabeza;
        while (auxiliar != null) {
            if (auxiliar.cancion.getId() == id) return true;
            auxiliar = auxiliar.siguiente;
        }
        return false;
    }

    public void insertarInicio(Cancion cancion) {
        if (existeId(cancion.getId())) throw new IllegalArgumentException("Ya existe una canción con ese ID.");
        Nodo nuevo = new Nodo(cancion);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        if (cola == null) cola = nuevo;
        if (actual == null) actual = nuevo;
        tamanio++;
    }

    public void insertarFinal(Cancion cancion) {
        if (existeId(cancion.getId())) throw new IllegalArgumentException("Ya existe una canción con ese ID.");
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            actual = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        tamanio++;
    }

    public boolean insertarDespuesDeId(int idReferencia, Cancion cancion) {
        if (existeId(cancion.getId())) throw new IllegalArgumentException("Ya existe una canción con ese ID.");
        Nodo auxiliar = cabeza;
        while (auxiliar != null && auxiliar.cancion.getId() != idReferencia) auxiliar = auxiliar.siguiente;
        if (auxiliar == null) return false;
        Nodo nuevo = new Nodo(cancion);
        nuevo.siguiente = auxiliar.siguiente;
        auxiliar.siguiente = nuevo;
        if (auxiliar == cola) cola = nuevo;
        if (actual == null) actual = cabeza;
        tamanio++;
        return true;
    }

    public boolean insertarEnPosicion(int posicion, Cancion cancion) {
        if (posicion < 1 || posicion > tamanio + 1) return false;
        if (posicion == 1) { insertarInicio(cancion); return true; }
        if (posicion == tamanio + 1) { insertarFinal(cancion); return true; }
        Nodo anterior = cabeza;
        for (int i = 1; i < posicion - 1; i++) anterior = anterior.siguiente;
        if (existeId(cancion.getId())) throw new IllegalArgumentException("Ya existe una canción con ese ID.");
        Nodo nuevo = new Nodo(cancion);
        nuevo.siguiente = anterior.siguiente;
        anterior.siguiente = nuevo;
        tamanio++;
        return true;
    }

    public void mostrarLista() {
        if (estaVacia()) { System.out.println("La playlist está vacía."); return; }
        Nodo auxiliar = cabeza;
        int posicion = 1;
        while (auxiliar != null) {
            String marca = (auxiliar == actual) ? "  <-- REPRODUCIENDO" : "";
            System.out.println(posicion + ". " + auxiliar.cancion + marca);
            auxiliar = auxiliar.siguiente;
            posicion++;
        }
    }

    public void buscarPorTitulo(String titulo) {
        buscarTexto(titulo, true);
    }

    public void buscarPorArtista(String artista) {
        buscarTexto(artista, false);
    }

    private void buscarTexto(String criterio, boolean porTitulo) {
        if (criterio == null || criterio.isBlank()) { System.out.println("El criterio de búsqueda está vacío."); return; }
        Nodo auxiliar = cabeza;
        int posicion = 1;
        boolean encontrado = false;
        while (auxiliar != null) {
            String dato = porTitulo ? auxiliar.cancion.getTitulo() : auxiliar.cancion.getArtista();
            if (dato.toLowerCase().contains(criterio.trim().toLowerCase())) {
                System.out.println("Encontrada en posición " + posicion + ": " + auxiliar.cancion);
                encontrado = true;
            }
            auxiliar = auxiliar.siguiente;
            posicion++;
        }
        if (!encontrado) System.out.println("No se encontraron coincidencias.");
    }

    public boolean actualizarPorId(int id, String nuevoTitulo, String nuevoArtista, int nuevaDuracion) {
        Nodo auxiliar = cabeza;
        while (auxiliar != null) {
            if (auxiliar.cancion.getId() == id) {
                auxiliar.cancion.setTitulo(nuevoTitulo);
                auxiliar.cancion.setArtista(nuevoArtista);
                auxiliar.cancion.setDuracionSegundos(nuevaDuracion);
                return true;
            }
            auxiliar = auxiliar.siguiente;
        }
        return false;
    }

    public boolean eliminarPorId(int id) {
        if (estaVacia()) return false;
        Nodo anterior = null;
        Nodo auxiliar = cabeza;
        while (auxiliar != null && auxiliar.cancion.getId() != id) {
            anterior = auxiliar;
            auxiliar = auxiliar.siguiente;
        }
        if (auxiliar == null) return false;
        eliminarNodoEncontrado(anterior, auxiliar);
        return true;
    }

    public boolean eliminarPorTitulo(String titulo) {
        if (estaVacia() || titulo == null || titulo.isBlank()) return false;
        Nodo anterior = null;
        Nodo auxiliar = cabeza;
        while (auxiliar != null && !auxiliar.cancion.getTitulo().equalsIgnoreCase(titulo.trim())) {
            anterior = auxiliar;
            auxiliar = auxiliar.siguiente;
        }
        if (auxiliar == null) return false;
        eliminarNodoEncontrado(anterior, auxiliar);
        return true;
    }

    private void eliminarNodoEncontrado(Nodo anterior, Nodo eliminado) {
        Nodo siguienteAlEliminado = eliminado.siguiente;
        if (anterior == null) cabeza = eliminado.siguiente;
        else anterior.siguiente = eliminado.siguiente;
        if (eliminado == cola) cola = anterior;
        if (eliminado == actual) actual = (siguienteAlEliminado != null) ? siguienteAlEliminado : cabeza;
        tamanio--;
        if (tamanio == 0) { cabeza = null; cola = null; actual = null; }
    }

    public void avanzarCancion() {
        if (estaVacia()) { System.out.println("No hay canciones en la playlist."); return; }
        if (actual == null) actual = cabeza;
        else if (actual.siguiente != null) actual = actual.siguiente;
        else { System.out.println("Fin de la playlist. No hay una siguiente canción."); return; }
        System.out.println("Reproduciendo: " + actual.cancion);
    }

    public void mostrarCancionActual() {
        if (actual == null) System.out.println("No hay una canción en reproducción.");
        else System.out.println("Canción actual: " + actual.cancion);
    }

    public void mostrarDuracionTotal() {
        long total = 0;
        Nodo auxiliar = cabeza;
        while (auxiliar != null) {
            total += auxiliar.cancion.getDuracionSegundos();
            auxiliar = auxiliar.siguiente;
        }
        long minutos = total / 60;
        long segundos = total % 60;
        System.out.println("Duración total: " + minutos + " min " + segundos + " s (" + total + " segundos)");
    }
}
