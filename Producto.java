/**
 *
 * @author Carla Giovanna
 */
public abstract class Producto<T> {
    private String nombre;
    private double precio;
    private T extra;

    public Producto(String nombre, double precio, T extra) {
        this.nombre = nombre;
        this.precio = precio;
        this.extra = extra;
    }

       
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public T getExtra() {
        return extra;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setExtra(T extra) {
        this.extra = extra;
    }

   
    public abstract void mostrarDetalles();
}
