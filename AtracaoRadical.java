public class AtracaoRadical extends Atracao {
    public AtracaoRadical(String nome, int capacidadeMaxima, int pessoasAguardando) {
        super(nome, capacidadeMaxima, pessoasAguardando);
    }
    
    @Override
    public double calcularFaturamento() {
        return 28 * pessoasAtendidas;
    }
}
