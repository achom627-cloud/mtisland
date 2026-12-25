package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rk extends iz3 {
    public ai7 j0;
    public oy4 k0;
    public sk l0;
    public tl5 m0;
    public tl5 n0;
    public long o0;
    public long p0;
    public final pk q0;
    public final pk r0;
    public long s0;

    public rk(ai7 ai7Var, oy4 oy4Var, sk skVar) {
        super(1);
        this.j0 = ai7Var;
        this.k0 = oy4Var;
        this.l0 = skVar;
        this.o0 = 0L;
        this.p0 = 0L;
        this.q0 = new pk(this, 1);
        this.r0 = new pk(this, 0);
        this.s0 = -9223372034707292160L;
    }

    @Override // defpackage.ku4
    public final void R0() {
        this.s0 = -9223372034707292160L;
    }

    @Override // defpackage.iz3, defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        long j2;
        tl5 tl5VarE = nn4Var.e(j);
        if (vn4Var.v()) {
            j2 = (((long) tl5VarE.U) << 32) | (((long) tl5VarE.V) & 4294967295L);
        } else {
            ai7 ai7Var = this.j0;
            int i = tl5VarE.U;
            if (ai7Var == null) {
                j2 = (((long) i) << 32) | (((long) tl5VarE.V) & 4294967295L);
                this.s0 = j2;
            } else {
                long j3 = (((long) tl5VarE.V) & 4294967295L) | (((long) i) << 32);
                zh7 zh7VarA = ai7Var.a(new qk(this, j3, 0), null, null, new qk(this, j3, 1));
                j2 = ((tx3) zh7VarA.getValue()).a;
                this.s0 = ((tx3) zh7VarA.getValue()).a;
            }
        }
        boolean zV = vn4Var.v();
        lr2 lr2Var = lr2.U;
        if (zV) {
            this.m0 = tl5VarE;
            this.o0 = j2;
            return vn4Var.p0((int) (j2 >> 32), (int) (j2 & 4294967295L), lr2Var, this.q0);
        }
        this.n0 = tl5VarE;
        this.p0 = j2;
        return vn4Var.p0((int) (j2 >> 32), (int) (j2 & 4294967295L), lr2Var, this.r0);
    }
}
