import java.time.LocalDate;
import java.util.UUID;

public class TestDataGenerator {
    public static Parcel generateParcel(ParcelType parcelType) {

        String description = UUID.randomUUID().toString(); // Пример: "f47ac10b-58cc-4372-a567-0e02b2c3d479"
        int weight = 31; // Значение выбрано для тестирования (не равно 0 и 1)
        String deliveryAddress = "Deliver me to this address.";
        int sendDay = LocalDate.now().getDayOfMonth();

        // STANDARD
        if (parcelType.equals(ParcelType.STANDARD)) { // Вместо instanceof
            return new StandardParcel(description, weight, deliveryAddress, sendDay);
        }

        // PERISHABLE
        if (parcelType.equals(ParcelType.PERISHABLE)) {
            int timeToLive = 3; // Содержит целое число, — срок в днях, за который посылка не испортится.
            sendDay = LocalDate.now().getDayOfMonth();

            return new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
        }

        // FRAGILE
        return new FragileParcel(description, weight, deliveryAddress, sendDay);
    }
}
