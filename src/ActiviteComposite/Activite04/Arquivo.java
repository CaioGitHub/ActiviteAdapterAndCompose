package ActiviteComposite.Activite04;

public class Arquivo implements ItemSistema {
    private String nome;

    public Arquivo(String nome) {
        this.nome = nome;
    }

    @Override
    public void exibir(String prefixo) {
        System.out.println(prefixo + "Arquivo: " + nome);
    }
}
