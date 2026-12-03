package heranca_polimorfismo.polimorfismo.aviacao;

public class F22Raptor extends AviaoDeGuerra {
    @Override
    public void atacar() {
        System.out.println("O F-22 Raptor ativa o modo furtivo e dispara mísseis AIM-120 AMRAAM além do alcance visual!");
    }
}
