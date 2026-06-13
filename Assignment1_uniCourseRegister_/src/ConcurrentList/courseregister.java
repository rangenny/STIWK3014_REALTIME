package ConcurrentList;
import java.util.concurrent.CopyOnWriteArrayList;          // thread-safe List

public class courseregister {                        // create class name
    public static void main(String[] args) {               // main method

        // create a thread-safe list to hold course registration records
        CopyOnWriteArrayList<String> registrations = new CopyOnWriteArrayList<>();

        //  course codes that students can register
        String[] courses = {"STIWK3014", "STIW2024", "STIA1013", "STQS1014", "STID2024"};

        // ADD 50 registration records (each entry = one student's course)

        for (int i = 1; i <= 50; i++) {                    // repeat 50 times
            String course = courses[i % courses.length];   // pick a course (cycles & duplicates)
            registrations.add(course);                     // add()
        }


        System.out.println("All registration records:");    // display all registration records
        System.out.println(registrations);                 // print the whole list

        // display the total number of registration requests and size()
        System.out.println("Total registrations: " + registrations.size());

        // Check specific course exists in the list
        System.out.println("Is there STIWK3014? " + registrations.contains("STIWK3014")); // contains()


        // retrive and display the registration record at index position 10 &using get()
        System.out.println("Record at index 10: " + registrations.get(10));
    }
}

