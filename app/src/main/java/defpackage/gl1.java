package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gl1 implements md5, vq1 {
    public static final z09 V = new z09(13);
    public final ra3 U;

    public gl1(ra3 ra3Var) {
        this.U = ra3Var;
    }

    @Override // defpackage.xq1
    public final /* bridge */ xq1 F(xq1 xq1Var) {
        return e69.h(this, xq1Var);
    }

    @Override // defpackage.xq1
    public final /* bridge */ vq1 Q(wq1 wq1Var) {
        return e69.f(this, wq1Var);
    }

    @Override // defpackage.xq1
    public final Object V(n93 n93Var, Object obj) {
        return n93Var.k(obj, this);
    }

    @Override // defpackage.md5
    public final List d(Integer num) {
        return this.U.H();
    }

    @Override // defpackage.xq1
    public final /* bridge */ xq1 d0(wq1 wq1Var) {
        return e69.g(this, wq1Var);
    }

    @Override // defpackage.vq1
    public final wq1 getKey() {
        return V;
    }

    @Override // defpackage.md5
    public final boolean l() {
        return this.U.C;
    }
}
