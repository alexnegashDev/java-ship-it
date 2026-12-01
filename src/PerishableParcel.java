public class PerishableParcel extends Parcel {
    // Замечание:
    // static final константы именуются в java в стиле UPPER_SNAKE_CASE
    // К тому же, это лишнее
    // Было:
    // static final double costPerItem = 3;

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

        // Замечание:
        // Реализацию метода можно свернуть в одну строку:
        // return (getSendDay() + getTimeToLive()) < currentDay;
        // Через this обращаться к значениям полей в данном случае нет смысла, мы и так запросим значение экземлпяра
        // Было:
        //    int daysUntilExpiration = this.getSendDay() + this.getTimeToLive();
        //    if (daysUntilExpiration - currentDay < 0) return true;
        //    return false;
        // Исправление:
        return getSendDay() + getTimeToLive() < currentDay;
    }

    // Замечание:
    // Тут тоже можно без this
    // Было:
    // public int getTimeToLive() { return this.timeToLive; }
    // Исправление:
    public int getTimeToLive() {
        return timeToLive;
    }
    
    @Override
    public String toString() {
        String str = super.toString();
        str += "    Срок годности \t\t\t" + timeToLive + "\n";
        return str;
    }
}
