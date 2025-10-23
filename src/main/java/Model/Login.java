package Model;

public class Login {
    private int id;
    private int pin_number;
    private double card_number;
    private float balance;
    private String customer_name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPin_number() {
        return pin_number;
    }

    public void setPin_number(int pin_number) {
        this.pin_number = pin_number;
    }

    public double getCard_number() {
        return card_number;
    }

    public void setCard_number(float card_number) {
        this.card_number = card_number;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }
}
