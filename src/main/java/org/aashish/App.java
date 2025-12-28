package org.aashish;

import org.aashish.dto.Product;
import org.aashish.dto.enums.NotificationType;
import org.aashish.service.impl.PrimeNotificationAlertObserver;
import org.aashish.service.impl.ProductStockNotifier;
import org.aashish.service.impl.RegularNotificationAlertObserver;

public class App 
{
    public static void main( String[] args )
    {
        ProductStockNotifier productStockNotifier =new ProductStockNotifier();
        productStockNotifier.add(new RegularNotificationAlertObserver());

        Product product=new Product();
        product.setId(1);
        product.setName("WASHING MACHINE");
        product.setAvailable(true);
        productStockNotifier.updateStockInfo(product, NotificationType.IN_STOCK);

        Product product1=new Product();
        product1.setId(2);
        product1.setName("IPHONE");
        product1.setAvailable(true);

        productStockNotifier.add(new PrimeNotificationAlertObserver());
        productStockNotifier.updateStockInfo(product1,NotificationType.PRIME_EXCLUSIVE);

        //This will be a kafka consumer or an API which will listen from product service, if any update from product this will get triggered

    }
}
