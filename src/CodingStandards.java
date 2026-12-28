import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class CodingStandards {
    //Here, I encode this string with UTF 8
    public static void encode(String word) {
        byte[] encodedFormat = word.getBytes(StandardCharsets.UTF_8);
        System.out.println("Encoded Format: " + Arrays.toString(encodedFormat));
    }

    //Here, I decode this raw byte stream with UTF 8 to String
    public static void decode(byte[] encodedFormat) {
        String decodedFormat = new String(encodedFormat, StandardCharsets.UTF_8);
        System.out.println("Decoded Format: " + decodedFormat);
    }
}
