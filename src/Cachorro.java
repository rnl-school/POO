class Cachorro extends Animal {

    public void Morder()
    {
        System.out.println("Mordendo!");
    }
    
    @Override
    public void emitirSom() {
        System.out.println("Au au!");
    }
}