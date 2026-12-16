public abstract class Atracao {
    protected String nome;
    protected int capacidadeMaxima;
    protected int pessoasAguardando;
    protected int pessoasAtendidas;

    public String getNome() {
        return nome;
    }
    
    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public int getPessoasAguardando() {
        return pessoasAguardando;
    }

    public Atracao(String nome, int capacidadeMaxima, int pessoasAguardando) {
        this.nome = nome;
        this.capacidadeMaxima = capacidadeMaxima;
        this.pessoasAguardando = pessoasAguardando;
    }

    public abstract double calcularFaturamento();

    public void realizarRodada() {
        pessoasAtendidas = Math.min(capacidadeMaxima, pessoasAguardando);

        pessoasAguardando = pessoasAguardando - pessoasAtendidas;
    }
}
