package Model;

public class Deposit {
    private int deposit_id;
    private double card_number;
    private float deposit_amount;
    private int count_fivethousand;
    private int count_thousand;
    private int count_fivehundred;
    private int count_hundred;

    public int getDeposit_id() {
        return deposit_id;
    }

    public void setDeposit_id(int deposit_id) {
        this.deposit_id = deposit_id;
    }

    public double getCard_number() {
        return card_number;
    }

    public void setCard_number(double card_number) {
        this.card_number = card_number;
    }

    public float getDeposit_amount() {
        return deposit_amount;
    }

    public void setDeposit_amount(float deposit_amount) {
        this.deposit_amount = deposit_amount;
    }

    public int getCount_fivethousand() {
        return count_fivethousand;
    }

    public void setCount_fivethousand(int count_fivethousand) {
        this.count_fivethousand = count_fivethousand;
    }

    public int getCount_thousand() {
        return count_thousand;
    }

    public void setCount_thousand(int count_thousand) {
        this.count_thousand = count_thousand;
    }

    public int getCount_fivehundred() {
        return count_fivehundred;
    }

    public void setCount_fivehundred(int count_fivehundred) {
        this.count_fivehundred = count_fivehundred;
    }

    public int getCount_hundred() {
        return count_hundred;
    }

    public void setCount_hundred(int count_hundred) {
        this.count_hundred = count_hundred;
    }
}
