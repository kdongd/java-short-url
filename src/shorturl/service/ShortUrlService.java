package shorturl.service;

import shorturl.repository.ShortUrlRepository;

public class ShortUrlService {

    private static final String BASE_URL = "https://short-url.com/";

    private final ShortUrlRepository repository;
    private final Base62Converter converter;

    public ShortUrlService(ShortUrlRepository repository,
                           Base62Converter converter) {
        this.repository = repository;
        this.converter = converter;
    }

    public String createShortUrl(String originalUrl) {
        int id = repository.nextId();
        String shortUrl = converter.encode(id);

        repository.save(shortUrl, originalUrl);

        return BASE_URL + shortUrl;
    }

    public String findOriginalUrl(String inputShortUrl) {
        String shortUrl = extractShortUrl(inputShortUrl);
        String originalUrl = repository.findByShortUrl(shortUrl);

        if (originalUrl == null) {
            throw new IllegalArgumentException("해당 URL이 없습니다.");
        }

        return originalUrl;
    }

    private String extractShortUrl(String inputShortUrl) {
        return inputShortUrl.replace(BASE_URL, "");
    }
}