package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class at3 {
    public static final at3 o;
    public final tz2 a;
    public final xq1 b;
    public final xq1 c;
    public final xq1 d;
    public final qc0 e;
    public final qc0 f;
    public final qc0 g;
    public final z83 h;
    public final z83 i;
    public final z83 j;
    public final pt6 k;
    public final kb6 l;
    public final rr5 m;
    public final zx2 n;

    static {
        mg mgVar = mg.l0;
        e34 e34Var = tz2.U;
        da2 da2Var = af2.a;
        o92 o92Var = o92.W;
        e16 e16Var = pt6.a;
        rr5 rr5Var = rr5.U;
        zx2 zx2Var = zx2.b;
        gr2 gr2Var = gr2.U;
        qc0 qc0Var = qc0.ENABLED;
        o = new at3(e34Var, gr2Var, o92Var, o92Var, qc0Var, qc0Var, qc0Var, mgVar, mgVar, mgVar, e16Var, kb6.V, rr5Var, zx2Var);
    }

    public at3(tz2 tz2Var, xq1 xq1Var, xq1 xq1Var2, xq1 xq1Var3, qc0 qc0Var, qc0 qc0Var2, qc0 qc0Var3, z83 z83Var, z83 z83Var2, z83 z83Var3, pt6 pt6Var, kb6 kb6Var, rr5 rr5Var, zx2 zx2Var) {
        this.a = tz2Var;
        this.b = xq1Var;
        this.c = xq1Var2;
        this.d = xq1Var3;
        this.e = qc0Var;
        this.f = qc0Var2;
        this.g = qc0Var3;
        this.h = z83Var;
        this.i = z83Var2;
        this.j = z83Var3;
        this.k = pt6Var;
        this.l = kb6Var;
        this.m = rr5Var;
        this.n = zx2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof at3)) {
            return false;
        }
        at3 at3Var = (at3) obj;
        return oz3.d(this.a, at3Var.a) && oz3.d(this.b, at3Var.b) && oz3.d(this.c, at3Var.c) && oz3.d(this.d, at3Var.d) && this.e == at3Var.e && this.f == at3Var.f && this.g == at3Var.g && oz3.d(this.h, at3Var.h) && oz3.d(this.i, at3Var.i) && oz3.d(this.j, at3Var.j) && oz3.d(this.k, at3Var.k) && this.l == at3Var.l && this.m == at3Var.m && oz3.d(this.n, at3Var.n);
    }

    public final int hashCode() {
        return this.n.a.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Defaults(fileSystem=" + this.a + ", interceptorCoroutineContext=" + this.b + ", fetcherCoroutineContext=" + this.c + ", decoderCoroutineContext=" + this.d + ", memoryCachePolicy=" + this.e + ", diskCachePolicy=" + this.f + ", networkCachePolicy=" + this.g + ", placeholderFactory=" + this.h + ", errorFactory=" + this.i + ", fallbackFactory=" + this.j + ", sizeResolver=" + this.k + ", scale=" + this.l + ", precision=" + this.m + ", extras=" + this.n + ")";
    }
}
