package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bq6 implements mf2 {
    public final dq6 U;
    public final long V;
    public final Object W;
    public final wl0 X;

    public bq6(dq6 dq6Var, long j, Object obj, wl0 wl0Var) {
        this.U = dq6Var;
        this.V = j;
        this.W = obj;
        this.X = wl0Var;
    }

    @Override // defpackage.mf2
    public final void a() {
        dq6 dq6Var = this.U;
        synchronized (dq6Var) {
            if (this.V >= dq6Var.p()) {
                Object[] objArr = dq6Var.b0;
                objArr.getClass();
                long j = this.V;
                if (objArr[((int) j) & (objArr.length - 1)] == this) {
                    es9.c(objArr, j, es9.a);
                    dq6Var.k();
                }
            }
        }
    }
}
