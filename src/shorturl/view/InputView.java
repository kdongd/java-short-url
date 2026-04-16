package shorturl.view;

import java.util.Scanner;

public class InputView {

    private final Scanner scanner = new Scanner(System.in);

    public String readOriginalUrl() {
        System.out.print("원본 URL 입력 (종료: exit): ");
        return scanner.nextLine();
    }

    public String readShortUrl() {
        System.out.print("단축 URL 입력: ");
        return scanner.nextLine();
    }
}
