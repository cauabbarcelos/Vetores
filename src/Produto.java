import entities.Objeto;

import java.util.Scanner;

public class Produto {
    public static void main (String args[]) {
        Scanner sc = new Scanner (System.in);
         int n =  sc.nextInt();
         Objeto[] vect = new Objeto[n];

         for (int i = 0; i < n; i++){
             sc.nextLine();
             String nome = sc.next();
             double valor = sc.nextDouble();
             vect[i] = new Objeto(nome , valor);

         }
         double sum = 0;
          for (int i = 0; i < n; i++){
              sum += vect[i].getValor();
          }
          double avg = sum/n ;
          sc.nextLine();
          System.out.println("O preço fica: " + avg);





         sc.close();
    }
}
