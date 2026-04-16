package shorturl.service;

public class Base62Converter {

    private static final String BASE62 =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public String encode(int id) {
        StringBuilder shortUrl = new StringBuilder();

        while (id > 0) {
            int index = id % 62;
            shortUrl.append(BASE62.charAt(index));
            id /= 62;
        }

        return shortUrl.reverse().toString();
    }
}
