package ru.mirea.lab24.task2;
public class Client {
    public Chair chair;

    public void setChair(Chair chair) {
        this.chair = chair;
    }

    public void sit() {
        if (chair == null) {
            System.out.println("Клиент не может сесть: стул не выбран.");
            return;
        }
        System.out.println("Клиент сел на: " + chair.getDescription());
    }

    public void sit(Chair chair) {
        setChair(chair);
        sit();
    }
}
