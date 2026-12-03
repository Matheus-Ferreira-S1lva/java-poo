package heranca_polimorfismo.polimorfismo.animais;

public class Cachorro extends Animal {
    @Override
    public void emitirSom() {
        System.out.printf("latido");
    }
}
