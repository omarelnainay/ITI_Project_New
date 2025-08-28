package order;

import student.IStudent;

public interface IOrderPlacement {

    void placeOrder(IOrder order, IStudent student);

}