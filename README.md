## Parque de diversões

Um parque possui atrações infantis e radicais. Toda atração possui nome, capacidade máxima e quantidade de pessoas aguardando na fila. As atrações infantis custam R$ 15,00 por pessoa, enquanto as radicais custam R$ 25,00 por pessoa, acrescidos de uma taxa de manutenção de R$ 3,00 por pessoa.

Modelagem guiada: Atracao (String nome, int capacidadeMaxima, int pessoasNaFila); AtracaoInfantil e AtracaoRadical (herdam de Atracao); Parque (ArrayList<Atracao> atracoes).

O parque deve permitir:

•  Cadastrar diferentes atrações em uma única lista;

•  Realizar uma rodada, atendendo até a capacidade máxima de cada atração e atualizando suas filas;

•  Calcular o faturamento total da rodada;

•  Identificar a atração com a maior fila restante.
