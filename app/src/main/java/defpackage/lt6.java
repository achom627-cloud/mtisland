package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lt6 extends iz3 {
    public yl j0;
    public b30 k0;
    public long l0;
    public long m0;
    public boolean n0;
    public final ji5 o0;

    public lt6(yl ylVar, b30 b30Var) {
        super(1);
        this.j0 = ylVar;
        this.k0 = b30Var;
        this.l0 = -9223372034707292160L;
        this.m0 = jn1.b(0, 0, 0, 0, 15);
        this.o0 = a5a.k(null);
    }

    @Override // defpackage.ku4
    public final void P0() {
        this.l0 = -9223372034707292160L;
        this.n0 = false;
    }

    @Override // defpackage.ku4
    public final void R0() {
        this.o0.setValue(null);
    }

    @Override // defpackage.iz3, defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        tl5 tl5VarE;
        jt6 jt6Var;
        long jD;
        jt6 jt6Var2;
        if (vn4Var.v()) {
            this.m0 = j;
            this.n0 = true;
            tl5VarE = nn4Var.e(j);
        } else {
            tl5VarE = nn4Var.e(this.n0 ? this.m0 : j);
        }
        tl5 tl5Var = tl5VarE;
        char c = ' ';
        long j2 = (((long) tl5Var.V) & 4294967295L) | (((long) tl5Var.U) << 32);
        if (vn4Var.v()) {
            this.l0 = j2;
            c = ' ';
            jD = j2;
            j2 = jD;
        } else {
            long j3 = !tx3.a(this.l0, -9223372034707292160L) ? this.l0 : j2;
            ji5 ji5Var = this.o0;
            jt6 jt6Var3 = (jt6) ji5Var.getValue();
            if (jt6Var3 != null) {
                lj ljVar = jt6Var3.a;
                boolean z = (tx3.a(j3, ((tx3) ljVar.e()).a) || ljVar.g()) ? false : true;
                if (!tx3.a(j3, ((tx3) ljVar.e.getValue()).a) || z) {
                    jt6Var3.b = ((tx3) ljVar.e()).a;
                    jt6Var2 = jt6Var3;
                    t7a.e(L0(), null, null, new nt0(jt6Var2, j3, this, (rp1) null), 3);
                } else {
                    jt6Var2 = jt6Var3;
                }
                jt6Var = jt6Var2;
            } else {
                long j4 = j3;
                jt6Var = new jt6(new lj(new tx3(j4), hv9.h, new tx3(4294967297L), 8), j4);
            }
            ji5Var.setValue(jt6Var);
            jD = jn1.d(j, ((tx3) jt6Var.a.e()).a);
        }
        int i = (int) (jD >> c);
        int i2 = (int) (jD & 4294967295L);
        return vn4Var.p0(i, i2, lr2.U, new kt6(this, j2, i, i2, vn4Var, tl5Var));
    }
}
