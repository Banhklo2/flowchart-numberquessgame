package numberguessgame;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int answer = random.nextInt(100) + 1;
        int num;

        System.out.println("1~100 숫자를 맞춰보세요!");

        while (true) {
            System.out.println("입력: ");

            if(!sc.hasNextInt()) {
                System.out.println("정수를 입력하세요.");
                sc.next();
                continue;
            }

            num = sc.nextInt();

            if (num == answer) {
                System.out.println("정답입니다!");
                break;
            } else if (num < answer) {
                System.out.println("더 큰 수를 입력하세요.");
            } else {
                System.out.println("더 작은 수를 입력하세요.");
            }
        }

        sc.close();
    }
}
