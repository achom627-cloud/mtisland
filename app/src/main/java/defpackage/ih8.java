package defpackage;

import java.util.Locale;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ih8 implements Runnable {
    public final boolean U;
    public final boolean V;
    public final long W;
    public volatile ScheduledFuture X;
    public volatile boolean Y;
    public final /* synthetic */ mh8 Z;

    public ih8(mh8 mh8Var, ob8 ob8Var, boolean z) {
        this.Z = mh8Var;
        this.U = z;
        if (ob8Var == null) {
            this.V = false;
            this.W = 0L;
        } else {
            this.V = true;
            this.W = ob8Var.a();
        }
    }

    public final pe8 a() {
        long j = this.W;
        long jAbs = Math.abs(j) / 1000000000;
        long jAbs2 = Math.abs(j) % 1000000000;
        StringBuilder sb = new StringBuilder();
        sb.append(true != this.U ? "CallOptions" : "Context");
        sb.append(" deadline exceeded after ");
        if (j < 0) {
            sb.append('-');
        }
        sb.append(jAbs);
        Locale locale = Locale.US;
        sb.append(String.format(locale, ".%09d", Long.valueOf(jAbs2)));
        sb.append("s. ");
        mh8 mh8Var = this.Z;
        Long l = (Long) mh8Var.h.b(wa8.a);
        sb.append(String.format(locale, "Name resolution delay %.9f seconds.", Double.valueOf(l == null ? 0.0d : l.longValue() / mh8.p)));
        if (mh8Var.i != null) {
            gj8 gj8Var = new gj8();
            mh8Var.i.r(gj8Var);
            sb.append(' ');
            sb.append(gj8Var);
        }
        return pe8.h.e(sb.toString());
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.Z.i.v(a());
    }
}
