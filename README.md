# Simulador de Algoritmos de Gerenciamento de Memória

Este projeto implementa os algoritmos de gerenciamento de memória conforme especificado na atividade prática.

## Algoritmos Implementados

1. **First Fit (Primeiro Encaixe)**: Aloca o primeiro buraco que seja grande o suficiente
2. **Next Fit (Próximo Encaixe)**: Continua a busca a partir do último ponto onde parou
3. **Best Fit (Melhor Encaixe)**: Aloca o menor buraco que seja grande o suficiente
4. **Quick Fit (Encaixe Rápido)**: Mantém listas separadas para diferentes tamanhos
5. **Worst Fit (Pior Encaixe)**: Aloca o maior buraco disponível

## Estrutura do Projeto

- `Processo.java`: Classe que representa um processo com ID, tamanho e estado de alocação
- `AlgoritmoGerenciamento.java`: Classe abstrata base para todos os algoritmos
- `FirstFit.java`: Implementação do algoritmo First Fit
- `NextFit.java`: Implementação do algoritmo Next Fit
- `BestFit.java`: Implementação do algoritmo Best Fit
- `QuickFit.java`: Implementação do algoritmo Quick Fit
- `WorstFit.java`: Implementação do algoritmo Worst Fit
- `SimuladorGerenciamentoMemoria.java`: Classe principal que executa a simulação

## Especificações da Simulação

- **Memória**: 32 blocos
- **Processos**: P1(5), P2(4), P3(2), P4(5), P5(8), P6(3), P7(5), P8(8), P9(2), P10(6)
- **Operações**: 30 operações por algoritmo (sorteio aleatório de processos)
- **Lógica**: Se o processo está alocado → desalocar; Se não está → alocar

## Saída do Programa

Para cada algoritmo, o programa exibe:
- Operações de alocação/desalocação em tempo real
- Mapa de memória após cada operação
- Estatísticas finais incluindo fragmentação externa
- Estado final do mapa de bits

## Exemplo de Saída

```
Operação 1: Processo sorteado: P1 (5 blocos)
✓ Processo P1 ALOCADO na posição 0
Mapa de memória (First Fit): [1, 1, 1, 1, 1, 0, 0, 0, ...]

Operação 2: Processo sorteado: P1 (5 blocos)
✓ Processo P1 DESALOCADO da posição 0
Mapa de memória (First Fit): [0, 0, 0, 0, 0, 0, 0, 0, ...]
```

## Observações

- Cada algoritmo é implementado como uma classe separada
- A classe base abstrata fornece funcionalidades comuns
- O simulador gerencia automaticamente o ciclo de vida dos processos
- A fragmentação externa é calculada considerando blocos livres pequenos (< 5 blocos)