package ConcurrentSet;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class courseCode  { //create class name

    public static void main(String[]args) {

        //safe thread
        Set<String> code = ConcurrentHashMap.newKeySet();

        //add course into set
        code.add("STIWK3014");
        code.add("STIW2024");
        code.add("STIA1013");
        code.add("STQS1014");
        code.add("STID2024");

        //add to duplicate
        code.add("STIWK3014");
        code.add("STIW2024");

        //display all code
        System.out.println("Display all code " + code);

        //display how many codes stored
        System.out.println("Total codes are: " + code.size());

        // check code exist
        System.out.println("Is the code STIWK3014 " + code.contains("STIWK3014"));

        //remove then check
        code.remove("STQS1014");
        System.out.println("After remove STQS1014 : " + code);
        System.out.println("Total now : " + code.size());

    }


    }




