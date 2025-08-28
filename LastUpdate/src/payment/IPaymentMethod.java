package payment;

import student.IStudent;

public interface IPaymentMethod {
    boolean pay(double amount, IStudent student);
}