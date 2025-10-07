public class Processo {
    private String id;
    private int tamanho;
    private int posicaoInicial;
    private boolean alocado;
    
    public Processo(String id, int tamanho) {
        this.id = id;
        this.tamanho = tamanho;
        this.posicaoInicial = -1;
        this.alocado = false;
    }
    
    public String getId() {
        return id;
    }
    
    public int getTamanho() {
        return tamanho;
    }
    
    public int getPosicaoInicial() {
        return posicaoInicial;
    }
    
    public void setPosicaoInicial(int posicaoInicial) {
        this.posicaoInicial = posicaoInicial;
    }
    
    public boolean isAlocado() {
        return alocado;
    }
    
    public void setAlocado(boolean alocado) {
        this.alocado = alocado;
    }
    
    @Override
    public String toString() {
        return id + " (" + tamanho + " blocos)";
    }
}