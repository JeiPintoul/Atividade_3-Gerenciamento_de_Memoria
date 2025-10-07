public class WorstFit extends AlgoritmoGerenciamento {
    
    public WorstFit(int tamanhoMemoria) {
        super(tamanhoMemoria, "Worst Fit");
    }
    
    @Override
    public int alocar(Processo processo) {
        int tamanho = processo.getTamanho();
        int piorPosicao = -1;
        int maiorTamanho = -1;
        
        for (int i = 0; i <= tamanhoMemoria - tamanho; i++) {
            if (verificarEspacoLivre(i, tamanho)) {
                // Calcular o tamanho do bloco livre
                int tamanhoBloco = 0;
                for (int j = i; j < tamanhoMemoria && memoria[j] == 0; j++) {
                    tamanhoBloco++;
                }
                
                // Se este bloco é maior que o atual pior, atualizar
                if (tamanhoBloco >= tamanho && tamanhoBloco > maiorTamanho) {
                    piorPosicao = i;
                    maiorTamanho = tamanhoBloco;
                }
                
                // Pular para o final deste bloco livre
                i += tamanhoBloco - 1;
            }
        }
        
        if (piorPosicao != -1) {
            ocuparMemoria(piorPosicao, tamanho, processo);
            return piorPosicao;
        }
        
        return -1; // Não foi possível alocar
    }
}