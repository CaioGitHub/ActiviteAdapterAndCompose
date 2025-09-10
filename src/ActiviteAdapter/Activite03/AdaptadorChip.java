package ActiviteAdapter.Activite03;

public class AdaptadorChip implements LeitorCartao {
    private LeitorCartaoChip leitor;

    public AdaptadorChip(LeitorCartaoChip leitor) {
        this.leitor = leitor;
    }

    @Override
    public void lerDados(String dados) {
        leitor.lerChip(dados);
    }
}
