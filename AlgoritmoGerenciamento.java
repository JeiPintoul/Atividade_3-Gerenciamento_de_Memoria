import java.util.*;

public abstract class AlgoritmoGerenciamento {
    protected int[] memoria;
    protected int tamanhoMemoria;
    protected List<Processo> processosAlocados;
    protected String nomeAlgoritmo;
    
    public AlgoritmoGerenciamento(int tamanhoMemoria, String nomeAlgoritmo) {
        this.tamanhoMemoria = tamanhoMemoria;
        this.memoria = new int[tamanhoMemoria];
        this.processosAlocados = new ArrayList<>();
        this.nomeAlgoritmo = nomeAlgoritmo;
    }
    
    public abstract int alocar(Processo processo);
    
    public boolean desalocar(Processo processo) {
        if (!processo.isAlocado()) {
            return false;
        }
        
        int posicaoInicial = processo.getPosicaoInicial();
        int tamanho = processo.getTamanho();
        
        for (int i = posicaoInicial; i < posicaoInicial + tamanho; i++) {
            memoria[i] = 0;
        }
        
        processo.setAlocado(false);
        processo.setPosicaoInicial(-1);
        processosAlocados.remove(processo);
        
        return true;
    }
    
    protected boolean verificarEspacoLivre(int posicao, int tamanho) {
        if (posicao + tamanho > tamanhoMemoria) {
            return false;
        }
        
        for (int i = posicao; i < posicao + tamanho; i++) {
            if (memoria[i] == 1) {
                return false;
            }
        }
        return true;
    }
    
    protected void ocuparMemoria(int posicao, int tamanho, Processo processo) {
        for (int i = posicao; i < posicao + tamanho; i++) {
            memoria[i] = 1;
        }
        processo.setPosicaoInicial(posicao);
        processo.setAlocado(true);
        processosAlocados.add(processo);
    }
    
    public void exibirMemoria() {
        System.out.print("Mapa de memória (" + nomeAlgoritmo + "): [");
        for (int i = 0; i < memoria.length; i++) {
            System.out.print(memoria[i]);
            if (i < memoria.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    public int calcularFragmentacaoExterna() {
        int blocosLivresPequenos = 0;
        int tamanhoAtual = 0;
        
        for (int i = 0; i < memoria.length; i++) {
            if (memoria[i] == 0) {
                tamanhoAtual++;
            } else {
                if (tamanhoAtual > 0 && tamanhoAtual < 5) { // Considerando blocos pequenos como < 5
                    blocosLivresPequenos += tamanhoAtual;
                }
                tamanhoAtual = 0;
            }
        }
        
        // Verificar o último segmento
        if (tamanhoAtual > 0 && tamanhoAtual < 5) {
            blocosLivresPequenos += tamanhoAtual;
        }
        
        return blocosLivresPequenos;
    }
    
    public boolean processoEstaAlocado(String idProcesso) {
        return processosAlocados.stream()
                .anyMatch(p -> p.getId().equals(idProcesso));
    }
    
    public Processo obterProcesso(String idProcesso) {
        return processosAlocados.stream()
                .filter(p -> p.getId().equals(idProcesso))
                .findFirst()
                .orElse(null);
    }
}