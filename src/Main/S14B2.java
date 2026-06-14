/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class S14B2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        List<String> list = new ArrayList<>();
        while (true) {            
            System.out.println("Nhap tiep? (1/0)");
            int choice = Integer.parseInt(sc.nextLine());
            if(choice == 1){
                String q = sc.nextLine();
                list.add(q);
            }
            else{
                break;
            }
        }
        for (String q : list) {
            try {
                int m = Integer.parseInt(q);
                System.out.println(Integer.toString(list.indexOf(q)) + " Co the chuyen doi");
            } catch (Exception e) {
                System.out.println(Integer.toString(list.indexOf(q)) + " khong the chuyen doi!");
            }
            
            
                
        }
        
    }
    
}
