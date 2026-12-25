package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class us2 extends t54 implements z83 {
    public final /* synthetic */ xs2 V;
    public final /* synthetic */ qz6 W;
    public final /* synthetic */ long X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ tl5 Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ aj2 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us2(xs2 xs2Var, zh7 zh7Var, long j, long j2, long j3, tl5 tl5Var, long j4, aj2 aj2Var) {
        super(1);
        this.V = xs2Var;
        this.W = zh7Var;
        this.X = j2;
        this.Y = j3;
        this.Z = tl5Var;
        this.a0 = j4;
        this.b0 = aj2Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        sl5 sl5Var = (sl5) obj;
        xs2 xs2Var = this.V;
        fq6 fq6Var = xs2Var.p0;
        long jA = 0;
        qz6 qz6Var = this.W;
        long j = qz6Var != null ? ((lx3) qz6Var.getValue()).a : 0L;
        fq6Var.b();
        if (fq6Var.b()) {
            fq6Var.c.getClass();
        }
        long jD = lx3.d(j, 0L);
        if (fq6Var.b()) {
            fq6Var.i = jD;
        }
        o9 o9Var = xs2Var.t0;
        if (o9Var != null) {
            jA = o9Var.a(this.X, this.Y, d64.U);
        }
        long jD2 = lx3.d(jA, jD);
        long j2 = this.a0;
        sl5Var.getClass();
        tl5 tl5Var = this.Z;
        sl5.a(sl5Var, tl5Var);
        tl5Var.n0(lx3.d((((long) (((int) (jD2 >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) (((int) (jD2 & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L), tl5Var.Y), 0.0f, this.b0);
        return mm7.a;
    }
}
