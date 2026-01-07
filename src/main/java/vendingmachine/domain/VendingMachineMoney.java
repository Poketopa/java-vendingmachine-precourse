package vendingmachine.domain;

public class VendingMachineMoney {
    private int money;

    public VendingMachineMoney(int money) {
        validate(money);
        this.money = money;
    }

    private void validate(int money){
        if(money % 10 != 0){
            throw new IllegalArgumentException();
        }
    }

    public int getMoney() {
        return money;
    }
}
