package ActiviteAdapter.Activite03;

public class AdaptadorTarja implements LeitorCartao {
    private LeitorCartaoAntigo leitor;

    public AdaptadorTarja(LeitorCartaoAntigo leitor) {
        this.leitor = leitor;
    }

    @Override
    public void lerDados(String dados) {
        leitor.lerTarjaMagnetica(dados);
    }
}
