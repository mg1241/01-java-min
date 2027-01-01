package hw01;

import java.util.Scanner;

// [문제 2] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int answer = (int) (Math.random() * 50) + 1;
        int count = 0;
        int number;
        do{
            System.out.print("1~50 사이 숫자 입력: ");
            number = scanner.nextInt();
            System.out.println();
            if (number>=1 && number<=50 && number<answer){
                System.out.println("UP");
                count++;
            }else if(number>=1 && number<=50 && number>answer){
                System.out.println("DOWN");
                count++;
            }else if(number == answer){
                count++;
               System.out.printf("정답입니다! %d번 만에 맞혔습니다.", count);
               break;
            }else {
                System.out.println("1부터 50 사이의 숫자를 입력해 주세요.");
            }
        }while (number != answer);


        // 이곳에 코드를 작성하세요.

    }
}
