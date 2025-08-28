package payment;

import student.IStudent;

public class VisaPayment implements IPaymentMethod {
    @Override
    public boolean pay(double amount, IStudent student) {
        System.out.println("Thank you! Your Visa payment of " + amount + " EGP was completed successfully. Have a wonderful day!");
        return true;
    }
}
