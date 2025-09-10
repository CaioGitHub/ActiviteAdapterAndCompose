package ActiviteComposite.Activite04;

import java.util.ArrayList;
import java.util.List;

public class Pasta implements ItemSistema {
    private String nome;
    private List<ItemSistema> itens = new ArrayList<>();

    public Pasta(String nome) {
        this.nome = nome;
    }

    public void adicionar(ItemSistema item) {
        itens.add(item);
    }

    @Override
    public void exibir(String prefixo) {
        System.out.println(prefixo + "Pasta: " + nome);
        for (ItemSistema item : itens) {
            item.exibir(prefixo + "  ");
        }
    }
}
