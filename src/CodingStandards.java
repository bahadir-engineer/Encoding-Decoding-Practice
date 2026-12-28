import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class CodingStandards {
    public static void main(String[] args) {
        String word = "Hallo, Ich Liebe Sich \uD83D\uDE0E";
        System.out.println("Normal Format: " + word);

        //Here, I encode this string with UTF 8
        byte[] encodedFormat = word.getBytes(StandardCharsets.UTF_8);
        System.out.println("Encoded Format: " + Arrays.toString(encodedFormat));

        //Here, I decode this raw byte stream with UTF 8 to String
        String decodedFormat = new String(encodedFormat, StandardCharsets.UTF_8);
        System.out.println("Decoded Format: " + decodedFormat);
    }
}
