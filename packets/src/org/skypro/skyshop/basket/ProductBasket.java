package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;
import java.util.stream.Collectors;

public class ProductBasket {
  private final Map<String, List<Product>> products = new HashMap<>();

  public void addProduct(Product product) {
    String name = product.getName();
    products.computeIfAbsent(name, k -> new ArrayList<>()).add(product);
  }

  public TreeMap<String, List<Product>> getProductsAsSortedMap() {
    return new TreeMap<>(products);
  }

// Новый метод для расчёта полной стоимости корзины
  public double getTotalCost() {
    return products.values().stream()
            .flatMap(Collection::stream)
            .mapToInt(product -> (int) product.getPrice())
            .sum();
  }

// Приватный метод для подсчёта специальных товаров
  private long getSpecialCount() {
    return products.values().stream()
            .flatMap(Collection::stream)
            .filter(Product::isSpecial)
            .count();
  }

  public void printContents() {
    if (products.isEmpty()) {
        System.out.println("в корзине пусто");
        return;
    }

    long specialCount = getSpecialCount();

    products.values().stream()
            .flatMap(Collection::stream)
            .forEach(product -> System.out.println(product.toString()));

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