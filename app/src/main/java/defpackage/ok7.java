package defpackage;

import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ok7 {
    public static final g77 a = new g77(new cm6(17));
    public static final g77 b = new g77(new nk7(10));
    public static final g77 c = new g77(new cm6(24));
    public static final g77 d = new g77(new cm6(25));
    public static final g77 e = new g77(new cm6(26));
    public static final g77 f = new g77(new cm6(27));
    public static final g77 g = new g77(new cm6(29));
    public static final g77 h = new g77(new nk7(0));
    public static final g77 i = new g77(new nk7(1));
    public static final g77 j = new g77(new nk7(2));
    public static final g77 k = new g77(new cm6(28));
    public static final g77 l = new g77(new nk7(3));
    public static final g77 m = new g77(new nk7(4));
    public static final g77 n = new g77(new nk7(5));
    public static final g77 o = new g77(new nk7(6));
    public static final g77 p = new g77(new nk7(7));
    public static final g77 q = new g77(new nk7(8));
    public static final g77 r = new g77(new nk7(9));
    public static final g77 s = new g77(new cm6(18));
    public static final g77 t = new g77(new cm6(19));
    public static final g77 u = new g77(new cm6(20));
    public static final g77 v = new g77(new cm6(21));
    public static final g77 w = new g77(new cm6(22));
    public static final g77 x = new g77(new cm6(23));

    public static String a(String[] strArr) {
        byte[] bArrDecode = Base64.decode(bt.D(strArr, null, null, null, 62), 0);
        int length = bArrDecode.length;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = (byte) (bArrDecode[i2] ^ 66);
        }
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        return new String(bArr, charset);
    }

    public static String b() {
        return (String) u.getValue();
    }
}
