package pojo;
public class GeoLocation {

    private String lat;
    private String longValue; // 'long' is a Java keyword

    public GeoLocation() {
    }

    public GeoLocation(String lat, String longValue) {
        this.lat = lat;
        this.longValue = longValue;
    }

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String getLongValue() {
        return longValue;
    }

    public void setLongValue(String longValue) {
        this.longValue = longValue;
    }
}
