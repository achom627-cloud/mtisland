package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gs4 {
    public final ed0 a;
    public final ap1 b;
    public final ap1 c;
    public final vr4 d;
    public final o9 e;
    public final o9 f;
    public final int g;
    public final float h;
    public final float i;
    public final float j;

    public gs4(ed0 ed0Var, ap1 ap1Var, ap1 ap1Var2, vr4 vr4Var, o9 o9Var, o9 o9Var2, int i) {
        ap1Var.getClass();
        ap1Var2.getClass();
        vr4Var.getClass();
        o9Var.getClass();
        o9Var2.getClass();
        this.a = ed0Var;
        this.b = ap1Var;
        this.c = ap1Var2;
        this.d = vr4Var;
        this.e = o9Var;
        this.f = o9Var2;
        this.g = i;
        long j = ap1Var2.a;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & j));
        float f = gn1.a;
        float f2 = fIntBitsToFloat * 0.68666667f;
        this.h = f2;
        this.i = ap1Var.c ? Float.intBitsToFloat((int) (ap1Var.a >> 32)) : f2;
        this.j = ap1Var2.c ? Float.intBitsToFloat((int) (j >> 32)) : f2;
    }

    public static float a(float f, float f2, o9 o9Var, float f3) {
        if (oz3.d(o9Var, ro3.Y)) {
            return f3;
        }
        return oz3.d(o9Var, ro3.a0) ? (f - f2) - f3 : (f - f2) / 2.0f;
    }

    public final float b(float f, float f2) {
        if (this.a.Q || f2 <= 0.0f) {
            return 1.0f;
        }
        return 1.0f - ((float) Math.pow(1.0f - xu9.b(f / f2, 0.0f, 1.0f), 1.25d));
    }

    public final int c() {
        if (this.a.O != g70.U) {
            return this.g;
        }
        return 0;
    }

    public final float d(rs1 rs1Var) {
        rs1Var.getClass();
        ed0 ed0Var = this.a;
        boolean zW = ed0Var.w();
        ap1 ap1Var = this.b;
        if (zW) {
            return j(rs1Var, f(rs1Var), Float.intBitsToFloat((int) (ap1Var.a & 4294967295L)), ed0Var.c.A != os4.W);
        }
        float fE = e(rs1Var);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ap1Var.a >> 32));
        o9 o9Var = this.e;
        float f = ap1Var.d;
        float f2 = this.i;
        float fA = a(fIntBitsToFloat, f2, o9Var, f) + fE + f2;
        return b(fA - rs1Var.a, fA - ed0Var.m.e);
    }

    public final int e(rs1 rs1Var) {
        rs1Var.getClass();
        ed0 ed0Var = this.a;
        boolean z = ed0Var.Q;
        ap1 ap1Var = this.b;
        if (z || this.d != vr4.U) {
            return (int) (ap1Var.b >> 32);
        }
        int i = ln4.i(ed0Var.g.e);
        int i2 = (int) rs1Var.a;
        int iC = ((int) (ap1Var.b >> 32)) - c();
        if (i2 < iC) {
            i2 = iC;
        }
        int i3 = i - ln4.i(Float.intBitsToFloat((int) (ap1Var.a >> 32)));
        return i2 > i3 ? i3 : i2;
    }

    public final int f(rs1 rs1Var) {
        rs1Var.getClass();
        ed0 ed0Var = this.a;
        boolean zW = ed0Var.w();
        ap1 ap1Var = this.b;
        return (!zW || ed0Var.Q || ed0Var.c.A == os4.W) ? (int) (ap1Var.b & 4294967295L) : xu9.c((int) rs1Var.b, ((int) (ap1Var.b & 4294967295L)) - c(), (int) (ap1Var.b & 4294967295L));
    }

    public final float g(rs1 rs1Var) {
        rs1Var.getClass();
        ed0 ed0Var = this.a;
        boolean zW = ed0Var.w();
        ap1 ap1Var = this.c;
        if (zW) {
            return j(rs1Var, i(rs1Var), Float.intBitsToFloat((int) (ap1Var.a & 4294967295L)), ed0Var.c.A == os4.V);
        }
        float fA = a(Float.intBitsToFloat((int) (ap1Var.a >> 32)), this.j, this.f, ap1Var.d) + h(rs1Var);
        bn0 bn0Var = ed0Var.m;
        return b((rs1Var.a + rs1Var.c) - fA, (bn0Var.e + bn0Var.i) - fA);
    }

    public final int h(rs1 rs1Var) {
        rs1Var.getClass();
        ed0 ed0Var = this.a;
        boolean z = ed0Var.Q;
        ap1 ap1Var = this.c;
        if (z || this.d != vr4.U) {
            return (int) (ap1Var.b >> 32);
        }
        bn0 bn0Var = ed0Var.g;
        int i = ln4.i(bn0Var.e + bn0Var.i);
        int iIntBitsToFloat = (int) ((rs1Var.a + rs1Var.c) - Float.intBitsToFloat((int) (ap1Var.a >> 32)));
        int iC = c() + ((int) (ap1Var.b >> 32));
        if (iIntBitsToFloat > iC) {
            iIntBitsToFloat = iC;
        }
        return iIntBitsToFloat < i ? i : iIntBitsToFloat;
    }

    public final int i(rs1 rs1Var) {
        rs1Var.getClass();
        ed0 ed0Var = this.a;
        boolean zW = ed0Var.w();
        ap1 ap1Var = this.c;
        if (!zW || ed0Var.Q || ed0Var.c.A == os4.V) {
            return (int) (ap1Var.b & 4294967295L);
        }
        int iIntBitsToFloat = (int) ((rs1Var.b + rs1Var.d) - Float.intBitsToFloat((int) (ap1Var.a & 4294967295L)));
        int i = (int) (ap1Var.b & 4294967295L);
        return xu9.c(iIntBitsToFloat, i, c() + i);
    }

    public final float j(rs1 rs1Var, int i, float f, boolean z) {
        float f2 = this.h;
        if (z) {
            float f3 = i;
            float f4 = ((f + f2) / 2.0f) + f3;
            return b(f4 - rs1Var.b, f4 - f3);
        }
        float f5 = i;
        float fX = uq1.x(f, f2, 2.0f, f5);
        return b((rs1Var.b + rs1Var.d) - fX, (f5 + f) - fX);
    }
}
