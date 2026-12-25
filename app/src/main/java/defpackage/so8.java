package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class so8 {
    public static final j79 a;

    static {
        oo8 oo8Var;
        try {
            SystemClock.elapsedRealtimeNanos();
            oo8Var = new oo8(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            oo8Var = new oo8(1);
        }
        a = oo8Var;
    }
}
