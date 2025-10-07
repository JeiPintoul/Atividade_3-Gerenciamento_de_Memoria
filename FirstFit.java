public class FirstFit extends AlgoritmoGerenciamento {
    
    public FirstFit(int tamanhoMemoria) {
        super(tamanhoMemoria, "First Fit");
    }
    
    @Override
    public int alocar(Processo processo) {
        int tamanho = processo.getTamanho();
        
        for (int i = 0; i <= tamanhoMemoria - tamanho; i++) {
            if (verificarEspacoLivre(i, tamanho)) {
                ocuparMemoria(i, tamanho, processo);
                return i;
            }
        }
        
        return -1; // Não foi possível alocar
    }
}