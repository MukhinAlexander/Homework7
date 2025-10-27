
public class Main {
    public static void main(String[] args) {

        //case №1

        int firstFriday = 3;
        for (int i = 1; i <= 31; i++) {
            if (i == firstFriday) {
                System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");
                firstFriday = firstFriday + 7;
            }
        }
        System.out.println();

        //case №2.1

        int currentDistance = 0;
        int fullDistance = 42195;
        do {
            System.out.println("Держитесь! Осталось " + (fullDistance - currentDistance) + " метров");
            currentDistance = currentDistance + 500;
        } while (currentDistance <= fullDistance);
        System.out.println();

        //case №2.1

        int fullDist = 42195;
        for (int currDist = 0; currDist <= fullDist; currDist = currDist + 500){
            System.out.println("Держитесь! Осталось " + (fullDist - currDist) + " метров");
        }
        System.out.println();

        //case №3.1

        int sum = 900;
        int days = 0;
        while(sum > 0){
            days += 1;
            if (days % 5 == 0){
                continue;
            }
            sum = sum - 100;
        }
        System.out.println("Внесённой суммы хватит на " + days + " дней парковки");
        System.out.println();

        //case №3.1

        int newDay = 0;
        int newSumm = 900;
        for(int i = 0; i <= newSumm; i++){
            newDay += 1;
            if (newDay % 5 == 0){
                continue;
            }
            newSumm = newSumm - 100;
        }
        System.out.println("Внесённой суммы хватит на " + newDay + " дней парковки");
        System.out.println();

        //case №4

        int month = 0;
        float total = 0;
        while (true){
            month += 1;
            total += 15_000;
            if (month % 6 == 0){
                total = total + total * 0.07f;
            }
            System.out.println("Месяц " + month + ". Сумма " + total);
            if (total >= 12_000_000){
                break;
            }
        }
        System.out.println();

        //case №5

        int overheats = 0;
        int minute = 0;
        int charge = 20;

        while (charge < 100 && overheats <= 3){
            minute += 1;
            charge += 2;
            //System.out.println("Заряд "+charge+" Время "+minute);
            if (minute % 10 == 0){
                overheats += 1;
                System.out.println("Устройство перегрелось");
                charge -= 2;
                minute += 2;
                continue;
            }
            if (overheats == 3){
                System.out.println("Из-за перегрева устройства зарядка прекращена");
                System.out.println("Время зарядки составило " + minute + " минут");
                break;
            }
        }
    }

}