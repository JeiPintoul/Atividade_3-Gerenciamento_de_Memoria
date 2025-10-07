import java.util.*;

public class SimuladorGerenciamentoMemoria {
    private static final int TAMANHO_MEMORIA = 32;
    private static final int NUMERO_OPERACOES = 30;
    
    private Map<String, Processo> processos;
    private Random random;
    
    public SimuladorGerenciamentoMemoria() {
        this.random = new Random();
        inicializarProcessos();
    }
    
    private void inicializarProcessos() {
        processos = new HashMap<>();
        processos.put("P1", new Processo("P1", 5));
        processos.put("P2", new Processo("P2", 4));
        processos.put("P3", new Processo("P3", 2));
        processos.put("P4", new Processo("P4", 5));
        processos.put("P5", new Processo("P5", 8));
        processos.put("P6", new Processo("P6", 3));
        processos.put("P7", new Processo("P7", 5));
        processos.put("P8", new Processo("P8", 8));
        processos.put("P9", new Processo("P9", 2));
        processos.put("P10", new Processo("P10", 6));
    }
    
    public void executarSimulacao() {
        AlgoritmoGerenciamento[] algoritmos = {
            new FirstFit(TAMANHO_MEMORIA),
            new NextFit(TAMANHO_MEMORIA),
            new BestFit(TAMANHO_MEMORIA),
            new QuickFit(TAMANHO_MEMORIA),
            new WorstFit(TAMANHO_MEMORIA)
        };
        
        for (AlgoritmoGerenciamento algoritmo : algoritmos) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("SIMULAÇÃO DO ALGORITMO: " + algoritmo.nomeAlgoritmo);
            System.out.println("=".repeat(60));
            
            executarAlgoritmo(algoritmo);
            
            System.out.println("\nEstatísticas finais:");
            System.out.println("Fragmentação externa: " + algoritmo.calcularFragmentacaoExterna() + " blocos");
            algoritmo.exibirMemoria();
            
            // Reinicializar processos para próximo algoritmo
            reinicializarProcessos();
        }
    }
    
    private void executarAlgoritmo(AlgoritmoGerenciamento algoritmo) {
        List<String> idsProcessos = new ArrayList<>(processos.keySet());
        
        for (int operacao = 1; operacao <= NUMERO_OPERACOES; operacao++) {
            // Sortear um processo
            String idProcesso = idsProcessos.get(random.nextInt(idsProcessos.size()));
            Processo processo = processos.get(idProcesso);
            
            System.out.println("\nOperação " + operacao + ": Processo sorteado: " + processo);
            
            if (algoritmo.processoEstaAlocado(idProcesso)) {
                // Processo está na memória, desalocar
                Processo processoAlocado = algoritmo.obterProcesso(idProcesso);
                if (algoritmo.desalocar(processoAlocado)) {
                    System.out.println("✓ Processo " + idProcesso + " DESALOCADO da posição " + 
                                     processoAlocado.getPosicaoInicial());
                } else {
                    System.out.println("✗ Erro ao desalocar processo " + idProcesso);
                }
            } else {
                // Processo não está na memória, alocar
                int posicao = algoritmo.alocar(processo);
                if (posicao != -1) {
                    System.out.println("✓ Processo " + idProcesso + " ALOCADO na posição " + posicao);
                } else {
                    System.out.println("✗ Não foi possível alocar o processo " + idProcesso + 
                                     " (memória insuficiente)");
                }
            }
            
            algoritmo.exibirMemoria();
        }
    }
    
    private void reinicializarProcessos() {
        for (Processo processo : processos.values()) {
            processo.setAlocado(false);
            processo.setPosicaoInicial(-1);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("SIMULADOR DE ALGORITMOS DE GERENCIAMENTO DE MEMÓRIA");
        System.out.println("Memória: " + TAMANHO_MEMORIA + " blocos");
        System.out.println("Número de operações por algoritmo: " + NUMERO_OPERACOES);
        
        SimuladorGerenciamentoMemoria simulador = new SimuladorGerenciamentoMemoria();
        simulador.executarSimulacao();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SIMULAÇÃO CONCLUÍDA");
        System.out.println("=".repeat(60));
    }
}