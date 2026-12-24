import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public final class Echo {
    private static final String[] TAPE = {
        "S4snC1S/jsi7shUhqqR+JZhv5aTX3gwSrpiFNNNSXu52T+8Kvj/vh143miYgh0yqrmCrUbgTur5hDINvmP426JTOg5Iyl5ZqHCiQFQW0AR3mONYHa1o7jBUkv50VMK+wSlw35SZNIaMQ3yfyK4Noy7jv5uqDzB8wGubd5hdCpWtqwACH6ifffUr2OyNBnfXunA+Y+FOUZp9cUId68iPzAcBHZI0MpS6foLcfdMATnFNX3lAJoSvE/nm0FeXilQJRXnulzEbX8IrvNtQbqn3I38u3YKrO3QPLRQZh7juawnJnKky7Xkk0dIQXFlKZ/D1Ltpb/71rQdPYjbbIAZEMLDQaq7oqOCFIAOk6wgSKHoeQEVxDro9aS95WaS0GcwGkjTAQOkQi+sB2mMglaD4CV76Nd8cPoUNF9RcoxSGZ1YJ0CDXv2BTnnoHwtZ4gXO/JkDKuWR7uf7ICCiriBPFVen4tUxGIFfJJzRySTgztX8wd46otvsr+Pt1ys91eyzQK1ZmNiCFPenMDa4CaZ3Qaa4FPgxQWPycN3Sj4ve8+hvyWHdHsKUjr+qEqF"
    };

    public static void main(String[] args) throws GeneralSecurityException {
        if (args.length != 1) {
            System.out.println("II / 1 ARG");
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
