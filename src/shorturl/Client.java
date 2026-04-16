package shorturl;

import shorturl.controller.ShortUrlController;
import shorturl.repository.ShortUrlRepository;
import shorturl.service.Base62Converter;
import shorturl.service.ShortUrlService;
import shorturl.view.InputView;
import shorturl.view.OutputView;

public class Client {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        ShortUrlRepository repository = new ShortUrlRepository();
        Base62Converter converter = new Base62Converter();
        ShortUrlService shortUrlService =
                new ShortUrlService(repository, converter);

        ShortUrlController shortUrlController =
                new ShortUrlController(inputView, outputView, shortUrlService);

        shortUrlController.run();
    }
}
