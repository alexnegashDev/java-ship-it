import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    /*
        У упаковки посылок в коробки есть некоторые нюансы.
        Важно, чтобы в одной коробке всегда были посылки только одного типа — чтобы их можно было перевозить вместе.
        И при заполнении новой коробки мы должны чётко определиться, посылками какого типа мы эту коробку заполняем,
        чтобы далее корректно работать с этой коробкой и избежать ошибок, на которые жаловались сотрудники и клиенты.

        У каждой коробки есть максимальный вес посылок, которые можно в неё положить.
        Максимальный вес для коробки указывается при её создании.

        При добавлении посылки проверяйте, что не превышен максимальный вес: если вес превышен,
        должно выводиться предупреждающее сообщение, а посылка не должна добавляться в коробку.
    */

    List<T> parcelsInABox;
    int maxBoxWeight;

    public ParcelBox(int maxBoxWeight) {
      parcelsInABox = new ArrayList<>(); // Новая коробка
      this.maxBoxWeight = maxBoxWeight;
    }

    public boolean addParcel(T parcelToAdd) {
      if (!parcelsInABox.isEmpty()) {
        // Если коробка не пустая проверить на соответствие тип посылки
        T parcel = parcelsInABox.getFirst(); // Считаем что все элементы не null
        
        if (!parcel.getParcelType().equals(parcelToAdd.getParcelType())) {
          System.out.println("Ошибка. Такой тип посылки нельзя добавить в эту коробку.");
          return false;
        }
      }
      
      // Попытка добавления одной и той же посылки в коробку
      for (T parcel : parcelsInABox) {
        if (parcel.equals(parcelToAdd)) {
          System.out.println("Ошибка. В коробку уже добавлена эта посылка.");
          return false;
        }
      }

      // Проверка общего веса коробки
      if (this.maxBoxWeight < getCurrentBoxWeight() + parcelToAdd.getWeight()) {
          System.out.println("Ошибка. Посылка не помещается в коробку.");
          return false;
      }

      // Добавление
      parcelsInABox.add(parcelToAdd);
      return true;
    }

    private int getCurrentBoxWeight() {
      int boxWeight = 0;
      for(T parcel : parcelsInABox) {
        boxWeight += parcel.getWeight();
      }

      return boxWeight;
    }

    // -- Лучше переименовать в showBoxContent
    public List<T> getAllParcels() {
      return parcelsInABox;
    }

    
}
