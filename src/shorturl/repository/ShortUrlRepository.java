package shorturl.repository;

import java.util.HashMap;
import java.util.Map;

public class ShortUrlRepository {

    private final Map<String, String> storage = new HashMap<>();
    private int sequence = 1;

    public int nextId() {
        return sequence++;
    }

    public void save(String shortUrl, String originalUrl) {
        storage.put(shortUrl, originalUrl);
    }

    public String findByShortUrl(String shortUrl) {
        return storage.get(shortUrl);
    }
}