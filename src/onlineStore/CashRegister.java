package onlineStore;

import onlineStore.intefeses.CashRegisterInterface;

public class CashRegister   {
    private double cash;

    public void addMoney(double amount){
        cash += amount;
    }
    public void showBalance(){
        System.out.println(cash);
    }
    public void buyList(){
        Store store = new Store();

    }
}
