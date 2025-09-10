import ActiviteAdapter.Activite01.SecadorAmericano;
import ActiviteAdapter.Activite01.TomadaBrasileira;
import ActiviteAdapter.Activite02.ImpressoraAdapter;
import ActiviteAdapter.Activite02.ImpressoraAntiga;
import ActiviteAdapter.Activite02.ImpressoraFactory;
import ActiviteAdapter.Activite02.NovaImpressora;
import ActiviteAdapter.Activite03.*;
import ActiviteComposite.Activite04.Arquivo;
import ActiviteComposite.Activite04.Pasta;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Exercício 01 - Adapter
        //SecadorAmericano secador = new SecadorAmericano();
        //TomadaBrasileira tomada = new ActiviteAdapter.Activite01.AdaptadorTomada(secador);
        //tomada.ligarNaTomada();

        //Exercício 02 - Adapter
        //NovaImpressora impressora = ImpressoraFactory.criarImpressoraAdaptada();
        //impressora.imprimirDocumento("Contrato importante");

        //Exercício 03 - Adapter
        //LeitorCartao leitor1 = new AdaptadorTarja(new LeitorCartaoAntigo());
        //LeitorCartao leitor2 = new AdaptadorChip(new LeitorCartaoChip());
        //leitor1.lerDados("1234-5678-9012-3456");
        //leitor2.lerDados("ABCD-EFGH-IJKL-MNOP");

        //Exercício 04 - Composite
        //Pasta raiz = new Pasta("Raiz");
        //Pasta documentos = new Pasta("Documentos");
        //Pasta imagens = new Pasta("Imagens");

        //Arquivo arquivo1 = new Arquivo("Curriculo.pdf");
        //Arquivo arquivo2 = new Arquivo("Foto.png");
        //Arquivo arquivo3 = new Arquivo("Relatorio.docx");

        //documentos.adicionar(arquivo1);
        //imagens.adicionar(arquivo2);
        //raiz.adicionar(documentos);
        //raiz.adicionar(imagens);
        //raiz.adicionar(arquivo3);

        //raiz.exibir("");
    }
}