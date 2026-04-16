package shorturl.view;

public class OutputView {

    public void printShortUrl(String shortUrl) {
        System.out.println("생성된 단축 URL: " + shortUrl);
    }

    public void redirectToOriginalUrl(String originalUrl) {
        System.out.println("원본 URL로 리다이렉트: " + originalUrl);
    }
}
