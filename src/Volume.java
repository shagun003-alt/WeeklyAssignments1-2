public class Volume {
    public static void main(String[] args) {


        double pi = Math.PI;
        double radiusKm = 5000;


        double radiusMiles = radiusKm * 0.5000;


        double volumeKm = (4.0 / 3.0) * pi * Math.pow(radiusKm, 3);
        double volumeMiles = (4.0 / 3.0) * pi * Math.pow(radiusMiles, 3);


        System.out.println(
                "The volume of earth in cubic kilometers is " + volumeKm +
                        " and cubic miles is " + volumeMiles
        );
    }
}
