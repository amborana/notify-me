package org.aashish.service;

import org.aashish.dto.Product;
import org.aashish.dto.enums.NotificationType;

public interface NotificationAlertObserver {

    void update(Product product);
    boolean supports(NotificationType notificationType);
}
