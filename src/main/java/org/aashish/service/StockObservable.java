package org.aashish.service;

import org.aashish.dto.Product;
import org.aashish.dto.enums.NotificationType;

public interface StockObservable {
    void add(NotificationAlertObserver notificationAlertObserver);
    void remove(NotificationAlertObserver notificationAlertObserver);
    void notifyAvailability(Product product,NotificationType type);
    void updateStockInfo(Product product, NotificationType notificationType);

}
