public class interest {
    public static void main(String[] args) {
        double p, r;
        p = Double.parseDouble(args[0]);
        r = Double.parseDouble(args[2]);
        int t = Integer.parseInt(args[1]);

        double interest = p * Math.exp(r * t);
        double total = p + interest;
        System.out.println(total);
    }
}
