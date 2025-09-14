//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача 1
        int age = 21;
        System.out.println("\nЗадача 1");
        if (age >= 18){
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        }
        else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }

        //Задача 2
        int degree = 10;
        System.out.println("\nЗадача 2");
        if (degree <= 5){
            System.out.println("На улице " + degree + " градусов, нужно надеть шапку");
        }
        else {
            System.out.println("На улице " + degree + " градусов, можно идти без шапки");
        }

        //Задача 3
        int speed = 90;
        System.out.println("\nЗадача 3");
        if (speed > 60){
            System.out.println("Если скорость " + speed +  " км/ч, то придется заплатить штраф");
        }
        else {
            System.out.println("Если скорость " + speed +  " км/ч, то можно ездить спокойно");
        }

        //Задача 4
        int agePeople = 27;
        System.out.println("\nЗадача 4");
        if ( agePeople >= 2 && agePeople <= 6){
            System.out.println("Если возраст человека равен " + agePeople + ", то ему нужно ходить в детский сад");
        }
        else if ( agePeople >= 7 && agePeople <= 17){
            System.out.println("Если возраст человека равен " + agePeople + ", то ему нужно ходить в школу");
        }
        else if ( agePeople >= 18 && agePeople <= 24){
            System.out.println("Если возраст человека равен " + agePeople + ", то ему нужно ходить в университет");
        }
        else {
            System.out.println("Если возраст человека равен " + agePeople + ", то ему пора ходить на работу");
        }

        //Задача 5
        int ageKid = 10;
        System.out.println("\nЗадача 5");
        if (ageKid < 5){
            System.out.println("Если возраст ребенка " + ageKid + ", то он не может кататься на аттракционе");
        }
        else if (ageKid >= 5 && ageKid < 14){
            System.out.println("Если возраст ребенка " + ageKid + ", то он может кататься на аттракционе только в сопровождении взрослого. Если взрослого нет, то кататься нельзя");
        }
        else {
            System.out.println("Если возраст ребенка " + ageKid + ", то он может кататься на аттракционе без сопровождения взрослого");
        }

        //Задача 6
        int people = 59;
        System.out.println("\nЗадача 6");
        if (people < 60){
            System.out.println("В вагоне есть сидячие места");
        }
        else if (people >= 60 && people < 102){
            System.out.println("В вагоне есть стоячие места");
        }
        else {
            System.out.println("Вагон уже полностью забит");
        }

        //Задача 7
        int one = 24;
        int two = 43;
        int three = 39;
        System.out.println("\nЗадача 7");
        if (one >= two && one >= three){
            System.out.println("Наибольшее число " + one);
        }
        else if (one <= two && two >= three){
            System.out.println("Наибольшее число " + two);
        }
        else {
            System.out.println("Наибольшее число " + three);
        }
    }
}