package org.example;

public class Main {
    public static void main(String[] args) {

        /* Arrays */

        /* Question:- 1 */
//        int[] arr = {10, 5, 20, 8, 25};
//
//        int max = arr[0];
//        int min = arr[0];
//
//        for (int num : arr) {
//            if (num > max) max = num;
//            if (num < min) min = num;
//        }
//
//        System.out.println("Max: " + max);
//        System.out.println("Min: " + min);

        /* Question:- 2 */
//        int[] arr = {1, 2, 3, 4, 5};
//
//        int start = 0, end = arr.length - 1;
//
//        while (start < end) {
//            int temp = arr[start];
//            arr[start] = arr[end];
//            arr[end] = temp;
//
//            start++;
//            end--;
//        }
//
//        for (int num : arr) {
//            System.out.print(num + " ");
//        }

        /* Question:- 3 */
//        int[] arr = {10, 20, 4, 45, 99};
//
//        int first = Integer.MIN_VALUE;
//        int second = Integer.MIN_VALUE;
//
//        for (int num : arr) {
//            if (num > first) {
//                second = first;
//                first = num;
//            } else if (num > second && num != first) {
//                second = num;
//            }
//        }
//
//        System.out.println("Second Largest: " + second);

        /* Question:- 4 */
//        int[] arr = {1,2,3,4,5,6};
//
//        int even = 0, odd = 0;
//
//        for (int num : arr) {
//            if (num % 2 == 0) even++;
//            else odd++;
//        }
//
//        System.out.println("Even: " + even);
//        System.out.println("Odd: " + odd);

        /* Question:- 5 */
//        int[] arr = {5, 2, 9, 1, 3};
//
//        for (int i = 0; i < arr.length-1; i++) {
//            for (int j = 0; j < arr.length-i-1; j++) {
//                if (arr[j] > arr[j+1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                }
//            }
//        }
//
//        for (int num : arr) {
//            System.out.print(num + " ");
//        }

        /* Question:- 6 */
//        int[] arr = {1,2,2,3,4,4,5};
//
//        for (int i = 0; i < arr.length; i++) {
//            boolean isDuplicate = false;
//
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[i] == arr[j]) {
//                    isDuplicate = true;
//                    break;
//                }
//            }
//
//            if (!isDuplicate) {
//                System.out.print(arr[i] + " ");
//            }
//        }

        /* Question:- 7 */
//        int[] arr = {10,20,30};
//
//        int sum = 0;
//
//        for (int num : arr) {
//            sum += num;
//        }
//
//        double avg = (double) sum / arr.length;
//
//        System.out.println("Sum: " + sum);
//        System.out.println("Average: " + avg);

        /* Question:- 8 */
//        int[] a = {1,2,3};
//        int[] b = {4,5,6};
//
//        int[] merged = new int[a.length + b.length];
//
//        for (int i = 0; i < a.length; i++)
//            merged[i] = a[i];
//
//        for (int i = 0; i < b.length; i++)
//            merged[a.length + i] = b[i];
//
//        for (int num : merged)
//            System.out.print(num + " ");

        /* Flow control */

        /* Question:- 1 */
        // FOR
//        for(int i=1;i<=100;i++) System.out.print(i+" ");
//
//        // WHILE
//        int i=1;
//        while(i<=100){
//            System.out.print(i+" ");
//            i++;
//        }
//
//        // DO-WHILE
//        i=1;
//        do{
//            System.out.print(i+" ");
//            i++;
//        }while(i<=100);

        /* Question:- 2 */
//        int n = 5;
//        for(int i=1;i<=10;i++){
//            System.out.println(n + " x " + i + " = " + (n*i));
//        }

        /* Question:- 3 */
//        int n = 7;
//        boolean isPrime = true;
//
//        for(int i=2;i<=n/2;i++){
//            if(n % i == 0){
//                isPrime = false;
//                break;
//            }
//        }
//
//        System.out.println(isPrime ? "Prime" : "Not Prime");

        /* Question:- 4 */
//        int n = 10, a = 0, b = 1;
//
//        for(int i=1;i<=n;i++){
//            System.out.print(a + " ");
//            int next = a + b;
//            a = b;
//            b = next;
//        }

        /* Question:- 5 */
//        int num = 1234, rev = 0;
//
//        while(num != 0){
//            int digit = num % 10;
//            rev = rev * 10 + digit;
//            num /= 10;
//        }
//
//        System.out.println("Reversed: " + rev);

        /* Question:- 6 */
//        int num = 121, original = num, rev = 0;
//
//        while(num != 0){
//            int digit = num % 10;
//            rev = rev * 10 + digit;
//            num /= 10;
//        }
//
//        System.out.println(original == rev ? "Palindrome" : "Not Palindrome");

        /* Question:- 7 */
//        for(int i=1;i<=5;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        /* Question:- 8 */
//        int a = 10, b = 5;
//        char op = '+';
//
//        switch(op){
//            case '+': System.out.println(a+b); break;
//            case '-': System.out.println(a-b); break;
//            case '*': System.out.println(a*b); break;
//            case '/': System.out.println(a/b); break;
//        }

        /* Question:- 9 */
//        int num = 12345, count = 0;
//
//        while(num != 0){
//            num /= 10;
//            count++;
//        }
//
//        System.out.println("Digits: " + count);

        /* Question:- 10 */
//        int n = 5;
//        int fact = 1;
//
//        for(int i=1;i<=n;i++){
//            fact *= i;
//        }
//
//        System.out.println("Factorial: " + fact);

        /* OOP */

        /* Question:- 10 */
        Vehicle v = new Car();
        v.start();
    }
}