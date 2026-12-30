import java.util.*;
public class Maping{
    public static void main(String[] args) {
        Map<Integer ,String> patient = new HashMap<>();
        patient.put(101,"ABC");
        patient.put(102,"DEF");
        patient.put(103,"GHI");
        for (Map.Entry<Integer, String> entry : patient.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
        System.out.println("Display all students records");
        System.out.println(patient.get(102));
        System.out.println(patient.containsKey(103));
        patient.put(103,"NAMI");
        System.out.println(patient.get(103));
    }
} 