public class StandardParcel extends Parcel {

    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay, ParcelType.STANDARD);
    }

    // Замечание: Реализация toString() такая же, метод переопределять не нужно, класс наследует реализацию от Parcel
    // Было:
    //    @Override
    //    public String toString() {
    //        String str = super.toString();
    //        return str;
    //    }
}
