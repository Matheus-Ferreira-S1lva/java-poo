package heranca_polimorfismo.polimorfismo.aviacao;

import java.util.ArrayList;
import java.util.List;

public class AtaqueAereo {
    public static void main(String[] args) {
        List<AviaoDeGuerra> esquadrao = new ArrayList<>();
        esquadrao.add(new F22Raptor());
        esquadrao.add(new B2Spirit());
        esquadrao.add(new A10Thunderbolt());

        System.out.println("Esquadrão de combate autorizado para engajar o alvo:\n");

        for (AviaoDeGuerra aviao : esquadrao) {
            aviao.atacar();
        }
    }
}
