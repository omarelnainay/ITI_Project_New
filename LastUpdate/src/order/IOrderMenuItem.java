package order;

import menu.IMenuItem;

public interface IOrderMenuItem {
    IMenuItem getMenuItem();

    IOrder getOrder();
}