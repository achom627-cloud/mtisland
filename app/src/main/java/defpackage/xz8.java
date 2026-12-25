package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xz8 {
    public static final xz8 d = new xz8();
    public final Runnable a;
    public final Executor b;
    public xz8 c;

    public xz8() {
        this.a = null;
        this.b = null;
    }

    public xz8(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
