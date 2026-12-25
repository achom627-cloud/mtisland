package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zg7 implements mo6 {
    public final mo6 a;

    public zg7(bu1 bu1Var) {
        bu1Var.getClass();
        this.a = bu1Var;
    }

    @Override // defpackage.mo6
    public final c89 a(long j, d64 d64Var, dc2 dc2Var) {
        d64Var.getClass();
        dc2Var.getClass();
        zf zfVarA = bg.a();
        d89.a(zfVarA, this.a.a(j, d64Var, dc2Var));
        zf zfVarA2 = bg.a();
        zf.b(zfVarA2, new x16(0.0f, 0.0f, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) * 0.6f));
        zf zfVarA3 = bg.a();
        zfVarA3.j(zfVarA, zfVarA2, 1);
        return new ce5(zfVarA3);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zg7) && oz3.d(((zg7) obj).a, this.a);
    }

    public final int hashCode() {
        return Float.hashCode(0.6f) + (this.a.hashCode() * 31);
    }
}
