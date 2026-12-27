import java.nio.charset.StandardCharsets;

public class UTF8Encoding {
    public static void main(String[] args) {
        String germanWord = "Hallo, Auf wiedersehen!";

        byte[] encodedFormat = germanWord.getBytes(StandardCharsets.UTF_8);
        System.out.println("Encoded format: " + encodedFormat);

        String decodedFormat = new String(encodedFormat, StandardCharsets.UTF_8);
        System.out.println("Decoded Format: " + decodedFormat);
    }
}
