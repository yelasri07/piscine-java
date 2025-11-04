// package DoOp;

public class DoOp {
    public static String operate(String[] args) {
        for (String a:args) {
            System.out.println("=>>>>>>>>>>>>");
            System.out.println(a);
        }

        if (args.length < 3)
            return "Error";

        int nb1 = Integer.parseInt(args[0]);
        int nb2 = Integer.parseInt(args[2]);
        switch (args[1]) {
            case "+":
                return Integer.toString((nb1 + nb2));
            case "-":
                return Integer.toString((nb1 - nb2));
            case "*":
                return Integer.toString((nb1 * nb2));
            case "/":
                return nb2 != 0 ? Integer.toString((nb1 / nb2)) : "Error";
            case "%":
                return nb2 != 0 ? Integer.toString((nb1 % nb2)) : "Error";
            default:
                return "Error";
        }

    }
}