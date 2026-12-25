package defpackage;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pu6 implements z83 {
    public final /* synthetic */ boolean U;
    public final /* synthetic */ be1 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ z83 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ x83 b0;

    public pu6(boolean z, be1 be1Var, int i, boolean z2, z83 z83Var, boolean z3, float f, x83 x83Var) {
        this.U = z;
        this.V = be1Var;
        this.W = i;
        this.X = z2;
        this.Y = z83Var;
        this.Z = z3;
        this.a0 = f;
        this.b0 = x83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        KeyEvent keyEvent = ((x34) obj).a;
        be1 be1Var = this.V;
        float f = be1Var.a;
        float f2 = be1Var.b;
        if (!this.U) {
            return Boolean.FALSE;
        }
        int iD = e7a.d(keyEvent);
        boolean z = this.Z;
        if (iD != 2) {
            if (iD != 1) {
                return Boolean.FALSE;
            }
            x83 x83Var = this.b0;
            if (z) {
                long jA = k7a.a(keyEvent.getKeyCode());
                if (!v34.a(jA, v34.d) && !v34.a(jA, v34.F) && !v34.a(jA, v34.e) && !v34.a(jA, v34.G) && !v34.a(jA, v34.v) && !v34.a(jA, v34.J) && !v34.a(jA, v34.w) && !v34.a(jA, v34.K) && !v34.a(jA, v34.C) && !v34.a(jA, v34.L) && !v34.a(jA, v34.D) && !v34.a(jA, v34.M)) {
                    return Boolean.FALSE;
                }
                if (x83Var != null) {
                    x83Var.c();
                }
                return Boolean.TRUE;
            }
            long jA2 = k7a.a(keyEvent.getKeyCode());
            if (!v34.a(jA2, v34.g) && !v34.a(jA2, v34.I) && !v34.a(jA2, v34.f) && !v34.a(jA2, v34.H) && !v34.a(jA2, v34.v) && !v34.a(jA2, v34.J) && !v34.a(jA2, v34.w) && !v34.a(jA2, v34.K) && !v34.a(jA2, v34.C) && !v34.a(jA2, v34.L) && !v34.a(jA2, v34.D) && !v34.a(jA2, v34.M)) {
                return Boolean.FALSE;
            }
            if (x83Var != null) {
                x83Var.c();
            }
            return Boolean.TRUE;
        }
        float fAbs = Math.abs(f2 - f);
        int i = this.W;
        int i2 = i > 0 ? i + 1 : 100;
        float f3 = fAbs / i2;
        int i3 = this.X ? -1 : 1;
        boolean zA = v34.a(k7a.a(keyEvent.getKeyCode()), v34.v);
        z83 z83Var = this.Y;
        if (zA || v34.a(k7a.a(keyEvent.getKeyCode()), v34.J)) {
            z83Var.n(Float.valueOf(f));
            return Boolean.TRUE;
        }
        if (v34.a(k7a.a(keyEvent.getKeyCode()), v34.w) || v34.a(k7a.a(keyEvent.getKeyCode()), v34.K)) {
            z83Var.n(Float.valueOf(f2));
            return Boolean.TRUE;
        }
        float f4 = this.a0;
        if (z) {
            long jA3 = k7a.a(keyEvent.getKeyCode());
            if (v34.a(jA3, v34.d) || v34.a(jA3, v34.F)) {
                z83Var.n(xu9.f(Float.valueOf(f4 - (i3 * f3)), be1Var));
                return Boolean.TRUE;
            }
            if (v34.a(jA3, v34.e) || v34.a(jA3, v34.G)) {
                z83Var.n(xu9.f(Float.valueOf((i3 * f3) + f4), be1Var));
                return Boolean.TRUE;
            }
            if (v34.a(jA3, v34.C) || v34.a(jA3, v34.L)) {
                z83Var.n(xu9.f(Float.valueOf(f4 - ((xu9.c(i2 / 10, 1, 10) * i3) * f3)), be1Var));
                return Boolean.TRUE;
            }
            if (!v34.a(jA3, v34.D) && !v34.a(jA3, v34.M)) {
                return Boolean.FALSE;
            }
            z83Var.n(xu9.f(Float.valueOf((xu9.c(i2 / 10, 1, 10) * i3 * f3) + f4), be1Var));
            return Boolean.TRUE;
        }
        long jA4 = k7a.a(keyEvent.getKeyCode());
        if (v34.a(jA4, v34.g) || v34.a(jA4, v34.I)) {
            z83Var.n(xu9.f(Float.valueOf((i3 * f3) + f4), be1Var));
            return Boolean.TRUE;
        }
        if (v34.a(jA4, v34.f) || v34.a(jA4, v34.H)) {
            z83Var.n(xu9.f(Float.valueOf(f4 - (i3 * f3)), be1Var));
            return Boolean.TRUE;
        }
        if (v34.a(jA4, v34.C) || v34.a(jA4, v34.L)) {
            z83Var.n(xu9.f(Float.valueOf((xu9.c(i2 / 10, 1, 10) * f3) + f4), be1Var));
            return Boolean.TRUE;
        }
        if (!v34.a(jA4, v34.D) && !v34.a(jA4, v34.M)) {
            return Boolean.FALSE;
        }
        z83Var.n(xu9.f(Float.valueOf(f4 - (xu9.c(i2 / 10, 1, 10) * f3)), be1Var));
        return Boolean.TRUE;
    }
}
