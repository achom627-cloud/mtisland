package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class vy extends qu4 {
    public final long b;
    public final float c = 1.0f;
    public final mo6 d;

    public vy(long j, mo6 mo6Var) {
        this.b = j;
        this.d = mo6Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        zy zyVar = new zy();
        zyVar.i0 = this.b;
        zyVar.j0 = this.d;
        zyVar.k0 = 9205357640488583168L;
        return zyVar;
    }

    public final boolean equals(Object obj) {
        vy vyVar = obj instanceof vy ? (vy) obj : null;
        return vyVar != null && ef1.d(this.b, vyVar.b) && this.c == vyVar.c && oz3.d(this.d, vyVar.d);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        zy zyVar = (zy) ku4Var;
        zyVar.i0 = this.b;
        mo6 mo6Var = zyVar.j0;
        mo6 mo6Var2 = this.d;
        if (!oz3.d(mo6Var, mo6Var2)) {
            zyVar.j0 = mo6Var2;
            o1a.c(zyVar);
        }
        df9.h(zyVar);
    }

    public final int hashCode() {
        int i = ef1.k;
        return this.d.hashCode() + kq5.d(this.c, Long.hashCode(this.b) * 961, 31);
    }
}
