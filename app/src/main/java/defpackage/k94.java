package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k94 implements k84 {
    public final v94 a;
    public final j94 b;
    public final q74 c;
    public final cf d;

    public k94(v94 v94Var, j94 j94Var, q74 q74Var, cf cfVar) {
        this.a = v94Var;
        this.b = j94Var;
        this.c = q74Var;
        this.d = cfVar;
    }

    @Override // defpackage.k84
    public final int a() {
        return this.b.e().V;
    }

    @Override // defpackage.k84
    public final Object b(int i) {
        Object objM = this.d.m(i);
        return objM == null ? this.b.f(i) : objM;
    }

    @Override // defpackage.k84
    public final Object c(int i) {
        return this.b.d(i);
    }

    @Override // defpackage.k84
    public final void d(int i, Object obj, ra3 ra3Var, int i2) {
        int i3;
        Object obj2;
        ra3 ra3Var2;
        ra3Var.c0(-462424778);
        int i4 = (ra3Var.d(i) ? 4 : 2) | i2 | (ra3Var.h(obj) ? 32 : 16) | (ra3Var.f(this) ? 256 : 128);
        int i5 = 1;
        if (ra3Var.R(i4 & 1, (i4 & 147) != 146)) {
            ra3Var2 = ra3Var;
            j9a.a(obj, i, this.a.s, i29.c(-824725566, new ge3(this, i, i5), ra3Var), ra3Var2, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & 112));
            obj2 = obj;
            i3 = i;
        } else {
            i3 = i;
            obj2 = obj;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(this, i3, obj2, i2, 10);
        }
    }

    @Override // defpackage.k84
    public final int e(Object obj) {
        return this.d.l(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k94)) {
            return false;
        }
        return oz3.d(this.b, ((k94) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
