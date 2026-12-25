package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m16 {
    public il1 a;
    public int b;
    public ma3 c;
    public n93 d;
    public int e;
    public ux4 f;
    public hy4 g;

    public m16(il1 il1Var) {
        this.a = il1Var;
    }

    public final boolean a() {
        if (this.a != null) {
            ma3 ma3Var = this.c;
            if (ma3Var != null ? ma3Var.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final d04 b(Object obj) {
        d04 d04VarS;
        il1 il1Var = this.a;
        return (il1Var == null || (d04VarS = il1Var.s(this, obj)) == null) ? d04.U : d04VarS;
    }

    public final void c() {
        il1 il1Var = this.a;
        if (il1Var != null) {
            il1Var.i0 = true;
            il1Var.n0.h();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void d(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }

    public final void e(n93 n93Var) {
        this.d = n93Var;
    }
}
