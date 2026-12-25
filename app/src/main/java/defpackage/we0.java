package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class we0 implements wo7 {
    public final xe0 a;
    public final cq7 b;
    public final yh1 c;
    public bp7 d;

    public we0(xe0 xe0Var, cq7 cq7Var, yh1 yh1Var) {
        this.a = xe0Var;
        this.b = cq7Var;
        this.c = yh1Var;
    }

    @Override // defpackage.wo7
    public final void b(bp7 bp7Var) {
        this.d = bp7Var;
        if (bp7Var != null) {
            yh1 yh1Var = this.c;
            xe0 xe0Var = this.a;
            yh1Var.b(xe0Var);
            yh1Var.a(xe0Var, this.b.d);
            xe0Var.a(bp7Var, false);
        }
    }

    @Override // defpackage.wo7
    public final void reset() {
        xe0 xe0Var = this.a;
        synchronized (xe0Var.V) {
            try {
                ei1 ei1Var = xe0Var.X;
                if (ei1Var != null) {
                    xe0Var.X = null;
                    ei1Var.y0(new k30("The camera control has became inactive."));
                }
                ei1 ei1Var2 = xe0Var.Y;
                if (ei1Var2 != null) {
                    xe0Var.Y = null;
                    ei1Var2.y0(new k30("The camera control has became inactive."));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.b(this.a);
    }
}
