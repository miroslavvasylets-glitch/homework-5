public class Main {

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
    }

    // ===================== Задание 1 =====================
    // Определение всех пятниц в месяце (31 день)
    public static void task1() {
        System.out.println("===== Задание 1: Пятницы месяца =====");

        int firstFriday = 3; // первая пятница месяца, значение от 1 до 7

        for (int date = 1; date <= 31; date++) {
            if (date >= firstFriday && (date - firstFriday) % 7 == 0) {
                System.out.println("Сегодня пятница, " + date + "-е число. Необходимо подготовить отчет");
            }
        }
        System.out.println();
    }

    // ===================== Задание 2 =====================
    // Дистанция марафона: версия do-while и версия for
    public static void task2() {
        System.out.println("===== Задание 2: Марафон (версия do-while) =====");

        int distanceDoWhile = 0;
        final int finish = 42195;
        final int step = 500;

        do {
            System.out.println("Держитесь! Осталось " + (finish - distanceDoWhile) + " метров");
            distanceDoWhile += step;
        } while (distanceDoWhile < finish);

        System.out.println();
        System.out.println("===== Задание 2: Марафон (версия for) =====");

        for (int distanceFor = 0; distanceFor < finish; distanceFor += step) {
            System.out.println("Держитесь! Осталось " + (finish - distanceFor) + " метров");
        }
        System.out.println();
    }

    // ===================== Задание 3 =====================
    // Расчет дней парковки: версия while и версия for
    public static void task3() {
        System.out.println("===== Задание 3: Парковка (версия while) =====");

        int day = 1;
        int budget = 1000; // произвольная сумма бюджета в рублях

        while (budget > 0) {
            if (day % 5 == 0) {
                day++;
                continue; // каждый пятый день парковка бесплатная
            }
            budget -= 100;
            day++;
        }
        System.out.println("Бюджета хватит на " + (day - 1) + " дней");

        System.out.println();
        System.out.println("===== Задание 3: Парковка (версия for) =====");

        int budgetFor = 1000;
        int dayFor = 1;

        for (; budgetFor > 0; dayFor++) {
            if (dayFor % 5 == 0) {
                continue; // каждый пятый день парковка бесплатная
            }
            budgetFor -= 100;
        }
        System.out.println("Бюджета хватит на " + (dayFor - 1) + " дней");
        System.out.println();
    }

    // ===================== Задание 4 =====================
    // Накопления с процентами, "вечный" цикл + break
    public static void task4() {
        System.out.println("===== Задание 4: Накопления =====");

        int month = 0;
        double total = 0;
        final double goal = 12_000_000;
        final int monthlyDeposit = 15_000;
        final double rate = 0.07;

        while (true) {
            month++;
            total += monthlyDeposit;

            if (month % 6 == 0) {
                total += total * rate;
            }

            System.out.printf("Месяц %d, сумма накоплений равна %.2f рублей%n", month, total);

            if (total >= goal) {
                break;
            }
        }
        System.out.println();
    }

    // ===================== Задание 5 =====================
    // Умная зарядка смартфона
    public static void task5() {
        System.out.println("===== Задание 5: Умная зарядка =====");

        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100) {
            minute++;

            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев! Зарядка приостановлена на 2 минуты");

                if (overheats > 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                    break;
                }
                minute += 2; // 2 минуты уходят на охлаждение без зарядки
                continue;
            }

            charge += 2;
        }

        System.out.println("Время зарядки составило " + minute + " минут");
    }
}