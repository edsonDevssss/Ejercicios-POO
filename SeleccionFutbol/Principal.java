public class Principal {
    public static ListaDinamica LD = new ListaDinamica();

    public static void main(String[] args) {
        int opc;
        do {
            opc = Basica.Menu();
            switch (opc) {
                case 1: RegistrarSeleccion(); break;
                case 2: mostrarMasajistarMayorExperiencia(); break;
                case 3: mostrarFutbolistarYsuPosicion(); break;
                case 4: break;
            }
        } while (opc != 4);
    }

    private static void RegistrarSeleccion() {
        Integer id = Basica.leerEntero("Ingrese id:", 1, Integer.MAX_VALUE);
        if (LD.Buscar(id) != -1) {
            System.out.println("Los datos ya se encuentran registrados...");
            return;
        }
        SeleccionFutbol obj = TipoSeleccionFutbol(id);
        obj.lectura();
        LD.inserta(obj);
        System.out.println("Registro exitoso.");
    }

    private static void mostrarMasajistarMayorExperiencia() {
        Masajista mayor = null;
        for (int i = 0; i < LD.getN(); i++) {
            if (LD.getElemento(i) instanceof Masajista) {
                Masajista m = (Masajista) LD.getElemento(i);
                if (mayor == null || m.getAnioExperiencia() > mayor.getAnioExperiencia()) {
                    mayor = m;
                }
            }
        }
        if (mayor != null) mayor.presentar();
        else System.out.println("No hay masajistas registrados.");
    }

    private static void mostrarFutbolistarYsuPosicion() {
        String posicion = Basica.leerCadena("Ingrese la posicion a buscar:");
        boolean encontrado = false;
        for (int i = 0; i < LD.getN(); i++) {
            if (LD.getElemento(i) instanceof Futbolista) {
                Futbolista f = (Futbolista) LD.getElemento(i);
                if (f.getPosicion().equalsIgnoreCase(posicion)) {
                    f.presentar();
                    encontrado = true;
                }
            }
        }
        if (!encontrado) System.out.println("No hay futbolistas de esa posicion.");
    }

    private static SeleccionFutbol TipoSeleccionFutbol(Integer id) {
        System.out.println("[1] Futbolista");
        System.out.println("[2] Entrenador");
        System.out.println("[3] Masajista");
        int opc = Basica.leerEntero("Ingrese el tipo:", 1, 3);
        switch (opc) {
            case 1: return new Futbolista(id);
            case 2: return new Entrenador(id);
            default: return new Masajista(id);
        }
    }
}
