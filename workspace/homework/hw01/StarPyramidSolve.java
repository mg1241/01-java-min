package hw01;

import java.util.Scanner;

// [문제 3] 피라미드 별 찍기
public class StarPyramidSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int height;

        // 1. 층수 입력 및 유효성 검사
        do {
            System.out.print("피라미드 층수 입력 (1~10): ");
            height = scanner.nextInt();

            if (height < 1 || height > 10) {
                System.out.println("1~10 사이의 숫자를 입력해 주세요.");
            }
        } while (height < 1 || height > 10);

        // 2. 피라미드 출력
        for (int i = 1; i <= height; i++) {

            // 공백 출력
            for (int j = 1; j <= height - i; j++) {
                System.out.print(" ");
            }

            // 별 출력
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }

            // 줄바꿈
            System.out.println();
        }

        scanner.close();
    }
}