import java.util.Scanner;

public class DeretFibonanci {
    
    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }
    
    public static int hitungJumlahFibonacci(int n) {
        if (n <= 0) {
            return 0;
        }
        
        int jumlah = 0;
        for (int i = 0; i < n; i++) {
            jumlah += fibonacci(i);
        }
        return jumlah;
    }
    
    public static void tampilkanDeretFibonacci(int n) {
        if (n <= 0) {
            System.out.println("Jumlah deret harus lebih dari 0");
            return;
        }
        
        System.out.print("Deret fibonacci: ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i));
            if (i < n - 1) {
                System.out.print(" + ");
            }
        }
        System.out.println(" = " + hitungJumlahFibonacci(n));
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Jumlah deret fibonacci: ");
        int jumlahDeret = scanner.nextInt();
        
        if (jumlahDeret <= 0) {
            System.out.println("Jumlah deret harus bilangan positif");
        } else {
            tampilkanDeretFibonacci(jumlahDeret);
        }
        
        scanner.close();
    }
}
