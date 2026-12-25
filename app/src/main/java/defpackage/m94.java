package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m94 extends p00 {
    public final k94 c;
    public final n84 d;
    public final long e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ n84 g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ z20 j;
    public final /* synthetic */ a30 k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ long n;
    public final /* synthetic */ v94 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m94(long j, boolean z, k94 k94Var, n84 n84Var, int i, int i2, z20 z20Var, a30 a30Var, int i3, int i4, long j2, v94 v94Var) {
        super(3);
        this.f = z;
        this.g = n84Var;
        this.h = i;
        this.i = i2;
        this.j = z20Var;
        this.k = a30Var;
        this.l = i3;
        this.m = i4;
        this.n = j2;
        this.o = v94Var;
        this.c = k94Var;
        this.d = n84Var;
        this.e = jn1.b(0, z ? in1.h(j) : Integer.MAX_VALUE, 0, z ? Integer.MAX_VALUE : in1.g(j), 5);
    }

    public final p94 H(int i, long j) {
        k94 k94Var = this.c;
        Object objB = k94Var.b(i);
        Object objD = k94Var.b.d(i);
        return new p94(i, v(this.d, i, j), this.f, this.j, this.k, this.g.V.getLayoutDirection(), this.l, this.m, i == this.h + (-1) ? 0 : this.i, this.n, objB, objD, this.o.o, j);
    }

    @Override // defpackage.p00
    public final o84 t(int i, int i2, int i3, long j) {
        return H(i, j);
    }
}
