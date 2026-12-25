package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u01 implements k46, bg3 {
    public final long U;
    public final nu V;
    public fg3 W;

    public u01(long j) {
        this.U = j;
        if (j <= 0) {
            ev2.o("Failed requirement.");
            throw null;
        }
        nu nuVar = new nu();
        nuVar.a = 0L;
        this.V = nuVar;
    }

    @Override // defpackage.k46
    public final void Q(z46 z46Var, long j, se seVar) {
        long j2;
        long j3;
        nu nuVar = this.V;
        do {
            j2 = nuVar.a;
            j3 = j2 != -1 ? 1 + j2 : -1L;
        } while (!nu.b.compareAndSet(nuVar, j2, j3));
        if (j3 == this.U) {
            Log.w("CXCP", "Capture processing is now enabled for " + this.W + " after " + j3 + " frames.");
            fg3 fg3Var = this.W;
            fg3Var.getClass();
            fg3Var.G(true);
        }
    }

    @Override // defpackage.bg3
    public final void a() {
        long j;
        nu nuVar = this.V;
        do {
            j = nuVar.a;
        } while (!nu.b.compareAndSet(nuVar, j, j != -1 ? 0L : -1L));
        fg3 fg3Var = this.W;
        fg3Var.getClass();
        fg3Var.G(false);
        StringBuilder sb = new StringBuilder("Capture processing has been disabled for ");
        fg3 fg3Var2 = this.W;
        fg3Var2.getClass();
        sb.append(fg3Var2);
        sb.append(" until ");
        sb.append(this.U);
        sb.append(" frames have been completed.");
        Log.w("CXCP", sb.toString());
    }

    @Override // defpackage.bg3
    public final void b() {
        this.V.a = -1L;
        fg3 fg3Var = this.W;
        fg3Var.getClass();
        fg3Var.G(false);
    }

    @Override // defpackage.bg3
    public final void c() {
    }
}
