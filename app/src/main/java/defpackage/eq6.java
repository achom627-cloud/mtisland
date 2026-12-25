package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eq6 extends j1 {
    public long a;
    public wl0 b;

    @Override // defpackage.j1
    public final boolean a(i1 i1Var) {
        dq6 dq6Var = (dq6) i1Var;
        if (this.a >= 0) {
            return false;
        }
        long j = dq6Var.c0;
        if (j < dq6Var.d0) {
            dq6Var.d0 = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.j1
    public final rp1[] b(i1 i1Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((dq6) i1Var).x(j);
    }
}
