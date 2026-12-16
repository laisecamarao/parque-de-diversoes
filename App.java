public class App {
    public static void main(String[] args) {

        Parque parque = new Parque();

        AtracaoInfantil carrossel =
            new AtracaoInfantil("Carrossel", 20, 15);

        AtracaoRadical montanhaRussa = new AtracaoRadical("Montanha-russa", 30, 50);

        AtracaoInfantil rodaGigante = new AtracaoInfantil("Roda-gigante", 10, 8);

        parque.cadastrarAtracao(carrossel);
        parque.cadastrarAtracao(montanhaRussa);
        parque.cadastrarAtracao(rodaGigante);

        parque.realizarRodada();

        System.out.println("=+= RESULTADO DA RODADA =+=");

        System.out.println("faturamento total: " + parque.calcularFaturamentoTotal());

        Atracao maior = parque.identificarMaiorFila();

        System.out.println("atração com maior fila: " + maior.getNome());

        System.out.println("pssoas aguardando: " + maior.getPessoasAguardando());

        System.out.println("\n=+= FILAS RESTANTES =+=");

        System.out.println("carrossel: " +carrossel.getPessoasAguardando());

        System.out.println("montanha russa: " + montanhaRussa.getPessoasAguardando());

        System.out.println("roda-gigante: " + rodaGigante.getPessoasAguardando());
    }
}
