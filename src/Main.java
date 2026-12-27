public class Main {
    public static void main(String[] args) {

        IO.println("задача 1");

        short age = 16;
        if (age >= 18) {
            IO.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            IO.println(" Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }

        IO.println("Задача 2");

        short temperature = 4;
        if (temperature <= 5) {
            IO.println("На улице " + temperature + " градусов, нужно надеть шапку.");
        } else {
            IO.println("На улице " + temperature + " градусов, можно идти без шапки.");
        }

        IO.println("Задача 3");

        short speed = 55;
        if (speed >= 60) {
            IO.println("Если скорость " + speed + ", то придется заплатить штраф.");
        } else {
            IO.println("Если скорость " + speed + ", то можно ездить спокойно.");
        }

        IO.println("Задача 4");

        short year = 1;
        if (year >= 2 && year <= 6) {
            IO.println("Если возраст человека равен " + year + ", то ему нужно ходить в детский сад");
        } else if (year >= 7 && year <= 17) {
            IO.println("Если возраст человека равен " + year + ", то ему нужно ходить в школу");
        } else if (year >= 18 && year <= 24) {
            IO.println("Если возраст человека равен " + year + ", то его место в университете.");
        } else if(year >= 24) {
            IO.println("А если человеку больше " + year + ", то ему пора ходить на работу");
        } else {
            IO.println("Ещё рано для чего либо");
        }

        IO.println("Задача 5");

        short age2 = 15;
        if (age2 <= 5) {
            IO.println("Если возраст ребенка равен " + age2 + ", то он не может кататься на аттракционе");
        } else if (age2 >= 5 && age2 <= 14) {
            IO.println("Если возраст ребенка равен " + age2 + ", то он может кататься только в сопровождении взрослого. " +
                    "Если взрослого нет, то кататься нельзя.");
        } else  {
            IO.println(" Если ребенок старше " + age2 + " лет, то он может кататься без сопровождения взрослого.");
        }

        IO.println("Задача 6");

        short place = 60;
        if (place < 60) {
            IO.println("Есть сидячие места");
        } else if (place > 60 && place < 102) {
            IO.println("Нет сидячих, но есть стоячие места.");
        } else {
            IO.println("Вагон уже полностью забит");
        }



        IO.println("Задача 7");

        int one = 2;
        int two = 4;
        int three = 6;
        if (one > two && one > three) {
            IO.println(one +" больше чем "+two+ " и " +three);
        } else if (two >  one && two > three) {
            IO.println(two +" больше чем "+one+ " и " +three);
        }  else  {
            IO.println(three +" больше чем "+two+ " и " +one);
        }


    }
}
