
public class ListaDinamica {
    private int N;
    private int MAX;
    
    private SeleccionFutbol Data[];
    private int DELTA=4;

    public ListaDinamica() {
        this.N = 0;
        this.MAX =0;
        this.Data = null;
    }
    
    
    
    private void crece(){
        SeleccionFutbol[] SF=new SeleccionFutbol[MAX+DELTA];
        
        for(int i=0; i<N; i++){
            SF[i]=Data[i];
        }
        
        Data=SF;
        MAX+=DELTA;
    }
    
    public void inserta(SeleccionFutbol SF){
        if(N==MAX){
            crece();
        }
        
        Data[N]=SF;// guarda solo en la última posición libre
        N++;     // aumenta al contador de elementos
        
    }

    public int Buscar(Integer auxId) {
        if (N > 0) {

            for (int i = 0; i < N; i++) {
                if (Data[i].getId().equals(auxId)) {
                    return i;
                }
            }

        }
        return -1;
    }

    public int getN() {
        return N;
    }
    
    
    
    
    public SeleccionFutbol getElemento(int pos) {
        return Data[pos];
    }
}
