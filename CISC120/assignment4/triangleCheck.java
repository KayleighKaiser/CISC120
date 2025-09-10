public class triangleCheck {
    public static void main(String[] args) {
        int a, b, c;
        a = Integer.parseInt(args[0]);
        b = Integer.parseInt(args[1]);
        c = Integer.parseInt(args[2]);

        boolean isLessThan = ((a >= (b+c)) || (b >= (c+a)) || (c >= (a+b)));
        boolean isTriangle = !isLessThan;
        System.out.println(isTriangle);
    }
}
