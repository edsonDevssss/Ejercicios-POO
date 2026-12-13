public class Futbolista extends SeleccionFutbol {
    private String posicion;

    public Futbolista(Integer id) {
        super(id);
    }

    public String getPosicion() {
        return posicion;
    }

    @Override
    public void lectura() {
        super.lectura();
        posicion = Basica.leerCadena("Ingrese la posicion:");
    }

    @Override
    public void presentar() {
        super.presentar();
        System.out.println("Posicion: " + posicion);
    }
}
