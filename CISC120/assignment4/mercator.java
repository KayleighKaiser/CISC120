public class mercator {
    public static void main(String[] args) {
        double latitude, longitude, cenOfMap;
        latitude = Math.toRadians(Double.parseDouble(args[0]));
        longitude = Double.parseDouble(args[1]);
        cenOfMap = Double.parseDouble(args[2]);

        double x = longitude - cenOfMap;
        double y = (0.5) * (Math.log((1 + (Math.sin(latitude)))/(1 - (Math.sin(latitude)))));

        System.out.println("x: " + x + "\n y: " + y);
    }
}
