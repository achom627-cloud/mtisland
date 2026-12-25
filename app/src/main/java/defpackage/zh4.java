package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zh4 implements qz6 {
    public final ji5 U;
    public final ji5 V;
    public final ji5 W;
    public final ji5 X;
    public final ji5 Y;
    public final ji5 Z;
    public final ji5 a0;
    public final mc2 b0;
    public final ji5 c0;
    public final ji5 d0;
    public final ji5 e0;
    public final ji5 f0;
    public final mc2 g0;
    public final az4 h0;

    public zh4() {
        Boolean bool = Boolean.FALSE;
        this.U = a5a.k(bool);
        this.V = a5a.k(1);
        this.W = a5a.k(1);
        this.X = a5a.k(bool);
        this.Y = a5a.k(null);
        this.Z = a5a.k(Float.valueOf(1.0f));
        this.a0 = a5a.k(bool);
        this.b0 = a5a.e(new xh4(this, 1));
        this.c0 = a5a.k(null);
        Float fValueOf = Float.valueOf(0.0f);
        this.d0 = a5a.k(fValueOf);
        this.e0 = a5a.k(fValueOf);
        this.f0 = a5a.k(Long.MIN_VALUE);
        this.g0 = a5a.e(new xh4(this, 0));
        a5a.e(new xh4(this, 2));
        this.h0 = new az4();
    }

    public static final boolean b(zh4 zh4Var, int i, long j) {
        ji4 ji4VarG = zh4Var.g();
        ji5 ji5Var = zh4Var.d0;
        mc2 mc2Var = zh4Var.b0;
        ji5 ji5Var2 = zh4Var.f0;
        if (ji4VarG == null) {
            return true;
        }
        long jLongValue = ((Number) ji5Var2.getValue()).longValue() == Long.MIN_VALUE ? 0L : j - ((Number) ji5Var2.getValue()).longValue();
        ji5Var2.setValue(Long.valueOf(j));
        ii4 ii4VarE = zh4Var.e();
        float fB = ii4VarE != null ? ii4VarE.b(ji4VarG) : 0.0f;
        ii4 ii4VarE2 = zh4Var.e();
        float fA = ii4VarE2 != null ? ii4VarE2.a(ji4VarG) : 1.0f;
        float fFloatValue = ((Number) mc2Var.getValue()).floatValue() * ((jLongValue / 1000000) / ji4VarG.b());
        float fFloatValue2 = ((Number) mc2Var.getValue()).floatValue() < 0.0f ? fB - (((Number) ji5Var.getValue()).floatValue() + fFloatValue) : (((Number) ji5Var.getValue()).floatValue() + fFloatValue) - fA;
        if (fB == fA) {
            zh4Var.m(fB);
            return false;
        }
        if (fFloatValue2 < 0.0f) {
            zh4Var.m(xu9.b(((Number) ji5Var.getValue()).floatValue(), fB, fA) + fFloatValue);
            return true;
        }
        float f = fA - fB;
        int i2 = (int) (fFloatValue2 / f);
        int i3 = i2 + 1;
        if (zh4Var.i() + i3 > i) {
            zh4Var.m(zh4Var.h());
            zh4Var.l(i);
            return false;
        }
        zh4Var.l(zh4Var.i() + i3);
        float f2 = fFloatValue2 - (i2 * f);
        zh4Var.m(((Number) mc2Var.getValue()).floatValue() < 0.0f ? fA - f2 : fB + f2);
        return true;
    }

    public static final void c(zh4 zh4Var, boolean z) {
        zh4Var.U.setValue(Boolean.valueOf(z));
    }

    public final ii4 e() {
        return (ii4) this.Y.getValue();
    }

    public final ji4 g() {
        return (ji4) this.c0.getValue();
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        return Float.valueOf(j());
    }

    public final float h() {
        return ((Number) this.g0.getValue()).floatValue();
    }

    public final int i() {
        return ((Number) this.V.getValue()).intValue();
    }

    public final float j() {
        return ((Number) this.e0.getValue()).floatValue();
    }

    public final float k() {
        return ((Number) this.Z.getValue()).floatValue();
    }

    public final void l(int i) {
        this.V.setValue(Integer.valueOf(i));
    }

    public final void m(float f) {
        ji4 ji4VarG;
        this.d0.setValue(Float.valueOf(f));
        if (((Boolean) this.a0.getValue()).booleanValue() && (ji4VarG = g()) != null) {
            f -= f % (1.0f / ji4VarG.n);
        }
        this.e0.setValue(Float.valueOf(f));
    }
}
