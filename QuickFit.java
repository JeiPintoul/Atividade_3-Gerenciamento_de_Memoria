import java.util.*;

public class QuickFit extends AlgoritmoGerenciamento {
    private Map<Integer, List<Integer>> listasLivres;
    
    public QuickFit(int tamanhoMemoria) {
        super(tamanhoMemoria, "Quick Fit");
        this.listasLivres = new HashMap<>();
        inicializarListas();
    }
    
    private void inicializarListas() {
        // Criar listas para diferentes tamanhos comuns
        int[] tamanhosComuns = {2, 3, 4, 5, 6, 7, 8};
        for (int tamanho : tamanhosComuns) {
            listasLivres.put(tamanho, new ArrayList<>());
        }
        
        // Inicialmente toda a memória está livre
        atualizarListas();
    }
    
    private void atualizarListas() {
        // Limpar todas as listas
        for (List<Integer> lista : listasLivres.values()) {
            lista.clear();
        }
        
        // Encontrar blocos livres e adicioná-los às listas apropriadas
        for (int i = 0; i < tamanhoMemoria; i++) {
            if (memoria[i] == 0) {
                int tamanhoBloco = 0;
                int inicio = i;
                
                while (i < tamanhoMemoria && memoria[i] == 0) {
                    tamanhoBloco++;
                    i++;
                }
                i--; // Ajustar para não pular uma posição
                
                // Adicionar às listas apropriadas
                for (Integer tamanho : listasLivres.keySet()) {
                    if (tamanhoBloco >= tamanho) {
                        listasLivres.get(tamanho).add(inicio);
                    }
                }
            }
        }
    }
    
    @Override
    public int alocar(Processo processo) {
        int tamanho = processo.getTamanho();
        
        // Verificar se existe uma lista para este tamanho
        if (listasLivres.containsKey(tamanho) && !listasLivres.get(tamanho).isEmpty()) {
            int posicao = listasLivres.get(tamanho).get(0);
            if (verificarEspacoLivre(posicao, tamanho)) {
                ocuparMemoria(posicao, tamanho, processo);
                atualizarListas(); // Atualizar listas após alocação
                return posicao;
            }
        }
        
        // Se não encontrou na lista específica, usar estratégia similar ao First Fit
        for (int i = 0; i <= tamanhoMemoria - tamanho; i++) {
            if (verificarEspacoLivre(i, tamanho)) {
                ocuparMemoria(i, tamanho, processo);
                atualizarListas(); // Atualizar listas após alocação
                return i;
            }
        }
        
        return -1; // Não foi possível alocar
    }
    
    @Override
    public boolean desalocar(Processo processo) {
        boolean resultado = super.desalocar(processo);
        if (resultado) {
            atualizarListas(); // Atualizar listas após desalocação
        }
        return resultado;
    }
}