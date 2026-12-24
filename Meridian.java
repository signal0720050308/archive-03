import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public final class Meridian {
    private static final String[] TAPE = {
        "iNH7B7WpO+/W9BGb0x837s8NTvvtmEnSDg3b52x6+6YyY1o8oBjnGlh1BY1Tc0STrefyQUJta4h8btFTE3g6f1pg9/vSvzRV0N1i5bQs+Y3XiGJPxUfusoMZsaLb7F0DEQ/MQw6SEYBLSeSrKBv7AAMcaljB0OzXZJLB/pyV7JAW6aLRXjxjlZJV2bhdd+xuVcs40cNk8Aqb4TkCrHULHY8OPxb8JA0i0axWUSuL1N4LgAcle2ibpjgPXccEYtgILReb2rHkgVSKeNIxFYbvBrHmfkmeohgfwC9daaXoQggmg9dMt4eJgh+ovaDneKUSCtUxGJZ8tz9B8baY/wXIjmxsbwT8jCXgJKNZUQXmsGQpLPSJN2aqBzTIQFBw4Wk0ZYfVtFv4mvMotXEIj4aW0M1F1JGDuBLRQCuwsL2vMJX6+LYBXOQzYvWrk3aKky4hPSJvz0Ccx+NgOZ2T7O/Utw=="
    };

    public static void main(String[] args) throws GeneralSecurityException {
        if (args.length != 1) {
            System.out.println("I / 1 ARG");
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
