public class Masajista extends SeleccionFutbol {
    private int anioExperiencia;

    public Masajista(Integer id) {
        super(id);
    }

    public int getAnioExperiencia() {
        return anioExperiencia;
    }

    @Override
    public void lectura() {
        super.lectura();
        anioExperiencia = Basica.leerEntero("Ingrese los anios de experiencia:", 0, Integer.MAX_VALUE);
    }

    @Override
    public void presentar() {
        super.presentar();
        System.out.println("Anios de experiencia: " + anioExperiencia);
    }
}
