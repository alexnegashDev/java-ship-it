import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class DeliveryApp {

    /*
        В консольном интерфейсе создайте отдельный список с отправлениями, поддерживающими трекинг.
        При добавлении новой хрупкой посылки добавляйте её в этот список.
        Также добавьте отдельный пункт в меню, который будет вызывать метод reportStatus для всех посылок,
        поддерживающих трекинг. Значение newLocation при этом должно вводиться пользователем.

        В классе консольного интерфейса создайте сразу три коробки — по одной для каждого типа посылок.
        При добавлении новой посылки сразу помещайте её в соответствующую коробку.
        Также добавьте опцию Показать содержимое коробки,
        которая выводит список с описанием посылок для выбранного пользователем типа коробки.
    */

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();

    // В консольном интерфейсе создайте отдельный список с отправлениями, поддерживающими трекинг.
    private static final List<Parcel> trackableParcels = new ArrayList<>();

    // Все созданные коробки
    private static final List<ParcelBox<Parcel>> allBoxes = new ArrayList<>();

    public static void main(String[] args) {
        // В классе консольного интерфейса создайте сразу три коробки — по одной для каждого типа посылок.
        int numbersOfBoxesToCreate = 3;
        int maxBoxWeight = 10;
        generateParcelBoxes(numbersOfBoxesToCreate, maxBoxWeight);

        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> createOneParcel();
                case 2 -> sendParcels();
                case 3 -> calculateCosts();
                case 4 -> showBoxContent();
                case 5 -> trackParcel();
                case 0 -> running = false;
                default -> System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\nВыберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Показать содержимое коробки"); // Добавлен еще подпункт
        System.out.println("5 — Отследить посылки"); // Добавлен еще подпункт
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void createOneParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        ParcelType parcelType;
        String description;
        int weight;
        String deliveryAddress;
        int sendDay;
        int timeToLive = 0;

        // Type
        System.out.println("\nУкажите тип посылки:");
        System.out.println("1 - Стандартная посылка");
        System.out.println("2 - Скоропортящаяся посылка");
        System.out.println("3 - Хрупкая посылка");
        switch (Integer.parseInt(scanner.nextLine())) {
            case 1 -> parcelType = ParcelType.STANDARD;
            case 2 -> parcelType = ParcelType.PERISHABLE;
            case 3 -> parcelType = ParcelType.FRAGILE;
            // Error detection
            default -> {
                System.out.println("Неверно указан тип посылки.");
                return;
            }
        }

        // Time to live (Только для скоропортящейся посылки)
        if (parcelType == ParcelType.PERISHABLE) {
            System.out.println("Укажите срок хранения скоропортящейся посылки:");
            timeToLive = Integer.parseInt(scanner.nextLine());
            // Error detection
            if (timeToLive <= 0) {
                System.out.println("Неверно указан срок хранения посылки.");
                return;
            }
        }

        // Description
        System.out.println("Укажите краткое описание:");
        description = scanner.nextLine();
        // No error detection

        // Weight
        System.out.println("Укажите вес посылки:");
        weight = Integer.parseInt(scanner.nextLine());
        // Error detection
        if (weight < 0) {
            System.out.println("Неверно указан вес посылки.");
            return;
        }

        // Delivery address
        System.out.println("Укажите адрес доставки:");
        deliveryAddress = scanner.nextLine();
        // No error detection

        // Send day
        System.out.println("Укажите число месяца при отправке:");
        sendDay = Integer.parseInt(scanner.nextLine());
        // Error detection
        if (sendDay < 0 || sendDay > 31) {
            System.out.println("Неверно указан день отправки посылки.");
            return;
        }

        // Добавление посылок в общий список
        Parcel newParcel; // Полиморфизм

        switch (parcelType) {
            case STANDARD -> newParcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
            case PERISHABLE -> newParcel = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
            default -> {
                // FRAGILE
                newParcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
                trackableParcels.add(newParcel); // Добавление хрупкой посылки в отдельный список
            }
        }

        allParcels.add(newParcel);
        // При добавлении новой посылки сразу помещайте её в соответствующую коробку.
        tryToAddParcelToAnyBox(newParcel);
    }

    private static void showBoxContent() {
        System.out.println("Выберите коробку, чтоб показать содержимое:");
        // Меню
        for (int i = 0; i < allBoxes.size(); i++) {
            ParcelBox<Parcel> box = allBoxes.get(i);

            List<Parcel> boxParcels = box.getAllParcels();
            String str = "   " + (i + 1) + " коробка (";

            if (boxParcels.isEmpty()) str += "пустая";
            else str += "содержит посылок: " + boxParcels.size();

            str+= ")";

            System.out.println(str);
        }
        // Обработка пользовательского ввода
        int userInput = Integer.parseInt(scanner.nextLine());
        // Error detection
        if (userInput <= 0 || userInput > allBoxes.size()) {
            System.out.println("Неправильно указан номер коробки.");
            return;
        }

        // Основной функционал
        List<Parcel> parcelsInABox = allBoxes.get(userInput - 1).getAllParcels(); // (-1) т.к. ндексация в массивах начинаются с 0
        System.out.println("Содержимое " + userInput + "-й коробки:");
        for (int i = 0; i < parcelsInABox.size(); i++) {
            Parcel parcel = parcelsInABox.get(i);
            System.out.println("  " + (i + 1) + "-я посылка:");
            System.out.println(parcel);
        }

        if (parcelsInABox.isEmpty()) System.out.println("  Посылок в коробке нет.");
    }

    private static void generateParcelBoxes(int numbersOfBoxesToCreate, int maxBoxWeight) {
        for (int i = 0; i < numbersOfBoxesToCreate; i++) {
            allBoxes.add(new ParcelBox<>(maxBoxWeight));
        }
    }

    private static void tryToAddParcelToAnyBox(Parcel newParcel) {
        for (int i = 0; i < allBoxes.size(); i++) {
            ParcelBox<Parcel> box = allBoxes.get(i);

            System.out.println("Пробуем добавить посылку в коробку:");
            if (box.addParcel(newParcel)) {
                System.out.println("    Посылка добавлена в коробку N" + (i + 1) + ".");
                return; // Exit
            }
        }

        // Создайте коробку большего размера.
        System.out.println("\nНе получилось добавить посылку ни в одну из созданных коробок.");
    }

    private static void trackParcel() {
        System.out.println("Местонахождение посылок, поддерживающих трекинг:");
        for (int i = 0; i < trackableParcels.size(); i++) {

            Parcel parcel = trackableParcels.get(i); // index = userInput - 1

            if (parcel instanceof FragileParcel) {
                FragileParcel fragileParcel = (FragileParcel) parcel;

                System.out.println("  " + (i + 1) + "-я посылка:");
                System.out.println(parcel);

                String newLocation = selectRandomAddresses();
                fragileParcel.reportStatus(newLocation);
            }

        }

        if (trackableParcels.isEmpty()) {
            System.out.println("  Таких посылок нет.");
        }
    }

    private static String selectRandomAddresses() {
        ArrayList<String> listOfAddresses = new ArrayList<>(10);
        listOfAddresses.add("г.Москва, ул.Лесная, д.17, корп.3, подъезд 2, этаж 4, кв.89.");
        listOfAddresses.add("г.Санкт‑Петербург, пр.Энгельса, д.95, лит.А, офис 112.");
        listOfAddresses.add("г.Казань, ул.Баумана, д.42, пом.7.");
        listOfAddresses.add("г.Екатеринбург, ул.Малышева, д.86, этаж 3, блок B.");
        listOfAddresses.add("г.Новосибирск, Красный проспект, д.33, оф.205.");
        listOfAddresses.add("г.Нижний Новгород, ул.Большая Покровская, д.51, вход с торца.");
        listOfAddresses.add("г.Самара, ул.Куйбышева, д.108, цокольный этаж.");
        listOfAddresses.add("г.Ростов‑на‑Дону, пр.Будённовский, д.67, секция 3.");
        listOfAddresses.add("г.Уфа, ул.Ленина, д.29, помещ.14.");
        listOfAddresses.add("г.Пермь, Комсомольский проспект, д.74, офис 301.");

        // Выбрать произвольный адрес
        Random rand = new Random();
        int randomIndex = rand.nextInt(listOfAddresses.size());

        return listOfAddresses.get(randomIndex);
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        int totalCost = 0;
        for (Parcel parcel : allParcels) {
            int parcelCost = parcel.calculateDeliveryCost();
            totalCost += parcelCost;
        }

        System.out.println("Общая стоимость всех доставок составила: " + totalCost + " усл. ед.");
    }

}