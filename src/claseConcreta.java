class Pajaro extends Animal implements Volador {

    Pajaro(String nombre) {
        super(nombre);
    }

    @Override
    void hacerSonido() {
        System.out.println("Pío pío");
    }

    @Override
    public void volar() {
        System.out.println("El pájaro está volando");
    }
}
