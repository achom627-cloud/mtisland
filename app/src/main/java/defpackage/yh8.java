package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yh8 implements Runnable {
    public final /* synthetic */ long U;
    public final /* synthetic */ mk8 V;

    public yh8(mk8 mk8Var, long j) {
        this.U = j;
        this.V = mk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.U;
        long jAbs = Math.abs(j) / 1000000000;
        long jAbs2 = Math.abs(j) % 1000000000;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append("ClientCall started after CallOptions deadline was exceeded. Deadline has been exceeded for ");
        } else {
            sb.append("Deadline CallOptions was exceeded after ");
        }
        sb.append(jAbs);
        sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        sb.append("s waiting for ");
        mk8 mk8Var = this.V;
        sb.append(mk8Var.a);
        mk8Var.h(pe8.h.e(sb.toString()), true);
    }
}
