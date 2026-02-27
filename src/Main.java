//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
   // System.out.println("Задача1");
    int clientOS = 0;
    if (clientOS == 0) {
        System.out.println("Установите версию приложения для iOS по ссылке");
    } else if (clientOS == 1) {
        System.out.println("Установите версию приложения для Android по ссылке");
    } else {System.out.println("Неверное выражение");
    }
    //System.out.println("Задача2");
    int clientDeviceYear = 2020;
    if (clientOS == 0 && clientDeviceYear < 2015) {
        System.out.println("Установите облегченную версию приложения для iOS по ссылке");
    } else if (clientOS == 1) {
        System.out.println("Установите облегченную версию приложения для Android по ссылке");
    }
        if (clientOS == 0 && clientDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");

        }
        //System.out.println("Задача3");
        int year = 2021;
        if (year <= 1584) {
            System.out.println(" Год должен быть больше 1584");
        } else if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }
        //System.out.println("Задача4");
        int deliveryDistance = 95;
        int deliveryDays;
        if (deliveryDistance <= 20) {
            deliveryDays = 1;
        } else if (deliveryDistance > 20 && deliveryDistance < 60) {
            deliveryDays = 2;
        } else if (deliveryDistance < 100) {
            deliveryDays = 3;
            System.out.println(" Доставка невозможна");
        } else {
            deliveryDays = -1;
        }
        if (deliveryDays != -1) {
            System.out.println(" Потребуется дней:" + deliveryDays);
        } else {
            System.out.println(" Доставка невозможна");
        }
        //System.out.println("Задача5");
        int monthNumber = 12;
        switch (monthNumber) {
            case 12:
            case 1:
            case 2:
                System.out.println(" Зима");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println(" Весна");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println(" Лето");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println(" Осень");
                break;
            default:
                System.out.println(" Программа не работает");
        }
    }




















