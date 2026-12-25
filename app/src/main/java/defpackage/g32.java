package defpackage;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g32 {
    public final ov1 a;
    public final bs5 b;

    public g32(ov1 ov1Var) {
        ov1Var.getClass();
        this.a = ov1Var;
        this.b = new bs5("SECURE_DATA");
    }

    public static String a(String str, SecretKey secretKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDecode = Base64.decode(str, 0);
        bArrDecode.getClass();
        byte[] bArrH = bt.H(bArrDecode, xu9.i(0, 16));
        byte[] bArrH2 = bt.H(bArrDecode, xu9.i(16, bArrDecode.length));
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(2, secretKey, new IvParameterSpec(bArrH));
        byte[] bArrDoFinal = cipher.doFinal(bArrH2);
        bArrDoFinal.getClass();
        return new String(bArrDoFinal, fa1.a);
    }

    public static SecretKey b() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (!keyStore.containsAlias("pro_version_key")) {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("pro_version_key", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").build();
            keyGenParameterSpecBuild.getClass();
            keyGenerator.init(keyGenParameterSpecBuild);
            keyGenerator.generateKey();
        }
        Key key = keyStore.getKey("pro_version_key", null);
        key.getClass();
        return (SecretKey) key;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(sp1 sp1Var) {
        y22 y22Var;
        Integer num;
        if (sp1Var instanceof y22) {
            y22Var = (y22) sp1Var;
            int i = y22Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                y22Var.Z = i - Integer.MIN_VALUE;
            } else {
                y22Var = new y22(this, sp1Var);
            }
        } else {
            y22Var = new y22(this, sp1Var);
        }
        Object objK = y22Var.X;
        int i2 = y22Var.Z;
        if (i2 == 0) {
            fy9.e(objK);
            t13 t13VarV = this.a.v();
            y22Var.Z = 1;
            objK = pz9.k(t13VarV, y22Var);
            hr1 hr1Var = hr1.U;
            if (objK == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objK);
        }
        dy4 dy4Var = (dy4) objK;
        String str = (String) dy4Var.c(this.b);
        Object objC = dy4Var.c(n72.d);
        Boolean bool = Boolean.FALSE;
        if (oz3.d(objC, bool) && ((num = (Integer) dy4Var.c(n72.b)) == null || num.intValue() != 148)) {
            return bool;
        }
        boolean zEquals = false;
        if (str != null && str.length() != 0) {
            try {
                zEquals = a(str, b()).equals("yes");
            } catch (Exception unused) {
            }
        }
        return Boolean.valueOf(zEquals);
    }

    public final t13 d() {
        return pz9.i(new c32(this.a.v(), this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(boolean z, sp1 sp1Var) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        f32 f32Var;
        if (sp1Var instanceof f32) {
            f32Var = (f32) sp1Var;
            int i = f32Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                f32Var.Z = i - Integer.MIN_VALUE;
            } else {
                f32Var = new f32(this, sp1Var);
            }
        } else {
            f32Var = new f32(this, sp1Var);
        }
        Object obj = f32Var.X;
        int i2 = f32Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            SecretKey secretKeyB = b();
            String str = z ? "yes" : "no";
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, secretKeyB);
            byte[] bytes = str.getBytes(fa1.a);
            bytes.getClass();
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            byte[] iv = cipher.getIV();
            iv.getClass();
            bArrDoFinal.getClass();
            String strEncodeToString = Base64.encodeToString(bt.G(iv, bArrDoFinal), 0);
            strEncodeToString.getClass();
            cs csVar = new cs(this, strEncodeToString, rp1Var, 21);
            f32Var.Z = 1;
            Object objA = ij9.a(this.a, csVar, f32Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }
}
