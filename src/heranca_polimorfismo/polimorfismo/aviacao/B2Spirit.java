package heranca_polimorfismo.polimorfismo.aviacao;

public class B2Spirit extends AviaoDeGuerra {
    @Override
    public void atacar() {
        System.out.println("O B-2 Spirit cruza os radares sem ser detectado e lança bombas guiadas por GPS (JDAM)!");
    }
}
