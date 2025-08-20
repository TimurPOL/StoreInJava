package onlineStore.sort;

import onlineStore.Product;

import java.util.Comparator;

public class UnderPriceComporator implements Comparator<Product> {

    @Override
    public int compare(Product o1, Product o2) {
       return Double.compare(o2.getPrice(),o1.getPrice());
    }
}
