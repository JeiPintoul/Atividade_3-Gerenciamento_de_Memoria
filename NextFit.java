public class NextFit extends AlgoritmoGerenciamento {
    private int ultimaPosicao;
    
    public NextFit(int tamanhoMemoria) {
        super(tamanhoMemoria, "Next Fit");
        this.ultimaPosicao = 0;
    }
    
    @Override
    public int alocar(Processo processo) {
        int tamanho = processo.getTamanho();
        
        // Primeira tentativa: da última posição até o final
        for (int i = ultimaPosicao; i <= tamanhoMemoria - tamanho; i++) {
            if (verificarEspacoLivre(i, tamanho)) {
                ocuparMemoria(i, tamanho, processo);
                ultimaPosicao = i + tamanho;
                return i;
            }
        }
        
        // Segunda tentativa: do início até a última posição
        for (int i = 0; i < ultimaPosicao && i <= tamanhoMemoria - tamanho; i++) {
            if (verificarEspacoLivre(i, tamanho)) {
                ocuparMemoria(i, tamanho, processo);
                ultimaPosicao = i + tamanho;
                return i;
            }
        }
        
        return -1; // Não foi possível alocar
    }
}