package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kq1 extends qu4 {
    public final vh7 b;
    public final ac7 c;
    public final hb4 d;
    public final boolean e;
    public final s95 f;
    public final rb7 g;
    public final qt3 h;
    public final r43 i;

    public kq1(vh7 vh7Var, ac7 ac7Var, hb4 hb4Var, boolean z, s95 s95Var, rb7 rb7Var, qt3 qt3Var, r43 r43Var) {
        this.b = vh7Var;
        this.c = ac7Var;
        this.d = hb4Var;
        this.e = z;
        this.f = s95Var;
        this.g = rb7Var;
        this.h = qt3Var;
        this.i = r43Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        nq1 nq1Var = new nq1();
        nq1Var.k0 = this.b;
        nq1Var.l0 = this.c;
        nq1Var.m0 = this.d;
        nq1Var.n0 = this.e;
        nq1Var.o0 = this.f;
        rb7 rb7Var = this.g;
        nq1Var.p0 = rb7Var;
        nq1Var.q0 = this.h;
        nq1Var.r0 = this.i;
        rb7Var.f = new lq1(nq1Var, 4);
        return nq1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kq1) {
            kq1 kq1Var = (kq1) obj;
            if (this.b.equals(kq1Var.b) && oz3.d(this.c, kq1Var.c) && this.d == kq1Var.d && this.e == kq1Var.e && oz3.d(this.f, kq1Var.f) && this.g == kq1Var.g && oz3.d(this.h, kq1Var.h) && oz3.d(this.i, kq1Var.i)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        nq1 nq1Var = (nq1) ku4Var;
        boolean z = nq1Var.n0;
        qt3 qt3Var = nq1Var.q0;
        rb7 rb7Var = nq1Var.p0;
        nq1Var.k0 = this.b;
        ac7 ac7Var = this.c;
        nq1Var.l0 = ac7Var;
        nq1Var.m0 = this.d;
        boolean z2 = this.e;
        nq1Var.n0 = z2;
        nq1Var.o0 = this.f;
        rb7 rb7Var2 = this.g;
        nq1Var.p0 = rb7Var2;
        qt3 qt3Var2 = this.h;
        nq1Var.q0 = qt3Var2;
        nq1Var.r0 = this.i;
        if (z2 != z || z2 != z || !oz3.d(qt3Var2, qt3Var) || !ad7.c(ac7Var.b)) {
            o1a.c(nq1Var);
        }
        if (rb7Var2 != rb7Var) {
            rb7Var2.f = new lq1(nq1Var, 0);
        }
    }

    public final int hashCode() {
        return this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + kq5.g(kq5.g(kq5.g((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, false), 31, this.e), 31, false)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.b + ", value=" + this.c + ", state=" + this.d + ", readOnly=false, enabled=" + this.e + ", isPassword=false, offsetMapping=" + this.f + ", manager=" + this.g + ", imeOptions=" + this.h + ", focusRequester=" + this.i + ")";
    }
}
