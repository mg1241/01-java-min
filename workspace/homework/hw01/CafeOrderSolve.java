package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int menu;
        int number;
        int price;
        int total = 0;
        int discount = 0;

        while (true) {
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");
            System.out.print("메뉴 번호 입력: ");
            menu = scanner.nextInt();

            // 메뉴에 따른 가격 설정
            if (menu == 0) {
                break;
            } else if (menu == 1) {
                price = 3000;
            } else if (menu == 2) {
                price = 3500;
            } else if (menu == 3) {
                price = 4000;
            } else {
                System.out.println("잘못된 메뉴 번호입니다.");
                continue;
            }

            // 수량 입력
            System.out.print("수량 입력: ");
            number = scanner.nextInt();

            // 수량 유효성 검사
            if (number < 1) {
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }

            // 주문 금액 누적
            total += price * number;
        }

        // 할인 금액 계산
        if (total >= 15000) {
            discount = total / 10;
        }

        // 최종 결과 출력
        System.out.println("총 주문 금액: " + total + "원");
        System.out.println("할인 금액: " + discount + "원");
        System.out.println("최종 결제 금액: " + (total - discount) + "원");

        scanner.close();
    }
}
