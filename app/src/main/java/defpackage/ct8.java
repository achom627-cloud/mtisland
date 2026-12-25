package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ct8 {
    public static final ct8 d = new ct8();
    public final Runnable a;
    public final Executor b;
    public ct8 c;

    public ct8() {
        this.a = null;
        this.b = null;
    }

    public ct8(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
