package staff;

import notification.INotificationSystem;
import order.IOrder;
import order.IOrderProcessor;
import student.IStudent;
import student.IStudentOrder;


public class Staff implements IStaff {

    private final IOrderProcessor orderProcessor;

    private final INotificationSystem notificationSystem;

    private boolean loggedIn = false;


    public Staff(IOrderProcessor orderProcessor, INotificationSystem notificationSystem) {
        this.orderProcessor = orderProcessor;
        this.notificationSystem = notificationSystem;
    }

    public boolean register(String name, String id, String password) {

        return false;
    }

    public boolean login(String username, String password) {
        if (IStaff.ADMIN_USERNAME.equals(username) && IStaff.ADMIN_PASSWORD.equals(password)) {
            loggedIn = true;
            return true;
        }
        return false;
    }

    public void logout() {
        loggedIn = false;
    }

    public Staff getLoggedInUser() {
        return loggedIn ? this : null;
    }

    public java.util.List<IOrder> getPendingOrders() {
        return orderProcessor.getPendingOrders();
    }
    public java.util.List<IOrder> getPreparingOrders() {
        return orderProcessor.getPreparingOrders();
    }

    public void markOrderPreparing(int orderId) {
        orderProcessor.markOrderPreparing(orderId);
        IStudent student = null;
        for (student.IStudentOrder so : (orderProcessor.getStudentOrderList())
                .getStudentOrders()) {
            if (so.getOrder().getOrderId() == orderId) {
                student = so.getStudent();
                break;
            }
        }
        if (student != null) {
            notificationSystem.notifyStudent(
                    "Order " + orderId + " for student " + student.getStudentId() + " is now Preparing.");
        }
    }

    public void markOrderReady(int orderId) {
        orderProcessor.markOrderReady(orderId);
        IStudent student = null;
        for (IStudentOrder so : orderProcessor.getStudentOrderList().getStudentOrders()) {
            if (so.getOrder().getOrderId() == orderId) {
                student = so.getStudent();
                break;
            }
        }
        if (student != null) {
            notificationSystem.notifyStudent(
                    "Order " + orderId + " for student " + student.getStudentId() + " is Ready for Pickup!");
        }
    }


    public IOrder getOrderById(int orderId) {
        return orderProcessor.getOrderById(orderId);
    }

}
