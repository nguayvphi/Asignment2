/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package asignment2;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Asignment2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap ho ten: ");
        String fullname = scanner.nextLine();

        System.out.print("Nhap massv: ");
        int studentId = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhap que quan: ");
        String hometown = scanner.nextLine();

        System.out.print("Nhap chuyen nganh: ");
        String major = scanner.nextLine();

        System.out.print("Nhap gpa: ");
        float gpa = Float.parseFloat(scanner.nextLine()); 

        System.out.print("Sinh vien co hoc bong khong (true/false): ");
        boolean scholarship = Boolean.parseBoolean(scanner.nextLine());

        System.out.print("Nhap nhay thang nam sinh (dd/MM/yyyy): ");
        String dateOfBirthString = scanner.nextLine();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date dateOfBirth;

        try {
            dateOfBirth = sdf.parse(dateOfBirthString);

            System.out.println(
                    "Fullname: " + fullname
                    + "\nStudent ID: " + studentId
                    + "\nHometown: " + hometown
                    + "\nMajor: " + major
                    + "\nGPA: " + gpa
                    + "\nScholarship: " + scholarship
                    + "\nDate of birth: " + sdf.format(dateOfBirth)
            );

        } catch (ParseException ex) {
            System.out.println("Exception: " + ex.getMessage());
        }

        scanner.close();
    }
}
