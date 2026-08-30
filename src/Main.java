//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Animal animal1 = new Cachorro();
    Cachorro cachorro = new Cachorro();
    Animal animal2 = new Gato();
    Peixe peixe = new Peixe();

    animal1.emitirSom();
    cachorro.emitirSom();
    cachorro.Morder();

    animal2.emitirSom();
    peixe.emitirSom();
}
