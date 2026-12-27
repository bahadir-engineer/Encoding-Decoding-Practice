import java.nio.charset.StandardCharsets;

public class CodingStandards {
    public static void main(String[] args) {
        String germanWord = "Hallo, Auf wiedersehen!";

        //Here, I encode this string with UTF 8
        byte[] encodedFormat = germanWord.getBytes(StandardCharsets.UTF_8);
        System.out.println("Encoded format: " + encodedFormat);

        //Here, I decode this raw byte stream with UTF 8 to String
        String decodedFormat = new String(encodedFormat, StandardCharsets.UTF_8);
        System.out.println("Decoded Format: " + decodedFormat);
    }
}
