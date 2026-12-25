package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lv9 {
    public static final sv4 a = new sv4(24);

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] a(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static final zd1 b(cu7 cu7Var) {
        zd1 zd1Var;
        cu7Var.getClass();
        synchronized (a) {
            zd1Var = (zd1) cu7Var.c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (zd1Var == null) {
                xq1 xq1Var = gr2.U;
                try {
                    da2 da2Var = af2.a;
                    xq1Var = yj4.a.Z;
                } catch (IllegalStateException | q45 unused) {
                }
                zd1 zd1Var2 = new zd1(xq1Var.F(e7a.a()));
                cu7Var.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", zd1Var2);
                zd1Var = zd1Var2;
            }
        }
        return zd1Var;
    }

    public static boolean c(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i = 0; i < bArr2.length; i++) {
                if (bArr[i] == bArr2[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public static final Rect d(px3 px3Var) {
        return new Rect(px3Var.a, px3Var.b, px3Var.c, px3Var.d);
    }

    public static final RectF e(x16 x16Var) {
        return new RectF(x16Var.a, x16Var.b, x16Var.c, x16Var.d);
    }

    public static final x16 f(RectF rectF) {
        return new x16(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
