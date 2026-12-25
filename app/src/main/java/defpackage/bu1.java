package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bu1 implements mo6 {
    public final er3 a;
    public final dk5 b;
    public int c;
    public zf d;

    public bu1(er3 er3Var, dk5 dk5Var) {
        er3Var.getClass();
        dk5Var.getClass();
        this.a = er3Var;
        this.b = dk5Var;
        this.c = -1;
    }

    @Override // defpackage.mo6
    public final c89 a(long j, d64 d64Var, dc2 dc2Var) {
        d64Var.getClass();
        dc2Var.getClass();
        int i = ln4.i(Math.min(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))));
        if (i <= 0) {
            return new ce5(bg.a());
        }
        if (this.c != i || this.d == null) {
            this.b.getClass();
            this.d = dk5.a(this.a, i);
            this.c = i;
        }
        zf zfVar = this.d;
        return zfVar != null ? new ce5(zfVar) : new ce5(bg.a());
    }
}
