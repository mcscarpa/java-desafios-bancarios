package desafio1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        String codigo = scanner.next();

        if (codigo.equals("DEPOSITO") || codigo.equals("SAQUE") || codigo.equals("TRANSFERENCIA")){
            System.out.println("VALID");
        } else {
            System.out.println("INVALID");
        }
    }
}
