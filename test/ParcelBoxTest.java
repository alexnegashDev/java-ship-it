import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParcelBoxTest {
    // 3.  Проверка добавления новой посылки в коробку.
    //     Если максимальный вес не превышен, посылка должна добавляться, а если превышен — нет.


    // Замечание:
    // Сам тест checkIfPerishableParcelIsExpired() нужно разделить на 3,
    // так как это разные тестовые сценарии и сами тесты стоит реализовывать по сценарию 1 тест - 1 проверка
    // Аналогично для теста checkIfParselIsAddedToTheBox(),
    // плюс, рекомендую применить граничные значения к этому тесту, как это сделано в checkIfPerishableParcelIsExpired()
    // Исправление:

    private ParcelBox<Parcel> box;
    private StandardParcel parcel;

    private static final int BOX_MAX_WEIGHT = 10;
    private static final int LIGHT_WEIGHT = BOX_MAX_WEIGHT / 3; // BOX_MAX_WEIGHT > 2 * LIGHT_WEIGHT

    @BeforeEach
    public void beforeEach() {
        // Новая коробка
        box = new ParcelBox<>(BOX_MAX_WEIGHT);
        parcel = (StandardParcel) TestDataGenerator.generateParcel(ParcelType.STANDARD);
        parcel.setWeight(LIGHT_WEIGHT); // Делаем посылку легкой
    }

    @Test
    public void shouldReturnTrueIfParcelIsAddedToTheBox() {
        // Добавление одной легкой посылки
        boolean result = box.addParcel(parcel);

        assertTrue(result, "Посылка не добавляется в коробку.");
    }

    @Test
    public void shouldReturnFalseIfAddDuplicateParcelToTheBox() {
        // Добавление посылки
        box.addParcel(parcel);
        // Повторное добавление той же посылки
        boolean result = box.addParcel(parcel);

        assertFalse(result, "В коробку повторно добавилась одна и та же посылка.");
    }

    @Test
    public void shouldReturnTrueIfBoxMaxWeightIsNotReached() {
        // Добавление первой легкой посылки
        box.addParcel(parcel);

        // Добавление второй легкой посылки
        StandardParcel lightParcel = (StandardParcel) TestDataGenerator.generateParcel(ParcelType.STANDARD);
        lightParcel.setWeight(LIGHT_WEIGHT);
        boolean result = box.addParcel(lightParcel);

        assertTrue(result, "Вторая посылка не добавляется в коробку.");
    }

    @Test
    public void shouldReturnTrueIfBoxMaxWeightIsReached() {
        // Добавление большой посылки в коробку
        parcel.setWeight(BOX_MAX_WEIGHT); // Предельный вес посылки, которая должна поместиться в коробку
        boolean result = box.addParcel(parcel);

        assertTrue(result, "Посылка с максимально допустимым весом не добавляется в коробку.");
    }

    @Test
    public void shouldReturnFalseIfParcelIsToHeavyForTheBox() {
        // Добавление тяжелой посылки
        parcel.setWeight(BOX_MAX_WEIGHT + 1); // Делаем посылку тяжелее макс. веса коробки
        boolean result = box.addParcel(parcel);

        assertFalse(result, "Коробка перегружена.");
    }

    @Test
    public void shouldReturnFalseIfDifferentParcelIsAddedToTheBox() {
        // Добавление стандартной посылки
        box.addParcel(parcel);

        // Добавление посылки другого типа
        FragileParcel fragileParcel = (FragileParcel) TestDataGenerator.generateParcel(ParcelType.FRAGILE);
        boolean result = box.addParcel(fragileParcel);
        assertFalse(result, "В коробку добавлена посылка другого типа.");
    }
}
