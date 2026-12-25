package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ml0 {
    public static final Object s = new Object();
    public static final SparseArray t = new SparseArray();
    public final ol0 c;
    public final Executor d;
    public final Handler e;
    public final HandlerThread f;
    public gb g;
    public uk0 h;
    public hl0 i;
    public e26 j;
    public gh5 k;
    public final r66 l;
    public final le0 m;
    public final pj0 n;
    public final g77 o;
    public int p;
    public final Integer r;
    public final uj0 a = new uj0();
    public final Object b = new Object();
    public le4 q = st3.W;

    /* JADX WARN: Code restructure failed: missing block: B:121:0x027e, code lost:
    
        r5 = r11;
        r11 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ml0(android.content.Context r11, defpackage.ub4 r12) {
        /*
            Method dump skipped, instruction units count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml0.<init>(android.content.Context, ub4):void");
    }

    public static void a(Integer num) {
        synchronized (s) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray sparseArray = t;
                int iIntValue = ((Integer) sparseArray.get(num.intValue())).intValue() - 1;
                if (iIntValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(iIntValue));
                }
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b() {
        SparseArray sparseArray = t;
        if (sparseArray.size() == 0) {
            cba.b = 3;
            return;
        }
        if (sparseArray.get(3) != null) {
            cba.b = 3;
            return;
        }
        if (sparseArray.get(4) != null) {
            cba.b = 4;
        } else if (sparseArray.get(5) != null) {
            cba.b = 5;
        } else if (sparseArray.get(6) != null) {
            cba.b = 6;
        }
    }
}
