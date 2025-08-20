package onlineStore.learnThread;
//Завдання "Банк"
//Є клас BankAccount з методом withdraw(int amount).
// Створи 3 потоки, які намагаються зняти гроші одночасно.
// Забезпеч правильну синхронізацію, щоб уникнути перевитрати коштів.
public class BankAccount {
        public double balance;

        public BankAccount(int ballance){
            this.balance = ballance;
        }

        public synchronized void withdraw(int count){
            if (balance >= count) {
                System.out.println(Thread.currentThread().getName() + " намагається зняти " + count);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                balance -= count;
                System.out.println(Thread.currentThread().getName() + " успішно зняв кошти. Залишок: " + balance);
            } else {
                System.out.println(Thread.currentThread().getName() + " не зміг зняти кошти. Недостатньо балансу: " + balance);
            }
           }
    public static void main(String[] args) {

        BankAccount bankAccount = new BankAccount(1500);
        Thread thread = new Thread((() -> bankAccount.withdraw(700)));
        Thread thread2 = new Thread((() -> bankAccount.withdraw(700)));
        Thread thread3 = new Thread((() -> bankAccount.withdraw(1000)));
        thread.start();
        thread2.start();
        thread3.start();
    }
}
