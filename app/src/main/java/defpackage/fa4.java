package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fa4 implements k84 {
    public final va4 a;
    public final ea4 b;
    public final cf c;

    public fa4(va4 va4Var, ea4 ea4Var, cf cfVar) {
        this.a = va4Var;
        this.b = ea4Var;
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
    public final Object c(int i) {
        return this.b.d(i);
    }

    @Override // defpackage.k84
    public final void d(int i, Object obj, ra3 ra3Var, int i2) {
        ra3Var.c0(89098518);
        int i3 = 2;
        int i4 = (ra3Var.d(i) ? 4 : 2) | i2 | (ra3Var.h(obj) ? 32 : 16) | (ra3Var.f(this) ? 256 : 128);
        if (ra3Var.R(i4 & 1, (i4 & 147) != 146)) {
            j9a.a(obj, i, this.a.s, i29.c(608834466, new ge3(this, i, i3), ra3Var), ra3Var, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & 112));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(this, i, obj, i2, 11);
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
        if (!(obj instanceof fa4)) {
            return false;
        }
        return oz3.d(this.b, ((fa4) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
