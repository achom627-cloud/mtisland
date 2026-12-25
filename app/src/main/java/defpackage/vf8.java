package defpackage;

import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vf8 {
    public static final int a;
    public static final LinkedBlockingQueue b;

    static {
        int iMax = Math.max(16384, 8192);
        a = iMax;
        b = new LinkedBlockingQueue(131072 / iMax);
    }

    public static byte[] a(int i) {
        byte[] bArr;
        return (i != a || (bArr = (byte[]) b.poll()) == null) ? new byte[i] : bArr;
    }

    public static void b(byte[] bArr) {
        if (bArr.length == a) {
            b.offer(bArr);
        }
    }
}
