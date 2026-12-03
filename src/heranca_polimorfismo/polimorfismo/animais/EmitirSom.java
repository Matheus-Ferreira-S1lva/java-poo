package heranca_polimorfismo.polimorfismo.animais;

public class EmitirSom {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Animal animal2 = new Cachorro();

        animal.emitirSom();
        animal2.emitirSom();
    }
}
