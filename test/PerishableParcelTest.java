import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PerishableParcelTest {
    // 2. Работа метода isExpired — метод должен корректно вычислять, не испортилась ли посылка.
    //    Возможный выход за пределы месяца можно игнорировать.


    // Замечание:
    // Сам тест checkIfPerishableParcelIsExpired() нужно разделить на 3,
    // так как это разные тестовые сценарии и сами тесты стоит реализовывать по сценарию 1 тест - 1 проверка
    // Исправление:

    private PerishableParcel parcel;
    private int currentDay;

    @BeforeEach
    public void beforeEach() {
        parcel = (PerishableParcel) TestDataGenerator.generateParcel(ParcelType.PERISHABLE);
        currentDay = parcel.getSendDay() + parcel.getTimeToLive(); // 0 - последний день
    }

    @Test
    public void shouldReturnTrueIfPerishableParcelIsExpired() {
        boolean result = parcel.isExpired(currentDay + 1); // просроченный
        assertTrue(result, "Метод isExpired() выдал неверный ответ при истекшем сроке.");
    }

    @Test
    public void shouldReturnFalseIfPerishableParcelLastDayBeforeExpire() {
        boolean result = parcel.isExpired(currentDay); // 0 - последний день
        assertFalse(result, "Метод isExpired() выдал неверный ответ при последнем дне.");
    }

    @Test
    public void shouldReturnFalseIfPerishableParcelIsFresh() {
        boolean result = parcel.isExpired(currentDay - 1); // свежий товар
        assertFalse(result, "Метод isExpired() выдал неверный ответ для свежего срока.");
    }
}
