package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fn4 implements mo6 {
    public final zf a;
    public zf b;
    public long c = 9205357640488583168L;

    public fn4(y86 y86Var) {
        this.a = c3a.f(y86Var, null, false, 13);
    }

    @Override // defpackage.mo6
    public final c89 a(long j, d64 d64Var, dc2 dc2Var) {
        zf zfVar;
        if (!ht6.a(j, this.c) || (zfVar = this.b) == null) {
            this.c = j;
            this.b = bg.a();
        } else {
            zfVar.l();
        }
        zf zfVar2 = this.b;
        zfVar2.getClass();
        zf.a(zfVar2, this.a);
        float[] fArrA = mn4.a();
        mn4.g(fArrA, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (4294967295L & j)), 4);
        zfVar2.m(fArrA);
        zfVar2.n(p95.g(e4a.c(j), zfVar2.g().c()));
        return new ce5(zfVar2);
    }
}
