package onlineStore.sort;

import onlineStore.Product;

import java.util.Comparator;

public class UnderSortName implements Comparator<Product> {
    @Override
    public int compare(Product o1, Product o2) {
        return o2.getName().compareTo(o1.getName());
    }
}
