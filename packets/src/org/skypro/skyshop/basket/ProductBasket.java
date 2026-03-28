package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;

public class ProductBasket {
    private final Map<String, List<Product>> products = new HashMap<>();

    public void addProduct(Product product) {
        String name = product.getName();
        products.computeIfAbsent(name, k -> new ArrayList<>()).add(product);
    }

    public TreeMap<String, List<Product>> getProductsAsSortedMap() {
        return new TreeMap<>(products);
    }

    public void printContents() {
        if (products.isEmpty()) {
            System.out.println("в корзине пусто");
            return;
        }

        int specialCount = 0;
        TreeMap<String, List<Product>> sortedProducts = getProductsAsSortedMap();

        for (List<Product> productList : sortedProducts.values()) {
            for (Product product : productList) {
                System.out.println(product.toString());
                if (product.isSpecial()) {
                    specialCount++;
                }
            }
        }

        if (specialCount > 0) {
            System.out.println("Всего специальных товаров: " + specialCount);
        }
    }

    public boolean containsProduct(String name) {
        return products.containsKey(name) && !products.get(name).isEmpty();
    }

    public List<Product> removeProductsByName(String name) {
        List<Product> removedProducts = products.remove(name);
        if (removedProducts == null) {
            return new ArrayList<>();
        }
        return removedProducts;
    }

    public void clear() {
        products.clear();
    }
}