package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aw8 {
    public static final aw8 b;
    public static final aw8 c;
    public final Throwable a;

    static {
        if (np9.X) {
            c = null;
            b = null;
        } else {
            c = new aw8(null);
            b = new aw8(null);
        }
    }

    public aw8(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
