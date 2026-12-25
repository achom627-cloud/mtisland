package defpackage;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc2 {
    public static final f24 a = y6a.c(new ta1(28));
    public static final byte[] b = {111, -124, -47, -114, 76, -78, 83, -104, 14, 90, -17, 111, 57, -71, -39, 79, 125, 1, -20, -119, 90, -78, 69, -4, -44, -119, 18, 67, -79, 124, -57, 26};

    public static byte[] a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr.length < 29) {
            ev2.o("Invalid data");
            return null;
        }
        int i = bArr[0] & 255;
        if (i != 1) {
            ev2.g(kq5.n("Unsupported version: ", i));
            return null;
        }
        byte[] bArrQ = bt.q(bArr, 1, 13);
        byte[] bArrQ2 = bt.q(bArr, 13, bArr.length);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(b, "AES"), new GCMParameterSpec(128, bArrQ));
        cipher.updateAAD(new byte[]{1});
        byte[] bArrDoFinal = cipher.doFinal(bArrQ2);
        bArrDoFinal.getClass();
        return bArrDoFinal;
    }
}
