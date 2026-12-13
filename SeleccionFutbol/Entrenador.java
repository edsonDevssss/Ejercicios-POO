public class Entrenador extends SeleccionFutbol {
    private String pais;

    public Entrenador(Integer id) {
        super(id);
    }

    public String getPais() {
        return pais;
    }

    @Override
    public void lectura() {
        super.lectura();
        pais = Basica.leerCadena("Ingrese el pais:");
    }

    @Override
    public void presentar() {
        super.presentar();
        System.out.println("Pais: " + pais);
    }
}
