package com.pluralsight;
import java.util.*;

public class FullNameApplication {
    public static void main(String[] args) {
        System.out.print("Please enter your name\nFirst name: ");
        String first = nameParts();
        System.out.print("Middle name (if applicable, if not press enter to continue): ");
        String mid = nameParts();
        System.out.print("Suffix (if applicable, if not press enter to continue): ");
        String suffix = nameParts();
        System.out.print("Last name: ");
        String last = nameParts();

        String fullName = first + " " + last;
        if (!(mid.isEmpty())){
            fullName = first + " " + mid + " " + last;
        }
        if (!(suffix.isEmpty())){
            fullName = fullName + ", " + suffix; }

        System.out.print(fullName);
    }
    public static String nameParts(){
        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine();
        str = str.trim();
        return str;
    }
}
