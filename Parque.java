import java.util.ArrayList;

public class Parque {
    private ArrayList<Atracao> atracoes = new ArrayList<>();

    public Parque() {
    
    }

    public void cadastrarAtracao(Atracao atracao) {
        atracoes.add(atracao);
    }

    public double calcularFaturamentoTotal() {
        double total = 0;

        for (int i = 0; i < atracoes.size(); i++) {
            total = total + atracoes.get(i).calcularFaturamento();
        }

        return total;
    }

    public Atracao identificarMaiorFila() {
        Atracao maior = atracoes.get(0);

        for (int i = 1; i < atracoes.size(); i++) {
            if (atracoes.get(i).getPessoasAguardando() > maior.getPessoasAguardando()) {
                maior = atracoes.get(i);
            }
        }

        return maior;
    }

    public void realizarRodada() {
        for (int i = 0; i < atracoes.size(); i++) {
            atracoes.get(i).realizarRodada();
        }
    }
}

