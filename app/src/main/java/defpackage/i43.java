package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i43 {
    public final n43 a;
    public final uc b;
    public final iy4 c;
    public final iy4 d;
    public boolean e;

    public i43(n43 n43Var, uc ucVar) {
        this.a = n43Var;
        this.b = ucVar;
        iy4 iy4Var = sb6.a;
        this.c = new iy4();
        this.d = new iy4();
    }

    public final void a() {
        if (this.e) {
            return;
        }
        pc pcVar = new pc(0, this, i43.class, "invalidateNodes", "invalidateNodes()V", 0, 0, 2);
        yx4 yx4Var = this.b.j1;
        if (!yx4Var.e(pcVar)) {
            yx4Var.a(pcVar);
        }
        this.e = true;
    }
}
