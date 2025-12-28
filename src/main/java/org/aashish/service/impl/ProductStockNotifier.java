package org.aashish.service.impl;

import org.aashish.dto.Product;
import org.aashish.dto.enums.NotificationType;
import org.aashish.service.StockObservable;
import org.aashish.service.NotificationAlertObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ProductStockNotifier implements StockObservable {
    List<NotificationAlertObserver> notificationAlertObservers = new ArrayList<>();

    @Override
    public void add(NotificationAlertObserver notificationAlertObserver) {
        notificationAlertObservers.add(notificationAlertObserver);
    }

    @Override
    public void remove(NotificationAlertObserver notificationAlertObserver) {
        notificationAlertObservers.remove(notificationAlertObserver);
    }

    @Override
    public void notifyAvailability(Product product, NotificationType notificationType) {
        notificationAlertObservers.stream().filter((a) -> a.supports(notificationType)).forEach((notificationAlertObserver -> CompletableFuture.runAsync(() -> {
            try {
                notificationAlertObserver.update(product);
            } catch (Exception e) {
                System.err.println("Failed to notify observer: " + e.getMessage());
            }
        })));
    }

    @Override
    public void updateStockInfo(Product product, NotificationType notificationType) {
        if (product.isAvailable()) {
            notifyAvailability(product, notificationType);
        }
    }
}
