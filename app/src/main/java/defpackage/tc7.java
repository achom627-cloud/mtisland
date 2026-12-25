package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tc7 {
    public final sc7 a;
    public c64 b = null;
    public c64 c;

    public tc7(sc7 sc7Var, c64 c64Var) {
        this.a = sc7Var;
        this.c = c64Var;
    }

    public final long a(long j) {
        x16 x16VarQ;
        c64 c64Var = this.b;
        x16 x16Var = x16.e;
        if (c64Var != null) {
            if (c64Var.F()) {
                c64 c64Var2 = this.c;
                x16VarQ = c64Var2 != null ? c64Var2.Q(c64Var, true) : null;
            } else {
                x16VarQ = x16Var;
            }
            if (x16VarQ != null) {
                x16Var = x16VarQ;
            }
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = x16Var.a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = x16Var.c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = x16Var.b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            fIntBitsToFloat5 = x16Var.d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public final int b(long j, boolean z) {
        if (z) {
            j = a(j);
        }
        return this.a.b.g(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jD));
        sc7 sc7Var = this.a;
        int iE = sc7Var.b.e(fIntBitsToFloat);
        int i = (int) (jD >> 32);
        return Float.intBitsToFloat(i) >= sc7Var.e(iE) && Float.intBitsToFloat(i) <= sc7Var.f(iE);
    }

    public final long d(long j) {
        c64 c64Var;
        c64 c64Var2 = this.b;
        if (c64Var2 != null) {
            if (!c64Var2.F()) {
                c64Var2 = null;
            }
            if (c64Var2 != null && (c64Var = this.c) != null) {
                c64 c64Var3 = c64Var.F() ? c64Var : null;
                if (c64Var3 != null) {
                    return c64Var2.u(c64Var3, j);
                }
            }
        }
        return j;
    }

    public final long e(long j) {
        c64 c64Var;
        c64 c64Var2 = this.b;
        if (c64Var2 != null) {
            if (!c64Var2.F()) {
                c64Var2 = null;
            }
            if (c64Var2 != null && (c64Var = this.c) != null) {
                c64 c64Var3 = c64Var.F() ? c64Var : null;
                if (c64Var3 != null) {
                    return c64Var3.u(c64Var2, j);
                }
            }
        }
        return j;
    }
}
