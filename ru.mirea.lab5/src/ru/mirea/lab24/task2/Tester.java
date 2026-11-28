package ru.mirea.lab24.task2;
public class Tester {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();

        VictorianChair victorian = factory.createVictorianChair();
        System.out.println("Возраст викторианского стула: " + victorian.getAge());
        client.setChair(victorian);
        client.sit();

        MagicChair magic = factory.createMagicChair();
        magic.doMagic();
        client.sit(magic);

        FunctionalChair functional = factory.createFunctionalChair();
        System.out.println("FunctionalChair.sum(15, 27) = " + functional.sum(15, 27));
        client.sit(functional);
    }
}
