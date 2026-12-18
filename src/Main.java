void main() {
    System.out.println("=== Трекер учёбы ===");
    System.out.println("Введи данные — я всё посчитаю и подбодрю :)");
    System.out.println();

    Scanner scanner = new Scanner(System.in);
    int min = 0;
    int max = 0;
    int sum = 0;
    int bestDayIndex = 0;

    System.out.print("Введите количество дней: ");
    int count = scanner.nextInt();
    if (count <= 0) {
        System.out.println("Количество дней не может быть меньше или ровно 0, попробуйте еще раз!");
        return;
    }

    for (int i = 1; i <= count; i++) {

        System.out.print("Введите число для дня: " + i + " :");
        int num = scanner.nextInt();
        if (i == 1) {
            min = num;
            max = num;
            bestDayIndex = i;
        } else {
            if (min > num) {
                min = num;
            }
            if (max < num) {
                max = num;
                bestDayIndex = i;
            }
        }
        sum += num;
    }

    double average = (double) sum / count;

    if (average >= 2.0) {
        System.out.println("Отлично позанимались сегодня!!!");
    } else if (average >= 1.0) {
        System.out.println("Хорошо позаниамались, давай дальше держдать!!");
    } else {
        System.out.println("Лучше сделать хоть что-то чем ничего");
    }

    System.out.println("Сумма всех часов в день: " + sum);
    System.out.printf("Средний показатель: %.2f%n", average);
    System.out.println("Нижний показатель часов в день: " + min);
    System.out.println("Верхний показатель часов в день: " + max);
    System.out.println("Больше всего ты занимался в " + bestDayIndex + " день!");
    scanner.close();
}
