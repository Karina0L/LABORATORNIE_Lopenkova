package lab6;

public class Main {
    public static void main(String[] args) {
        GeoCoord coord1 = new GeoCoord();
        GeoCoord coord2 = new GeoCoord(45, 60);
        GeoCoord coord3 = new GeoCoord(coord2);
        System.out.println("Координата 1 (по умолчанию): " + coord1);
        System.out.println("Координата 2 (с параметрами): " + coord2);
        System.out.println("Координата 3 (копия второй): " + coord3);
        System.out.println("\nПроверка методов для координаты 2:");
        System.out.println("Находится ли на экваторе? " + coord2.isEquator());
        System.out.println("Находится ли на нулевом меридиане? " + coord2.isPrimeMeridian());
        coord1 = new GeoCoord(0, 30);
        System.out.println("\nКоордината 1 после изменения: " + coord1);
        System.out.println("Находится ли на экваторе? " + coord1.isEquator());
        System.out.println("Находится ли на нулевом меридиане? " + coord1.isPrimeMeridian());
    }
}
class GeoCoord {
    private int lat;
    private int lon;
    public GeoCoord() {
        this.lat = 0;
        this.lon = 0;
    }
    public GeoCoord(int lat, int lon) {
        this.lat = lat;
        this.lon = lon;
    }
    public GeoCoord(GeoCoord other) {
        if (other != null) {
            this.lat = other.lat;
            this.lon = other.lon;
        }
    }
    public boolean isEquator() {
        return this.lat == 0;
    }
    public boolean isPrimeMeridian() {
        return this.lon == 0;
    }
    @Override
    public String toString() {
        return "GeoCoord{lat=" + lat + ", lon=" + lon + "}";
    }
    public int getLat() {
        return lat;
    }
    public int getLon() {
        return lon;
    }
}
