package order;

public interface IOrderProcessor extends IOrderPlacement, IOrderQuery {

    student.StudentOrderList getStudentOrderList();
    public void markOrderPreparing(int orderId);
    public void markOrderReady(int orderId);

}