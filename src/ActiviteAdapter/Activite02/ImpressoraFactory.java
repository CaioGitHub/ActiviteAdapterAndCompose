package ActiviteAdapter.Activite02;

public class ImpressoraFactory {
    public static NovaImpressora criarImpressoraAdaptada() {
        ImpressoraAntiga antiga = new ImpressoraAntiga();
        return new ImpressoraAdapter(antiga);
    }
}
