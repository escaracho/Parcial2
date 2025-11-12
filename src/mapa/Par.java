package mapa;

/**
 * Clase que representa un par de ciudades conectadas
 * @param <E> Tipo de elemento que representa una ciudad
 */
public class Par<E> {
    private E ciudad1;
    private E ciudad2;
    private int distancia;

    /**
     * Constructor de Par
     * @param ciudad1 Primera ciudad del par
     * @param ciudad2 Segunda ciudad del par
     * @param distancia Distancia entre las ciudades
     */
    public Par(E ciudad1, E ciudad2, int distancia) {
        this.ciudad1 = ciudad1;
        this.ciudad2 = ciudad2;
        this.distancia = distancia;
    }

    /**
     * Obtiene la primera ciudad del par
     * @return Primera ciudad
     */
    public E getCiudad1() {
        return ciudad1;
    }

    /**
     * Obtiene la segunda ciudad del par
     * @return Segunda ciudad
     */
    public E getCiudad2() {
        return ciudad2;
    }

    /**
     * Obtiene la distancia entre las ciudades
     * @return Distancia
     */
    public int getDistancia() {
        return distancia;
    }

    @Override
    public String toString() {
        return "(" + ciudad1 + " <-> " + ciudad2 + ", distancia: " + distancia + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        @SuppressWarnings("unchecked")
        Par<E> par = (Par<E>) obj;

        // Un par es igual si tiene las mismas ciudades (en cualquier orden) y la misma distancia
        return distancia == par.distancia &&
               ((ciudad1.equals(par.ciudad1) && ciudad2.equals(par.ciudad2)) ||
                (ciudad1.equals(par.ciudad2) && ciudad2.equals(par.ciudad1)));
    }

    @Override
    public int hashCode() {
        // Usamos un hashCode que no depende del orden de las ciudades
        int hash1 = ciudad1.hashCode();
        int hash2 = ciudad2.hashCode();
        return (hash1 + hash2) * 31 + distancia;
    }
}
