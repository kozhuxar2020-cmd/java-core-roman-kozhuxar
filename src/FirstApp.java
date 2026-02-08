public class FirstApp {
    public static void main(String[] args) {
        int a = 17;
        int b = 2;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        int x = 7;
        int y = ++x;
        System.out.println(y);

        int c = 7;
        int d = 2;
        System.out.println(c > d);
        System.out.println(c == d);
        System.out.println(c != d);

        int age = 20;
        boolean hasTicket = false;
        if (age >= 18 && hasTicket) {
            System.out.println("Проход разрешён");
        } else {
        }
        System.out.println("Проход запрещён");
        int number = -10;
        if (number > 0) {
            System.out.println("Положительное");
        } else if (number < 0) {
            System.out.println("Отрицательное");
        } else {
            System.out.println("Ноль");
            int z = -5;
            int q = -10;
            int max = (z > q) ? z : q;
            System.out.println(max);
        }
        int month = 3;

        switch (month) {
            case 1:
                System.out.println("Январь");
                break;
            case 2:
                System.out.println("Февраль");
                break;
            case 3:
                System.out.println("Март");
                break;
            case 4:
                System.out.println("Апрель");
                break;
            case 5:
                System.out.println("Май");
                break;
            case 6:
                System.out.println("Июнь");
                break;
            case 7:
                System.out.println("Июль");
                break;
            case 8:
                System.out.println("Август");
                break;
            case 9:
                System.out.println("Сентябрь");
                break;
            case 10:
                System.out.println("Октябрь");
                break;
            case 11:
                System.out.println("Ноябрь");
                break;
            case 12:
                System.out.println("Декабрь");
                break;
            default:
                System.out.println("Некорректный день");
        }
    }
}

