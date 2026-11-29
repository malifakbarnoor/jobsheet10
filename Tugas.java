import java.util.Scanner;
public class Tugas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int [][] survey = new int[10][6];

        for (int i = 0; i < survey.length; i++) {
            System.out.println("Responden ke-" + (i + 1) + ": ");
            int total = 0;

            for (int j = 0; j < survey[i].length; j++) {
                System.out.print("Pertanyaan ke-" + (j + 1) + ": ");
                survey[i][j] = sc.nextInt();
                total += survey[i][j];
            }
            System.out.println("Rata-rata Responden ke-" + (i + 1) + ": " + total/6);
            
        }
        System.out.println("\n======================================");
        
        for (int j = 0; j < 6; j++) {
            int total = 0;

            for (int i = 0; i < 10; i++) {
                total += survey[i][j];
            }
            System.out.println("Rata-rata pertanyaan ke-" + (j + 1) + ": " + total/10);
        }
    }
}