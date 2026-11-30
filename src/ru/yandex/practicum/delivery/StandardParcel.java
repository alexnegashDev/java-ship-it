public class StandardParcel extends Parcel {

    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay, ParcelType.STANDARD);
    }

    @Override
    public String toString() {
        String str = super.toString();
        return str;
    }
}
