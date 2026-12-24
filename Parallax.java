import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public final class Parallax {
    private static final String[] TAPE = {
        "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"
    };

    public static void main(String[] args) throws GeneralSecurityException {
        if (args.length != 1) {
            System.out.println("III / IV / V / 1 ARG");
            return;
        }
        for (String track : TAPE) {
            byte[] raw = Base64.getDecoder().decode(track);
            PBEKeySpec spec = new PBEKeySpec(args[0].toCharArray(), Arrays.copyOf(raw, 16), 600000, 256);
            byte[] key = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(key, "AES"),
                        new GCMParameterSpec(128, raw, 16, 12));
            try {
                System.out.println(new String(cipher.doFinal(raw, 28, raw.length - 28), StandardCharsets.UTF_8));
                return;
            } catch (javax.crypto.AEADBadTagException ignored) {
                // Next track.
            }
        }
        System.out.println("NO SIGNAL");
    }
}
