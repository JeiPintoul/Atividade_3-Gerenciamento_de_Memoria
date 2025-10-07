public class BestFit extends AlgoritmoGerenciamento {
    
    public BestFit(int tamanhoMemoria) {
        super(tamanhoMemoria, "Best Fit");
    }
    
    @Override
    public int alocar(Processo processo) {
        int tamanho = processo.getTamanho();
        int melhorPosicao = -1;
        int menorTamanho = Integer.MAX_VALUE;
        
        for (int i = 0; i <= tamanhoMemoria - tamanho; i++) {
            if (verificarEspacoLivre(i, tamanho)) {
                // Calcular o tamanho do bloco livre
                int tamanhoBloco = 0;
                for (int j = i; j < tamanhoMemoria && memoria[j] == 0; j++) {
                    tamanhoBloco++;
                }
                
                // Se este bloco é menor que o atual melhor, atualizar
                if (tamanhoBloco >= tamanho && tamanhoBloco < menorTamanho) {
                    melhorPosicao = i;
                    menorTamanho = tamanhoBloco;
                }
                
                // Pular para o final deste bloco livre
                i += tamanhoBloco - 1;
            }
        }
        
        if (melhorPosicao != -1) {
            ocuparMemoria(melhorPosicao, tamanho, processo);
            return melhorPosicao;
        }
        
        return -1; // Não foi possível alocar
    }
}