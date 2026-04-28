import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Массив
        // index начинается с нуля
        int[] ages = {12,432,4534,54};

        System.out.println(ages[2]);

        ages[2] = 43;
        System.out.println(Arrays.toString(ages));

        System.out.println(ages.length);


        String[] names = new String[5];

        System.out.println(Arrays.toString(names));

        names[0]= "Temirlan";
        names[1]= "Samir";
        names[2]= "Bektemir";
        names[3]= "Eren yager";
        names[4]= "Light yagami" ;

        System.out.println(Arrays.toString(names));

        int[] numbers = {10, 20, 30, 40};

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        System.out.println("--------------------------------------");

       int i = 10;

       do{
           System.out.println(i);
           i++;
       }while (i<5);

       while (i<5){
           System.out.println("FJDSKLJFKLSJF");
       }


       String[] names1 = {"Temirlan", "Daniel", "Ali", "Samir","flsjkfj"};

       for (String name: names1){
           System.out.println(name);
       }

        System.out.println("--------------------------");

        for (int j = 0; j < names1.length; j++) {

            if (names1[j].equals("Daniel")){
                continue;
            }
            System.out.println(j + ": " + names1[j]);

        }


//        for (int j = 0; j < 5; j++) {
//
//            if (j == 2){
//                continue;
//            }
//            System.out.println(j);
//        }




        // TEMIRLAN
        // TEMIRLAN
        // TEMIRLAN
        // TEMIRLAN
        // TEMIRLAN
        // TEMIRLAN
        // TEMIRLAN
    }





}