import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ParcelCostTest {
    // 1.  Вычисление стоимости посылки для каждого типа посылок.

    private static final int WEIGHT = 31;

    @Test
    public void calculateDeliveryCostForStandardParcel() {
        StandardParcel parcel = (StandardParcel) TestDataGenerator.generateParcel(ParcelType.STANDARD);
        parcel.setWeight(WEIGHT);

        int cost = parcel.calculateDeliveryCost(); // * 2
        assertEquals((WEIGHT * ShippingCostPerUnit.STANDARD), cost, "Неверный расчет цены стандартной посылки.");
    }

    @Test
    public void calculateDeliveryCostForPerishableParcel() {
        PerishableParcel parcel = (PerishableParcel) TestDataGenerator.generateParcel(ParcelType.PERISHABLE);
        parcel.setWeight(WEIGHT);

        int cost = parcel.calculateDeliveryCost(); // * 3
        assertEquals((WEIGHT * ShippingCostPerUnit.PERISHABLE), cost, "Неверный расчет цены скоропортящейся посылки.");
    }

    @Test
    public void calculateDeliveryCostForFragileParcel() {
        FragileParcel parcel = (FragileParcel) TestDataGenerator.generateParcel(ParcelType.FRAGILE);
        parcel.setWeight(WEIGHT);

        int cost = parcel.calculateDeliveryCost(); // * 4
        assertEquals((WEIGHT * ShippingCostPerUnit.FRAGILE), cost, "Неверный расчет цены хрупкой посылки.");
    }
}