package org.aashish.service.impl;

import org.aashish.dto.Product;
import org.aashish.dto.enums.NotificationType;
import org.aashish.service.NotificationAlertObserver;


public class PrimeNotificationAlertObserver implements NotificationAlertObserver {


    @Override
    public void update(Product product) {
        //lookup list of users opt of notification and post those users on kafka so further notification service can send notification.
        System.out.println("PRIME USERS NOTIFIED");
    }

    @Override
    public boolean supports(NotificationType notificationType) {
        return true;
    }

}
