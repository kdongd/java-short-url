package shorturl.controller;

import shorturl.service.ShortUrlService;
import shorturl.view.InputView;
import shorturl.view.OutputView;

public class ShortUrlController {

    private final InputView inputView;
    private final OutputView outputView;
    private final ShortUrlService shortUrlService;

    public ShortUrlController(InputView inputView,
                              OutputView outputView,
                              ShortUrlService shortUrlService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.shortUrlService = shortUrlService;
    }

    public void run() {
        while (true) {
            String originalUrl = inputView.readOriginalUrl();

            if (originalUrl.equals("exit")) {
                break;
            }

            String shortUrl = shortUrlService.createShortUrl(originalUrl);
            outputView.printShortUrl(shortUrl);

            String inputShortUrl = inputView.readShortUrl();
            String redirectUrl = shortUrlService.findOriginalUrl(inputShortUrl);
            outputView.redirectToOriginalUrl(redirectUrl);
        }
    }
}
