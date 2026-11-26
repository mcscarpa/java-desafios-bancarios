package desafio2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        String codigoEsperado = scanner.next();
        String codigoInformado = scanner.next();

        if (codigoInformado.equals(codigoEsperado)){
            System.out.println("ACESSO LIBERADO");
        } else {
            System.out.println("ACESSO NEGADO");
        }
        scanner.close();
    }
}
