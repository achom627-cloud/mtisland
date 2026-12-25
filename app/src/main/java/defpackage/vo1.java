package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vo1 extends qu4 {
    public final ct3 b;
    public final w06 c;
    public final st d;
    public final z83 e;
    public final o9 f;
    public final zo1 g;
    public final bu h;

    public vo1(ct3 ct3Var, w06 w06Var, st stVar, z83 z83Var, o9 o9Var, zo1 zo1Var, bu buVar) {
        this.b = ct3Var;
        this.c = w06Var;
        this.d = stVar;
        this.e = z83Var;
        this.f = o9Var;
        this.g = zo1Var;
        this.h = buVar;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        st stVar = this.d;
        w06 w06Var = this.c;
        ct3 ct3Var = this.b;
        tt ttVar = new tt(w06Var, ct3Var, stVar);
        zt ztVar = new zt(ttVar);
        ztVar.g0 = this.e;
        zo1 zo1Var = this.g;
        ztVar.h0 = zo1Var;
        ztVar.i0 = 1;
        ztVar.j0 = this.h;
        ztVar.o(ttVar);
        pt6 pt6Var = ct3Var.o;
        return new wo1(ztVar, this.f, zo1Var, pt6Var instanceof ln1 ? (ln1) pt6Var : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vo1) {
            vo1 vo1Var = (vo1) obj;
            if (this.b.equals(vo1Var.b) && this.c == vo1Var.c && oz3.d(this.d, vo1Var.d) && oz3.d(this.e, vo1Var.e) && oz3.d(this.f, vo1Var.f) && oz3.d(this.g, vo1Var.g) && Float.compare(1.0f, 1.0f) == 0 && oz3.d(this.h, vo1Var.h)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        wo1 wo1Var = (wo1) ku4Var;
        long jI = wo1Var.n0.i();
        ln1 ln1Var = wo1Var.m0;
        st stVar = this.d;
        w06 w06Var = this.c;
        ct3 ct3Var = this.b;
        tt ttVar = new tt(w06Var, ct3Var, stVar);
        zt ztVar = wo1Var.n0;
        ztVar.g0 = this.e;
        zo1 zo1Var = this.g;
        ztVar.h0 = zo1Var;
        ztVar.i0 = 1;
        ztVar.j0 = this.h;
        ztVar.o(ttVar);
        boolean zA = ht6.a(jI, ztVar.i());
        wo1Var.i0 = this.f;
        pt6 pt6Var = ct3Var.o;
        wo1Var.m0 = pt6Var instanceof ln1 ? (ln1) pt6Var : null;
        wo1Var.j0 = zo1Var;
        wo1Var.k0 = 1.0f;
        wo1Var.l0 = true;
        boolean zD = oz3.d(ln1Var, wo1Var.m0);
        if (!zA || !zD) {
            k8a.b(wo1Var);
        }
        df9.h(wo1Var);
    }

    public final int hashCode() {
        int iG = kq5.g(kq5.d(1.0f, (this.g.hashCode() + ((this.f.hashCode() + hi0.x(1, (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31)) * 961, 31)) * 31)) * 31, 961), 31, true);
        bu buVar = this.h;
        return (iG + (buVar == null ? 0 : buVar.hashCode())) * 31;
    }

    public final String toString() {
        return "ContentPainterElement(request=" + this.b + ", imageLoader=" + this.c + ", modelEqualityDelegate=" + this.d + ", transform=" + this.e + ", onState=null, filterQuality=Low, alignment=" + this.f + ", contentScale=" + this.g + ", alpha=1.0, colorFilter=null, clipToBounds=true, previewHandler=" + this.h + ", contentDescription=null)";
    }
}
