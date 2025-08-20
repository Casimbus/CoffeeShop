package coffee.order;

public class Order {

    private int number;
    private String person;

    public Order(int number, String person) {
        this.number = number;
        this.person = person;
    }

    public int getNumber() {
        return number;
    }

    public String getPerson() {
        return person;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setPerson(String person) {
        this.person = person;
    }

    @Override
    public String toString() {
        return "Order Nr." + number + " | " + person;
    }
}
