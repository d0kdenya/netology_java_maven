package com.example;

import com.example.cart.Cart;
import com.example.cart.CartItem;
import com.example.cart.CartService;
import com.example.category.Category;
import com.example.checkout.CheckoutService;
import com.example.delivery.DeliveryService;
import com.example.delivery.DummyDeliveryService;
import com.example.generator.IdGenerator;
import com.example.logger.Logger;
import com.example.order.InMemoryOrderRepository;
import com.example.order.Order;
import com.example.order.OrderRepository;
import com.example.payment.ConsolePaymentProcessor;
import com.example.payment.PaymentProcessor;
import com.example.product.InMemoryProductRepository;
import com.example.product.Product;
import com.example.product.ProductRepository;
import com.example.product.ProductService;
import com.example.rating.RatingService;
import com.example.recommendation.RecommendationService;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final int CMD_LIST = 1;
    private static final int CMD_SEARCH = 2;
    private static final int CMD_ADD = 3;
    private static final int CMD_CART = 4;
    private static final int CMD_CHECKOUT = 5;
    private static final int CMD_RATE = 6;
    private static final int CMD_RECOMMEND = 7;
    private static final int CMD_TRACK = 8;
    private static final int CMD_REPEAT = 9;
    private static final int CMD_RETURN = 10;
    private static final int CMD_EXIT = 0;

    public static void main(String[] args) {
        Logger log = Logger.getInstance();
        log.log("Запуск магазина");

        ProductRepository productRepo = new InMemoryProductRepository();
        OrderRepository orderRepo = new InMemoryOrderRepository();
        seedData(productRepo);

        ProductService products = new ProductService(productRepo);
        RatingService rating = new RatingService(productRepo);
        RecommendationService recs = new RecommendationService(productRepo);
        Cart cart = new Cart();
        CartService cartService = new CartService(cart);
        PaymentProcessor payment = new ConsolePaymentProcessor();
        DeliveryService delivery = new DummyDeliveryService();
        CheckoutService checkout = new CheckoutService(payment, delivery, orderRepo);

        Scanner sc = new Scanner(System.in);

        loop:
        while (true) {
            printMenu();
            int cmd = readInt(sc, "Ваш выбор: ");
            try {
                switch (cmd) {
                    case CMD_LIST:
                        products.listAll().forEach(System.out::println);
                        break;
                    case CMD_SEARCH:
                        handleSearch(sc, products);
                        break;
                    case CMD_ADD:
                        long id = readLong(sc, "ID товара: ");
                        int qty = readInt(sc, "Количество: ");
                        cartService.add(products.getOrThrow(id), qty);
                        System.out.println("Итого в корзине: " + money(cartService.totalCents()));
                        break;
                    case CMD_CART:
                        showCart(cart);
                        break;
                    case CMD_CHECKOUT:
                        Order order = checkout.checkout(cart);
                        System.out.println(order);
                        break;
                    case CMD_RATE:
                        long pid = readLong(sc, "ID товара: ");
                        int stars = readInt(sc, "Оценка (1..5): ");
                        rating.rate(products.getOrThrow(pid), stars);
                        System.out.println("Спасибо за оценку!");
                        break;
                    case CMD_RECOMMEND:
                        Category cat = readCategory(sc);
                        List<Product> list = recs.topInCategory(cat);
                        System.out.println("Топ в категории " + cat + ":");
                        list.forEach(System.out::println);
                        break;
                    case CMD_TRACK:
                        String code = readLine(sc, "Трек-код: ");
                        System.out.println(checkout.track(code));
                        break;
                    case CMD_REPEAT:
                        long oid = readLong(sc, "ID заказа: ");
                        System.out.println("Повтор: " + checkout.repeat(oid));
                        break;
                    case CMD_RETURN:
                        long ro = readLong(sc, "ID заказа (доставленного): ");
                        checkout.returnOrder(ro);
                        System.out.println("Возврат инициирован.");
                        break;
                    case CMD_EXIT:
                        log.log("Завершение работы");
                        break loop;
                    default:
                        System.out.println("Неизвестная команда");
                }
            } catch (Exception e) {
                log.log("Ошибка: " + e.getMessage());
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== МАГАЗИН =====");
        System.out.println(CMD_LIST + ". Список товаров");
        System.out.println(CMD_SEARCH + ". Поиск/Фильтр");
        System.out.println(CMD_ADD + ". Добавить в корзину");
        System.out.println(CMD_CART + ". Показать корзину");
        System.out.println(CMD_CHECKOUT + ". Оформить заказ");
        System.out.println(CMD_RATE + ". Оценить товар");
        System.out.println(CMD_RECOMMEND + ". Рекомендации по категории");
        System.out.println(CMD_TRACK + ". Трекинг заказа");
        System.out.println(CMD_REPEAT + ". Повторить заказ");
        System.out.println(CMD_RETURN + ". Вернуть заказ");
        System.out.println(CMD_EXIT + ". Выход");
    }

    private static void handleSearch(Scanner sc, ProductService products) {
        String kw = readLine(sc, "Ключевое слово (Enter пропустить): ");
        String brand = readLine(sc, "Бренд (Enter пропустить): ");
        Integer min = readNullableInt(sc, "Мин. цена (копейки, Enter пропустить): ");
        Integer max = readNullableInt(sc, "Макс. цена (копейки, Enter пропустить): ");
        Category cat = readCategoryOrNull(sc, "Категория (Enter пропустить): ");
        List<Product> res = products.search(kw, min, max, brand.isBlank() ? null : brand, cat);
        if (res.isEmpty()) System.out.println("Ничего не найдено");
        else res.forEach(System.out::println);
    }

    private static void showCart(Cart cart) {
        if (cart.isEmpty()) {
            System.out.println("Корзина пуста");
            return;
        }
        System.out.println("Корзина:");
        for (CartItem i : cart.getItems()) {
            System.out.println("- " + i.getProduct().getName() + " x" + i.getQty()
                    + " = " + money(i.getTotalCents()));
        }
        System.out.println("Итого: " + money(cart.totalCents()));
    }

    private static String money(int cents) {
        return (cents / 100) + "." + String.format("%02d", cents % 100) + "₽";
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try { return Integer.parseInt(s); }
            catch (NumberFormatException e) { System.out.println("Введите целое число"); }
        }
    }
    private static Integer readNullableInt(Scanner sc, String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine().trim();
        if (s.isEmpty()) return null;
        try { return Integer.parseInt(s); }
        catch (NumberFormatException e) { System.out.println("Некорректно, пропускаем"); return null; }
    }
    private static long readLong(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try { return Long.parseLong(s); }
            catch (NumberFormatException e) { System.out.println("Введите целое число"); }
        }
    }
    private static String readLine(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }
    private static Category readCategory(Scanner sc) {
        while (true) {
            System.out.print("Категория " + java.util.Arrays.toString(Category.values()) + ": ");
            String s = sc.nextLine().trim().toUpperCase();
            try { return Category.valueOf(s); }
            catch (Exception e) { System.out.println("Неверная категория"); }
        }
    }
    private static Category readCategoryOrNull(Scanner sc, String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine().trim();
        if (s.isEmpty()) return null;
        try { return Category.valueOf(s.toUpperCase()); }
        catch (Exception e) { System.out.println("Неверная категория, пропускаем"); return null; }
    }

    private static void seedData(ProductRepository repo) {
        repo.save(new Product(IdGenerator.nextId(), "Смартфон X100", "XBrand", Category.ELECTRONICS, 4599900));
        repo.save(new Product(IdGenerator.nextId(), "Наушники BassPro", "Soundy", Category.ELECTRONICS, 799900));
        repo.save(new Product(IdGenerator.nextId(), "Книга: Чистый код", "Prentice", Category.BOOKS, 329900));
        repo.save(new Product(IdGenerator.nextId(), "Фитнес-браслет FitMe", "Sportify", Category.SPORTS, 199900));
        repo.save(new Product(IdGenerator.nextId(), "Кофе арабика 1кг", "CoffeeCo", Category.GROCERY, 149900));
        repo.save(new Product(IdGenerator.nextId(), "Крем увлажняющий", "BeautyLab", Category.BEAUTY, 59900));
        repo.save(new Product(IdGenerator.nextId(), "Подушка ортопедическая", "HomeWell", Category.HOME, 259900));
    }
}
