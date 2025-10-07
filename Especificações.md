Algoritmos de Gerenciamento de Memória
Estes algoritmos são utilizados em sistemas de memória para gerenciar a alocação de espaço
livre para processos em memória principal. Eles determinam como as lacunas disponíveis
(buracos) na memória serão preenchidas com as solicitações de memória dos processos.

1. First Fit (Primeiro Encaixe):
● Descrição: O algoritmo percorre a lista de espaços livres e aloca o primeiro buraco que
seja grande o suficiente para o processo.
● Vantagem: Simples e rápido, pois para na primeira lacuna adequada.
● Desvantagem: Pode gerar fragmentação externa (muitos pequenos buracos na
memória).

2. Next Fit (Próximo Encaixe):
● Descrição: Funciona de forma semelhante ao First Fit, mas em vez de começar sempre
do início da lista, continua a busca a partir do último ponto onde parou. Se chegar ao
final da lista, volta ao início.
● Vantagem: Distribui melhor a utilização de lacunas livres do que o First Fit.
● Desvantagem: Ainda pode resultar em fragmentação externa.

3. Best Fit (Melhor Encaixe):
● Descrição: Procura por toda a lista e aloca o menor buraco que seja grande o
suficiente para o processo, minimizando o espaço desperdiçado.
● Vantagem: Reduz o desperdício imediato de memória.
● Desvantagem: Pode levar mais tempo para localizar a lacuna ideal e gerar mais
fragmentação externa ao longo do tempo (buracos muito pequenos podem permanecer
inutilizáveis).

4. Quick Fit (Encaixe Rápido):
● Descrição: Mantém listas separadas para diferentes tamanhos de buracos, facilitando a
busca pelo espaço apropriado.
● Vantagem: Muito eficiente, pois reduz o tempo de busca, especialmente em sistemas
com alta demanda de alocação/desalocação.
● Desvantagem: Pode ser mais complexo de implementar e gerenciar, pois exige uma
estrutura de dados adicional para acompanhar as listas.

5. Worst Fit (Pior Encaixe - Teórico):
● Descrição: Sempre aloca o maior buraco disponível para o processo, deixando o maior
espaço restante possível.
● Vantagem: Reduz a criação de pequenos buracos, o que pode beneficiar processos
maiores no futuro.
● Desvantagem: É o menos eficiente em geral, pois resulta em uma má utilização da
memória disponível e geralmente cria lacunas muito grandes para processos pequenos.

Resumo Comparativo:
Algoritmo Vantagem Principal Desvantagem Principal
First Fit Simplicidade e rapidez Fragmentação externa
Next Fit Melhor distribuição de alocação Fragmentação externa
Best Fit Minimiza o espaço desperdiçado Fragmentação externa e maior tempo de

busca

Quick Fit Velocidade na
alocação/desalocação

Complexidade de implementação

Worst Fit Evita pequenos buracos

inutilizáveis

Má utilização da memória no geral

Esses algoritmos têm diferentes vantagens e desvantagens dependendo do cenário e da carga
de trabalho.

Atividade Prática: Implementação de Algoritmos de Gerenciamento de
Memória com Mapa de Bits
Objetivo:
O aluno deverá implementar os algoritmos de gerenciamento de memória (First Fit, Next Fit,
Best Fit, Quick Fit e Worst Fit) utilizando um mapa de bits para rastrear os espaços vazios e
ocupados da memória RAM. Essa atividade visa reforçar o entendimento prático sobre como o
sistema operacional gerencia a memória de forma eficiente.

Descrição da Atividade:
1. Premissa:
○ A memória RAM será simulada como um vetor unidimensional de 0s e 1s, onde:
■ 0 representa um espaço livre.
■ 1 representa um espaço ocupado.
○ Os processos a serem alocados terão tamanhos variáveis, fornecidos em uma
lista de entrada.

2. Requisitos:
○ Criar funções separadas para cada algoritmo (First Fit, Next Fit, Best Fit, Quick
Fit e Worst Fit).
○ Utilizar o mapa de bits para localizar os blocos livres e realizar a alocação.
○ Implementar uma funcionalidade para desalocar processos e liberar os blocos
correspondentes no mapa.
○ Exibir, após cada alocação ou desalocação, o estado atualizado do mapa de
bits.

3. Entrada do Programa:
○ Tamanho da memória (número de blocos, exemplo: 32).
○ Lista de processos a serem alocados, cada um com:
■ ID do processo.
■ Tamanho (em blocos).
○ Operações de alocação e desalocação sequenciais.
4. Saída do Programa:
○ Mapa de bits atualizado após cada operação.
○ Informações sobre a alocação: sucesso ou erro (ex.: "Processo P1 alocado no
bloco X").
○ Estatísticas como fragmentação externa (quantidade de blocos pequenos não
utilizáveis).

Exemplo de Funcionamento:
Entrada - Exemplo:
Memória: 16 blocos.
Processos:
● Processo 1: 5 blocos.
● Processo 2: 4 blocos.
● Processo 3: 2 blocos.
Operações:
1. Alocar Processo 1 (First Fit).
2. Alocar Processo 2 (Next Fit).
3. Alocar Processo 3 (Best Fit).
4. Desalocar Processo 2.
Saída:
● Estado inicial do mapa: [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
0].
● Após operação 1: [1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0].
● Após operação 2: [1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0].
● Após desalocação: [1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0].

Passos a Implementar:
1. Criação da Estrutura da Memória:
○ A memória será um vetor de bits (ex.: int[] memoria = new int[32];).
2. Implementação dos Algoritmos de Gerenciamento:
○ Cada algoritmo deve ser uma função que recebe como parâmetros o tamanho
do processo e o estado atual da memória e retorna o índice de alocação ou erro.

3. Desalocação:
○ Para desalocar, alterar os blocos alocados para 0 no mapa.
4. Estatísticas e Fragmentação Externa:
○ Calcular e exibir o número de blocos livres pequenos que não podem ser
utilizados por nenhum processo pendente.

Critérios de Avaliação:
1. Implementação correta dos algoritmos.
2. Uso eficaz do mapa de bits para gerenciar os espaços na memória.
3. Exibição clara do estado da memória após cada operação.
4. Cálculo correto de estatísticas como fragmentação externa.

Diretivas da atividade
Memória: 32 blocos.
Processos:
● P1: 5 blocos.
● P2: 4 blocos.
● P3: 2 blocos.
● P4: 5 blocos.
● P5: 8 blocos.
● P6: 3 blocos.
● P7: 5 blocos.
● P8: 8 blocos.
● P9: 2 blocos.
● P10: 6 blocos.
Ordem de Execução
● Deve ser sorteado o Processo (sortear 30 processos para cada algoritmo).
● Verifique se ele está na memória.
● Se não tiver, alocar o processo de acordo com o algoritmo em execução.
● Se tiver, desalocar o processo de acordo com o algoritmo em execução.
● Em cada alocação e desalocação, é exibido o mapa de memória, indicando se o
processo sorteado está entrando ou saindo da memória.