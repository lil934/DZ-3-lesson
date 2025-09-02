
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      //  Сумма от 1 до N Ввод: одно целое N (N ≥ 1). Вывести: сумму 1 + 2 + … + N.
      Scanner sc = new Scanner(System.in);

   /*       int N = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= N; i++) {
            sum += i;
        }
        System.out.println("сумма равна " + sum);
*/

  //      Сумма квадратов нечётных ≤ N Ввод: N. Вывести: 1² + 3² + 5² + ... ≤ N. Подсказка: шаг цикла i += 2.
/*
        int N = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= N; i += 2) {
            sum += Math.pow(i, 2);

        }System.out.println(sum);
*/

// Факториал N (0 ≤ N ≤ 20) Ввод: N. Вывести: N!. Подсказка: используйте long
 /*       int N = sc.nextInt();
        long factorial=1;
        if ( N>=0 && N<= 20 ) {
            for (int i =1; i<=N; i++) {
                factorial=factorial*i;
            }
            System.out.println(factorial);
        }
  */

        //Среднее арифметическое N чисел Ввод: N, затем N целых. Вывести: среднее с точностью, например, до 3 знаков.



        // ввод N целых с клавиатуры

 /*     double result = 0;
        int i;
        System.out.println(" Введите целое число N: ");
        int N = sc.nextInt();
        System.out.println("Введите столько чисел, чему равняется N : ");
        for (i = 1; i <= N; i++) {
            int number = sc.nextInt();
            result += number;
        }
        System.out.println("Среднее арифметическое = " + String.format("%.3f", result / N));
        */
 /*

 // Среднее арифметическое чисел от 1 до N по порядку
    int N = sc.nextInt();
        double result =0;
        int i ;
        for (i =1; i<=N; i++) {
            result= (result+i);
        }
        System.out.println(String.format("%.3f",result/N));

*/ // Среднее арифметическое Рандомных чисел от 1 до N
 /*       Random rand = new Random();
        int N = sc.nextInt();
        int random;
        double result = 0;
        for (int i = 1; i <= N; i++) {
            random = rand.nextInt(N - 1 + 1) + 1;
            result += random;

            System.out.print(random + " ");
        }
        System.out.println("Среднее арифметическое = " + String.format("%.3f", result / N));

*/

       // Подсчёт положительных из N вводимых Ввод: N, затем N целых. Вывести: сколько из них > 0.

 /*       int number;
        int i = 0;
        int j = 0;
        System.out.println(" Введите целое число N: ");
        int N = sc.nextInt();
        System.out.println("Введите столько чисел, чему равняется N : ");
        for (i = 0; i < N; i++) {
            number = sc.nextInt();
            if (number > 0) {
                j++;
            }
        }
        System.out.println("положительных чисел = " + j);

*/





    }
}