public class FragileParcel extends Parcel implements Trackable {

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay, ParcelType.FRAGILE);
    }

    @Override
    void packageItem() {
        /*
            packageItem — «упаковать».
            Для стандартных и скоропортящихся посылок этот метод должен просто выводить на экран текст Посылка <<XXX>> упакована,
            а для хрупких посылок — строку Посылка <<XXX>> обёрнута в защитную плёнку,
            а затем Посылка <<XXX>> упакована, где XXX — описание посылки.
        */
        System.out.println("Посылка <<" + this.getDescription() + ">> обёрнута в защитную плёнку.");
        System.out.println("Посылка <<" + this.getDescription() + ">> упакована.");
    }


    @Override
    public void reportStatus(String newLocation) {
        /*
            Для решения задачи трекинга мы создадим интерфейс Trackable с единственным методом reportStatus(String newLocation).
            Этот интерфейс будет реализовывать класс хрупкой посылки,
            для которого метод должен выводить на экран текст Хрупкая посылка <<XXX>> изменила местоположение на YYY,
            где XXX — описание посылки, а YYY — значение параметра newLocation.
        */
        System.out.println("Хрупкая посылка <<" + this.getDescription() + ">> изменила местоположение на <<" + newLocation + ">>.");
    }

    @Override
    public String toString() {        
        String str = super.toString();
        return str;
    }
}
