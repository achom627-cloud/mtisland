package defpackage;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vw7 implements z83 {
    public final /* synthetic */ boolean U;
    public final /* synthetic */ z83 V;
    public final /* synthetic */ be1 W;
    public final /* synthetic */ int X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ x83 a0;

    public vw7(boolean z, z83 z83Var, be1 be1Var, int i, boolean z2, float f, x83 x83Var) {
        this.U = z;
        this.V = z83Var;
        this.W = be1Var;
        this.X = i;
        this.Y = z2;
        this.Z = f;
        this.a0 = x83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        KeyEvent keyEvent = ((x34) obj).a;
        keyEvent.getClass();
        if (!this.U) {
            return Boolean.FALSE;
        }
        z83 z83Var = this.V;
        if (z83Var == null) {
            return Boolean.FALSE;
        }
        int iD = e7a.d(keyEvent);
        boolean z = false;
        if (iD == 2) {
            be1 be1Var = this.W;
            float fAbs = Math.abs(be1Var.b - be1Var.a);
            int i = this.X;
            float f = fAbs / (i > 0 ? i + 1 : 100);
            int i2 = this.Y ? -1 : 1;
            long jA = k7a.a(keyEvent.getKeyCode());
            boolean zA = v34.a(jA, v34.d);
            float f2 = this.Z;
            if (zA) {
                z83Var.n(xu9.f(Float.valueOf((i2 * f) + f2), be1Var));
            } else if (v34.a(jA, v34.e)) {
                z83Var.n(xu9.f(Float.valueOf(f2 - (i2 * f)), be1Var));
            } else if (v34.a(jA, v34.g)) {
                z83Var.n(xu9.f(Float.valueOf((i2 * f) + f2), be1Var));
            } else if (v34.a(jA, v34.f)) {
                z83Var.n(xu9.f(Float.valueOf(f2 - (i2 * f)), be1Var));
            }
            z = true;
        } else if (iD == 1) {
            x83 x83Var = this.a0;
            if (x83Var != null) {
                x83Var.c();
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
