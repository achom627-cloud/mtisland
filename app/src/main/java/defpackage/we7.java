package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class we7 extends ku4 implements m64 {
    public nx4 i0;
    public boolean j0;
    public d03 k0;
    public boolean l0;
    public lj m0;
    public lj n0;
    public float o0;
    public float p0;

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.ku4
    public final void P0() {
        t7a.e(L0(), null, null, new yk3(this, null, 25), 3);
    }

    @Override // defpackage.ku4
    public final void R0() {
        this.m0 = null;
        this.n0 = null;
        this.p0 = Float.NaN;
        this.o0 = Float.NaN;
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        float f;
        int i = 0;
        int i2 = 1;
        boolean z = (nn4Var.g(in1.h(j)) == 0 || nn4Var.c0(in1.g(j)) == 0) ? false : true;
        if (this.l0) {
            f = 28.0f;
        } else {
            f = (z || this.j0) ? 24.0f : 16.0f;
        }
        float fC = vn4Var.C(f);
        lj ljVar = this.n0;
        int iFloatValue = (int) (ljVar != null ? ((Number) ljVar.e()).floatValue() : fC);
        if (!((iFloatValue >= 0) & (iFloatValue >= 0))) {
            xv3.a("width and height must be >= 0");
        }
        tl5 tl5VarE = nn4Var.e(jn1.h(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        float fC2 = vn4Var.C((32.0f - vn4Var.F0(fC)) / 2.0f);
        float fC3 = vn4Var.C(24.0f);
        boolean z2 = this.l0;
        if (z2 && this.j0) {
            fC2 = fC3 - vn4Var.C(2.0f);
        } else if (z2 && !this.j0) {
            fC2 = vn4Var.C(2.0f);
        } else if (this.j0) {
            fC2 = fC3;
        }
        lj ljVar2 = this.n0;
        rp1 rp1Var = null;
        Float f2 = ljVar2 != null ? (Float) ljVar2.e.getValue() : null;
        if (f2 == null || f2.floatValue() != fC) {
            t7a.e(L0(), null, null, new ve7(this, fC, rp1Var, i), 3);
        }
        lj ljVar3 = this.m0;
        Float f3 = ljVar3 != null ? (Float) ljVar3.e.getValue() : null;
        if (f3 == null || f3.floatValue() != fC2) {
            t7a.e(L0(), null, null, new ve7(this, fC2, rp1Var, i2), 3);
        }
        if (Float.isNaN(this.p0) && Float.isNaN(this.o0)) {
            this.p0 = fC;
            this.o0 = fC2;
        }
        return vn4Var.p0(iFloatValue, iFloatValue, lr2.U, new sd(tl5VarE, this, fC2, 5));
    }
}
