package ru.mirea.lab24.task2;
public class MagicChair implements Chair {
    public void doMagic() {
        System.out.println("Магический стул парит в воздухе!");
    }

    @Override
    public String getDescription() {
        return "Магический стул";
    }
}
