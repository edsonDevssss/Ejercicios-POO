public class SeleccionFutbol {
    private Integer id;
    private String nombre;
    private String apellido;

    public SeleccionFutbol(Integer id) {
        this.id = id;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public void lectura() {
        nombre = Basica.leerCadena("Ingrese el nombre:");
        apellido = Basica.leerCadena("Ingrese el apellido:");
    }

    public void presentar() {
        System.out.println("Id: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
    }
}
