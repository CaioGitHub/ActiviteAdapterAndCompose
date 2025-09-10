package ActiviteAdapter.Activite01;

public class AdaptadorTomada implements TomadaBrasileira {
    private SecadorAmericano secador;

    public AdaptadorTomada(SecadorAmericano secador) {
        this.secador = secador;
    }

    @Override
    public void ligarNaTomada() {
        System.out.println("Usando adaptador de tomada...");
        secador.plugInFlatPlug();
    }
}
