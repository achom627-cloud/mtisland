package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bg5 implements m80 {
    public final ug5 b;
    public final m80 c;
    public final d64 d;

    public bg5(ug5 ug5Var, m80 m80Var, d64 d64Var) {
        this.b = ug5Var;
        this.c = m80Var;
        this.d = d64Var;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    @Override // defpackage.m80
    public final float a(float f, float f2, float f3) {
        int iO;
        int iO2;
        int iO3;
        float fA = this.c.a(f, f2, f3);
        boolean z = false;
        if (f <= 0.0f) {
            float f4 = f + f2;
            Map map = dv7.a;
            if (f4 <= 1.0f) {
                z = true;
            }
        } else if (f + f2 > f3) {
            z = true;
        }
        float fAbs = Math.abs(fA);
        d64 d64Var = d64.V;
        vd5 vd5Var = vd5.V;
        d64 d64Var2 = this.d;
        ug5 ug5Var = this.b;
        if (fAbs != 0.0f && z) {
            if (d64Var2 == d64Var && ug5Var.l().e == vd5Var) {
                iO3 = ug5Var.o() + (-ug5Var.f);
            } else {
                iO3 = ug5Var.f;
            }
            float fO = iO3 * (-1.0f);
            while (fA > 0.0f && fO < fA) {
                fO += ug5Var.o();
            }
            while (fA < 0.0f && fO > fA) {
                fO -= ug5Var.o();
            }
            return fO;
        }
        int i = ug5Var.f;
        ji5 ji5Var = ug5Var.E;
        if (Math.abs(i) < 1.0E-6d) {
            return 0.0f;
        }
        if (d64Var2 == d64Var && ug5Var.l().e == vd5Var) {
            iO = ug5Var.o() + (-ug5Var.f);
        } else {
            iO = ug5Var.f;
        }
        float f5 = iO * (-1.0f);
        if (d64Var2 == d64Var && ug5Var.l().e == vd5Var) {
            if (!((Boolean) ji5Var.getValue()).booleanValue()) {
                iO2 = ug5Var.o();
                f5 += iO2;
            }
        } else if (((Boolean) ji5Var.getValue()).booleanValue()) {
            iO2 = ug5Var.o();
            f5 += iO2;
        }
        return xu9.b(f5, -f3, f3);
    }
}
