
package order;

import java.util.List;

import student.IStudent;

public interface IOrderQuery {

    List<IOrder> getPendingOrders();

    List<IOrder> getPreparingOrders();

    List<IOrder> getAllOrders();

    IOrder getOrderById(int orderId);

    List<IOrder> getOrdersByStudent(IStudent student);
}