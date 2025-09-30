package com.pluralsight;
import java.util.*;

public class FullNameApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter your name\nFirst name: ");
        String first = scanner.nextLine();
        first = first.trim();
        System.out.print("Middle name (if applicable, if not press enter to continue): ");
        String mid = scanner.nextLine();
        mid = mid.trim();
        System.out.print("Suffix (if applicable, if not press enter to continue): ");
        String suffix = scanner.nextLine();
        suffix = suffix.trim();
        System.out.print("Last name: ");
        String last = scanner.nextLine();
        last = last.trim();

        String fullName = first + " " + last;
        if (!(mid.isEmpty())){
            fullName = first + " " + mid + " " + last;
        }
        if (!(suffix.isEmpty())){
            fullName = fullName + ", " + suffix; }

        System.out.print(fullName);
    }
}
