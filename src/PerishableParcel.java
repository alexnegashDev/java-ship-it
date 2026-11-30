public class PerishableParcel extends Parcel {
    static final double costPerItem = 3;
    private int timeToLive; // Содержит целое число, — срок в днях, за который посылка не испортится.

    PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay, ParcelType.PERISHABLE);
        this.timeToLive = timeToLive;
    }

    boolean isExpired(int currentDay) {
        /*
            isExpired — метод должен присутствовать только у скоропортящихся посылок.
            На вход методу передаётся целое число currentDay — номер текущего дня месяца.
            Если сумма значения поля sendDay и timeToLive больше или равна currentDay, нужно вернуть false (посылка не испортилась),
            иначе — true (посылка испортилась). Возможный выход за пределы месяца можно игнорировать.
        */
        int daysUntilExpiration = this.getSendDay() + this.getTimeToLive();
        if (daysUntilExpiration - currentDay < 0) return true;
        // else
        return false;
    }

    public int getTimeToLive() {
        return this.timeToLive;
    }
    
    @Override
    public String toString() {
        String str = super.toString();
        str += "    timeToLive = " + timeToLive + "\n";
        return str;
    }
}
