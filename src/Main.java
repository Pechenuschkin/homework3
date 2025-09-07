//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println(" Задача № 1 ");

        byte a = 1;
        short b = 2;
        int c = 3;
        long d = 4L;
        float i = 5f;
        double f = 6;
        System.out.println(" значение переменной " + " a " + " с типом " + " byte " + " равно " + 1);
        System.out.println(" значение переменной " + " b " + " с типом " + " short " + " равно " + 2);
        System.out.println(" значение переменной " + " c " + " с типом " + " int " + " равно " + 3);
        System.out.println(" значение переменной " + " d " + " с типом " + " long " + " равно " + 4L);
        System.out.println(" значение переменной " + " i " + " с типом " + " float " + " равно " + 5f);
        System.out.println(" значение переменной " + " f " + " с типом " + " double " + " равно " + 6);
        System.out.println();


        System.out.println(" Задача № 2 ");
        float p = 27.12f;
        long l = 987678965549L;
        float m = 2.786f;
        short k = 569;
        short j = -159;
        short n = 27897;
        byte u = 67;
        System.out.println();


        System.out.println(" Задача № 3 ");
        byte lp = 23;
        byte as = 27;
        byte ea = 30;
        short totalSheets = 480;
        int oneStudent = totalSheets / (lp + as + ea);
        System.out.println(" на каждого ученика рассчитано " + oneStudent + " листов бумаги ");
        System.out.println();


        System.out.println(" Задача № 4 ");
        byte minuteBottle = 16 / 2;
        byte minute20 = 20;
        short minuteDay = 24 * 60;
        int minuteDay3 = minuteDay * 3;
        int minuteMonth = minuteDay * 30;
        int machineMin20 = minute20 * minuteBottle;
        int machineDay = minuteDay * minuteBottle;
        int machineDay3 = minuteDay3 * minuteBottle;
        int machineMonth = minuteMonth * minuteBottle;
        System.out.println(" За 20 минут машина произвела " + machineMin20 + " штук бутылок ");
        System.out.println(" За сутки машина произвела " + machineDay + " штук бутылок ");
        System.out.println(" За 3 дня машина произвела " + machineDay3 + " штук бутылок ");
        System.out.println(" за месяц машина произвела " + machineMonth + " штук бутылок ");
        System.out.println();


        System.out.println(" Задача № 5 ");
        byte totalCans = 120;
        byte whiteCan = 2;
        byte brownCan = 4;
        int whiteBrownCan = whiteCan + brownCan;
        int totalСlasses = totalCans / whiteBrownCan;
        int totalWhiteCans = totalСlasses * whiteCan;
        int totalBrownCans = totalСlasses * brownCan;
        System.out.println(" В школе, где " + totalСlasses + " классов, нужно " + totalWhiteCans + " банок белой краски и " + totalBrownCans + " банок коричневой краски ");
        System.out.println();


        System.out.println(" Задача № 6 ");
        short bananas5 = 5 * 80;
        short milk200 = 2 * 105;
        short iceCream2 = 2 * 100;
        short eggs4 = 4 * 70;
        int totalWeightgr = bananas5 + milk200 + iceCream2 + eggs4;
        float totalWeightkg = totalWeightgr / 1000f;
        System.out.println(" Общий вес завтрака " + totalWeightgr + " гр ");
        System.out.println(" Общий вес завтрака " + totalWeightkg + " кг ");
        System.out.println();


        System.out.println(" Задача № 7 ");
        short weightLoss1 = 250;
        short weightLoss2 = 500;
        short loseWeightgr = 7 * 1000;
        int numberDays1 = loseWeightgr / weightLoss1;
        int numberDays2 = loseWeightgr / weightLoss2;
        int averagenumberDays = (numberDays1 + numberDays2) / 2;
        System.out.println(" В первом случае на похудение уйдёт " + numberDays1 + " дней ");
        System.out.println(" Во втором случае на похудение уйдёт " + numberDays2 + " дней ");
        System.out.println(" В среднем на похудение уйдёт " + averagenumberDays + " дней ");
        System.out.println();


        System.out.println(" Задача № 8 ");
        int masha = 67760;
        int denis = 83690;
        int christina = 76230;
        int masha110 = (masha * 110) / 100;
        int denis110 = (denis * 110) / 100;
        int christina110 = (christina * 110) / 100;
        int differenceYearMasha = (masha110 * 12) - (masha * 12);
        int differenceYearDenis = (denis110 * 12) - (denis * 12);
        int differenceYearChristina = (christina110 * 12) - (christina * 12);
        System.out.println(" Маша теперь получает " + masha110 + " рублей. Годовой доход вырос на " + differenceYearMasha + " рублей ");
        System.out.println(" Денис теперь получает " + denis110 + " рублей. Годовой доход вырос на " + differenceYearDenis + " рублей ");
        System.out.println(" Кристина теперь получает " + christina110 + " рублей. Годовой доход вырос на " + differenceYearChristina + " рублей ");
    }
}