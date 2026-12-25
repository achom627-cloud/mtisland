package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jg5 implements k84 {
    public final ug5 a;
    public final d9a b;
    public final cf c;

    public jg5(ug5 ug5Var, ig5 ig5Var, cf cfVar) {
        this.a = ug5Var;
        this.b = ig5Var;
        this.c = cfVar;
    }

    @Override // defpackage.k84
    public final int a() {
        return this.b.e().V;
    }

    @Override // defpackage.k84
    public final Object b(int i) {
        Object objM = this.c.m(i);
        return objM == null ? this.b.f(i) : objM;
    }

    @Override // defpackage.k84
    public final void d(int i, Object obj, ra3 ra3Var, int i2) {
        ra3Var.c0(-1201380429);
        int i3 = (ra3Var.d(i) ? 4 : 2) | i2 | (ra3Var.h(obj) ? 32 : 16) | (ra3Var.f(this) ? 256 : 128);
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            j9a.a(obj, i, this.a.z, i29.c(1142237095, new ge3(this, i, 3), ra3Var), ra3Var, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(this, i, obj, i2, 13);
        }
    }

    @Override // defpackage.k84
    public final int e(Object obj) {
        return this.c.l(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jg5)) {
            return false;
        }
        return oz3.d(this.b, ((jg5) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
