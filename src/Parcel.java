import java.util.Objects;

// Замечание:
// Не нужно забывать про модификатор public для классов, это делает их доступными откуда угодно,
// сейчас используется модификатор по умолчанию и класс не будет доступен из другого пакета.
// Было: abstract class Parcel {...
// Исправление:
public abstract class Parcel {

    /*
        Итак, основная сущность, с которой вы будете работать в этом ТЗ, — посылка (Parcel).
        У любой посылки есть описание (description), вес (weight), адрес назначения (deliveryAddress) и день отправки (sendDay).
    */

    /*
        Для хранения константных значений рекомендуется использовать статические поля класса.
        А для получения значения соответствующей константы из базового класса можно создать специальный метод,
        определённый по-разному в каждом из наследников.
    */

    private String description;
    private int weight;
    private String deliveryAddress;
    private int sendDay;

    // Замечание:
    // Почему бы тоже не сделать поле private?
    // Было:
    // ParcelType parcelType;
    // Исправление:
    private ParcelType parcelType; // Введена, чтоб не писать instanceof

    Parcel(String description, int weight, String deliveryAddress, int sendDay, ParcelType parcelType) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
        this.parcelType = parcelType;
    }


    void packageItem() {
        /*
            packageItem — «упаковать».
            Для стандартных и скоропортящихся посылок этот метод должен просто выводить на экран текст Посылка <<XXX>> упакована,
            а для хрупких посылок — строку Посылка <<XXX>> обёрнута в защитную плёнку,
            а затем Посылка <<XXX>> упакована, где XXX — описание посылки.
        */
        System.out.println("Посылка <<" + this.description + ">> упакована.");
    }

    void deliver() {
        /*
            deliver — «доставить». Этот метод будет осуществлять доставку посылки адресату.
            Он должен выводить на экран текст Посылка <<XXX>> доставлена по адресу YYY, где ХХХ — описание посылки,
            а YYY — адрес назначения.
        */

        System.out.println("Посылка <<" + this.description + ">> доставлена по адресу " + this.deliveryAddress + ".");
    }

    public int calculateDeliveryCost() {
        /*
            calculateDeliveryCost — «вычислить стоимость доставки».
            Стоимость доставки должна вычисляться следующим образом: вес посылки умножается на базовую стоимость одной единицы отправления.
            Базовая стоимость фиксирована для каждого типа посылок и
            равна 2 для стандартной посылки, 3 для скоропортящейся и 4 для хрупкой.
            Подумайте, как избежать дублирования кода при реализации этого метода для разных типов посылок.
        */

        int costPerUnit = switch(this.parcelType) {
            case STANDARD -> ShippingCostPerUnit.STANDARD;
            case PERISHABLE -> ShippingCostPerUnit.PERISHABLE;
            case FRAGILE -> ShippingCostPerUnit.FRAGILE;
        };

        return this.weight * costPerUnit;
    }

    // Геттеры
    public int getWeight() {
        return this.weight;
    }

    public int getSendDay() {
        return this.sendDay;
    }

    public ParcelType getParcelType() {
        return this.parcelType;
    }

    public String getDescription() {
        return description;
    }

    // Сеттер
    public void setWeight(int newWeight) { this.weight = newWeight; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Parcel parcel = (Parcel) o;

        // Замечание:
        // Поля типа String сравнивать через == некорректно, это ссылочный тип и их нужно сравнивать через equals()
        // Было:
        //    return description == parcel.description && weight == parcel.weight &&
        //            deliveryAddress == parcel.deliveryAddress &&
        //            sendDay == parcel.sendDay && parcelType == parcel.parcelType;
        // Исправление:
        return description.equals(parcel.description) && weight == parcel.weight &&
        deliveryAddress.equals(parcel.deliveryAddress) &&
        sendDay == parcel.sendDay && parcelType == parcel.parcelType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, weight, deliveryAddress, sendDay, parcelType);
    }

    @Override
    public String toString() {
        String str = "";
        str += "    Описание \t\t\t\t" + description + "\n";
        str += "    Вес \t\t\t\t\t" + weight + "\n";
        str += "    Адрес назначения \t\t" + deliveryAddress + "\n";
        str += "    Число месяца отправки \t" + sendDay + "\n";

        return str;
    }
}
