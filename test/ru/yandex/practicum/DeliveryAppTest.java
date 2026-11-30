// JUnit

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;


public class DeliveryAppTest {
    /*
        Предлагаем вам протестировать следующие функции:
        1.  Вычисление стоимости посылки для каждого типа посылок.
        2.  Работа метода isExpired — метод должен корректно вычислять, не испортилась ли посылка.
        3.  Проверка добавления новой посылки в коробку.
            Если максимальный вес не превышен, посылка должна добавляться, а если превышен — нет.
        
        Для каждой из функций проверьте один-два стандартных сценария для разных входных данных и один граничный.
        Используйте JUnit для реализации юнит-тестов.
    */

    // 1.  Вычисление стоимости посылки для каждого типа посылок.
    @Test
    public void calculateDeliveryCostForStandardParcel() {
        StandardParcel parcel = (StandardParcel) generateParcelForTest(ParcelType.STANDARD);

        int cost = parcel.calculateDeliveryCost(); // * 2
        assertEquals((31 * ShippingCostPerUnit.STANDARD), cost, "Неверный расчет цены стандартной посылки.");
    }

    @Test
    public void calculateDeliveryCostForPerishableParcel() {
        PerishableParcel parcel = (PerishableParcel) generateParcelForTest(ParcelType.PERISHABLE);

        int cost = parcel.calculateDeliveryCost(); // * 3
        assertEquals((31 * ShippingCostPerUnit.PERISHABLE), cost, "Неверный расчет цены скоропортящейся посылки.");
    }

    @Test
    public void calculateDeliveryCostForFragileParcel() {
        FragileParcel parcel = (FragileParcel) generateParcelForTest(ParcelType.FRAGILE);

        int cost = parcel.calculateDeliveryCost(); // * 4
        assertEquals((31 * ShippingCostPerUnit.FRAGILE), cost, "Неверный расчет цены хрупкой посылки.");
    }

    private Parcel generateParcelForTest(ParcelType parcelType) {

        String description;
        int weight = 31; // Значение выбрано для тестирования (не равно 0 и 1)
        String deliveryAddress = "Deliver me to this address.";
        int sendDay = LocalDate.now().getDayOfMonth();
        int costPerItem;

        // STANDARD
        if (parcelType.equals(ParcelType.STANDARD)) { // Вместо instanceof
            description = "I am a standard parcel.";
            return new StandardParcel(description, weight, deliveryAddress, sendDay);
        }
        
        // PERISHABLE
        if (parcelType.equals(ParcelType.PERISHABLE)) {
            description = "I am a perishable parcel.";

            int timeToLive = 3; // Содержит целое число, — срок в днях, за который посылка не испортится.
            sendDay = LocalDate.now().getDayOfMonth();

            return new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
        }
        
        // FRAGILE
        // parcelType.equals(ParcelType.FRAGILE)
        description = "I am a fragile parcel.";
        return new FragileParcel(description, weight, deliveryAddress, sendDay);
    }

    // 2. Работа метода isExpired — метод должен корректно вычислять, не испортилась ли посылка.
    //    Возможный выход за пределы месяца можно игнорировать.
    @Test
    public void checkIfPerishableParcelIsExpired() {
        PerishableParcel parcel = (PerishableParcel) generateParcelForTest(ParcelType.PERISHABLE);

        int currentDay = parcel.getSendDay() + parcel.getTimeToLive(); // 0 - последний день

        boolean result = parcel.isExpired(currentDay + 1); // просроченный
        assertTrue(result, "Метод isExpired() выдал неверный ответ при истекшем сроке.");

        result = parcel.isExpired(currentDay); // 0 - последний день
        assertFalse(result, "Метод isExpired() выдал неверный ответ при последнем дне.");

        result = parcel.isExpired(currentDay - 1); // свежий товар
        assertFalse(result, "Метод isExpired() выдал неверный ответ для свежего срока.");
    }

    // 3.  Проверка добавления новой посылки в коробку.
    //     Если максимальный вес не превышен, посылка должна добавляться, а если превышен — нет.
    @Test
    public void checkIfParselIsAddedToTheBox() {
        // Новая коробка
        int maxBoxWeight = 10;
        ParcelBox box = new ParcelBox(maxBoxWeight);
        
        // Добавление легкой посылки
        StandardParcel p1 = (StandardParcel) generateParcelForTest(ParcelType.STANDARD);
        p1.setWeight(3);
        boolean result = box.addParcel(p1);
        assertTrue(result, "В коробку не добавляется посылка.");

        // Повторное добавление той же посылки
        result = box.addParcel(p1);
        assertFalse(result, "В коробку повторно добавилась одна и та же посылка.");
        
        // Добавление тяжелой посылки
        StandardParcel p2 = (StandardParcel) generateParcelForTest(ParcelType.STANDARD);
        p2.setWeight(15);
        result = box.addParcel(p2);
        assertFalse(result, "Коробка перегружена.");

        // Добавление посылки другого типа
        PerishableParcel p3 = (PerishableParcel) generateParcelForTest(ParcelType.PERISHABLE);
        result = box.addParcel(p3);
        assertFalse(result, "В коробку добавлена посылка другого типа.");
    }
}
