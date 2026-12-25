package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bz {
    public static final byte[] a = {77, 67, 66, 1};
    public static final g77 b = new g77(new e4(17));

    public static byte[] a(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            byte[] bytes = str.getBytes(fa1.a);
            bytes.getClass();
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byte[] bArr = new byte[12];
            new SecureRandom().nextBytes(bArr);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, (SecretKeySpec) b.getValue(), new GCMParameterSpec(128, bArr));
            byte[] bArr2 = a;
            cipher.updateAAD(bArr2);
            byte[] bArrG = bt.G(bArr2, bArr);
            byte[] bArrDoFinal = cipher.doFinal(byteArray);
            bArrDoFinal.getClass();
            return bt.G(bArrG, bArrDoFinal);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ip8.a(gZIPOutputStream, th);
                throw th2;
            }
        }
    }

    public static String b(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, (SecretKeySpec) b.getValue(), new GCMParameterSpec(128, bArr, 4, 12));
        cipher.updateAAD(a);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(cipher.doFinal(bArr, 16, bArr.length - 16)));
        try {
            byte[] bArrD = c8a.d(gZIPInputStream);
            gZIPInputStream.close();
            return new String(bArrD, fa1.a);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                ip8.a(gZIPInputStream, th);
                throw th2;
            }
        }
    }
}
