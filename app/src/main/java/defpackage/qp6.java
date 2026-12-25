package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qp6 implements lo1 {
    public final int a;
    public final nj b;
    public final nj c;
    public final nj d;
    public final boolean e;

    public qp6(String str, int i, nj njVar, nj njVar2, nj njVar3, boolean z) {
        this.a = i;
        this.b = njVar;
        this.c = njVar2;
        this.d = njVar3;
        this.e = z;
    }

    @Override // defpackage.lo1
    public final wn1 a(ti4 ti4Var, ji4 ji4Var, a10 a10Var) {
        return new hj7(a10Var, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.b + ", end: " + this.c + ", offset: " + this.d + "}";
    }
}
