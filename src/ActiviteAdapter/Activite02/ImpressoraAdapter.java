package ActiviteAdapter.Activite02;

public class ImpressoraAdapter implements NovaImpressora {
    private ImpressoraAntiga impressoraAntiga;

    public ImpressoraAdapter(ImpressoraAntiga impressoraAntiga) {
        this.impressoraAntiga = impressoraAntiga;
    }

    @Override
    public void imprimirDocumento(String doc) {
        impressoraAntiga.printar(doc);
    }
}
