package concurrentMap;

import java.util.concurrent.ConcurrentHashMap;

public class studentId {  //create class name

    public static void main (String [] args){  //create main method

        // create a safe thread
    ConcurrentHashMap<String,String> registrations = new  ConcurrentHashMap<>();

    String[] courses = {"STIWK3014", "STIW2024",  "STIA1013", "STQS1014", "STID2024"};

    // ADD at least 50 student-course records

        for (int i = 1; i <= 50; i++) // for loop
        {
        String studentId = "S" + (1000 + i);            // build an ID
        String course = courses[i % courses.length];   // choose a course
        registrations.put(studentId, course);          // put() : key, value
    }

    // Retrive  course registered by a  student
        System.out.println("Course of S1010: " + registrations.get("S1010"));  // get()

    // Update the course of a student - works only if the key exists
        registrations.replace("S1010", "STID2024");        // replace()
        System.out.println("After update, S1010: " + registrations.get("S1010"));

    // Check student ID exists
        System.out.println("Is there S1005? " + registrations.containsKey("S1005")); // containsKey()

    // Remove  student registration by key
        registrations.remove("S1003");
        System.out.println("Removed S1003. Exists now? " + registrations.containsKey("S1003"));

    // Display all registrations
        System.out.println("Total registrations: " + registrations.size());
        System.out.println("All registrations: "  + registrations);

}

}
