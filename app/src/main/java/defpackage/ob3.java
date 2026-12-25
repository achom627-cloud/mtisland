package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ob3 implements mo6 {
    public final o93 a;

    public ob3(o93 o93Var) {
        this.a = o93Var;
    }

    @Override // defpackage.mo6
    public final c89 a(long j, d64 d64Var, dc2 dc2Var) {
        zf zfVarA = bg.a();
        this.a.h(zfVarA, new ht6(j), d64Var);
        zfVarA.e();
        return new ce5(zfVarA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        ob3 ob3Var = obj instanceof ob3 ? (ob3) obj : null;
        return (ob3Var != null ? ob3Var.a : null) == this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
