interface PaymentStrategy {
    void pay(double amt);
}

class CreditCardPayment implements PaymentStrategy {
    public void pay(double amt) {
        System.out.println("Kartu Kredit: Rp" + (int) amt);
    }
}

class EWalletPayment implements PaymentStrategy {
    public void pay(double amt) {
        System.out.println("E-Wallet: Rp" + (int) amt);
    }
}

class TransferPayment implements PaymentStrategy {
    public void pay(double amt) {
        System.out.println("Transfer Bank: Rp" + (int) amt);
    }
}

class Checkout {
    private PaymentStrategy strategy;

    void setStrategy(PaymentStrategy s) {
        this.strategy = s;
    }

    void process(double amt) {
        strategy.pay(amt);
    }
}

public class Main {
    public static void main(String[] args) {
        Checkout c = new Checkout();

        c.setStrategy(new CreditCardPayment());
        c.process(150000);

        c.setStrategy(new EWalletPayment());
        c.process(150000);

        c.setStrategy(new TransferPayment());
        c.process(150000);
    }
}