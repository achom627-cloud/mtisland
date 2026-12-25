package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sa4 implements a94 {
    public final /* synthetic */ va4 a;

    public sa4(va4 va4Var) {
        this.a = va4Var;
    }

    @Override // defpackage.a94
    public final int a() {
        va4 va4Var = this.a;
        return (int) (va4Var.g().v == vd5.U ? va4Var.g().n & 4294967295L : va4Var.g().n >> 32);
    }

    @Override // defpackage.a94
    public final float b() {
        va4 va4Var = this.a;
        return (((gi5) va4Var.c.f).a() * 500) + ((gi5) va4Var.c.g).a();
    }

    @Override // defpackage.a94
    public final Object c(int i, e10 e10Var) {
        e26 e26Var = va4.x;
        va4 va4Var = this.a;
        va4Var.getClass();
        Object objD = va4Var.d(vy4.U, new yk3(va4Var, i, null, 3), e10Var);
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        if (objD != hr1Var) {
            objD = mm7Var;
        }
        return objD == hr1Var ? objD : mm7Var;
    }

    @Override // defpackage.a94
    public final ve1 d() {
        return new ve1(-1, -1);
    }

    @Override // defpackage.a94
    public final int e() {
        va4 va4Var = this.a;
        return va4Var.g().q + va4Var.g().r;
    }

    @Override // defpackage.a94
    public final float f() {
        va4 va4Var = this.a;
        int iA = ((gi5) va4Var.c.f).a();
        int iA2 = ((gi5) va4Var.c.g).a();
        return va4Var.c() ? (iA * 500) + iA2 + 100.0f : (iA * 500) + iA2;
    }
}
