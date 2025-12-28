package org.aashish.service.impl;

import org.aashish.dto.Product;
import org.aashish.dto.enums.NotificationType;
import org.aashish.service.NotificationAlertObserver;

public class RegularNotificationAlertObserver implements NotificationAlertObserver {

    @Override
    public void update(Product product) {
        //Here we will have a lookup to all the regular users who opted for to notify me for this product, from here on we will implement DB look up and sends it further to a kafka producer ,
        //those messages will be listened by a horizontally scalable MS , with single responsibility of just sending the notification
        System.out.println("REGULAR USERS NOTIFIED");
    }

    @Override
    public boolean supports(NotificationType type) {
        return type != NotificationType.PRIME_EXCLUSIVE;
    }
}
