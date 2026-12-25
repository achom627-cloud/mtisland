package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wb {
    public final de1 a;
    public final long b;
    public final ph0 c;
    public final Throwable d;

    public wb(de1 de1Var, ph0 ph0Var, Exception exc, int i) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        ph0Var = (i & 4) != 0 ? null : ph0Var;
        exc = (i & 8) != 0 ? null : exc;
        this.a = de1Var;
        this.b = jElapsedRealtimeNanos;
        this.c = ph0Var;
        this.d = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb)) {
            return false;
        }
        wb wbVar = (wb) obj;
        return this.a == wbVar.a && this.b == wbVar.b && oz3.d(this.c, wbVar.c) && oz3.d(this.d, wbVar.d);
    }

    public final int hashCode() {
        int iC = uq1.c(this.a.hashCode() * 31, 31, this.b);
        ph0 ph0Var = this.c;
        int iHashCode = (iC + (ph0Var == null ? 0 : Integer.hashCode(ph0Var.a))) * 31;
        Throwable th = this.d;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "ClosingInfo(reason=" + this.a + ", closingTimestamp=" + ((Object) kf7.a(this.b)) + ", errorCode=" + this.c + ", exception=" + this.d + ')';
    }
}
