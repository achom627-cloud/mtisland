package defpackage;

import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bn4 extends lz9 {
    public final int a;

    public bn4(int i) {
        this.a = i;
    }

    @Override // defpackage.lz9
    public final float c(Object obj) {
        float[] fArr = ((cn4) obj).t0;
        if (fArr != null) {
            return fArr[this.a];
        }
        return 0.0f;
    }

    @Override // defpackage.lz9
    public final void e(cn4 cn4Var, float f) {
        float fA;
        float[] fArr = cn4Var.t0;
        if (fArr != null) {
            int i = this.a;
            if (fArr[i] != f) {
                fArr[i] = f;
                tq1 tq1Var = cn4Var.v0;
                if (tq1Var != null) {
                    ro6 ro6Var = cn4Var.l0;
                    if (fArr != null) {
                        fA = (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
                    } else {
                        RectF rectFD = cn4Var.d();
                        po6 po6VarC = cn4Var.V.a.c();
                        ro6Var.getClass();
                        fA = (((cn4Var.V.a.c().h.a(rectFD) + po6VarC.e.a(rectFD)) - cn4Var.V.a.c().g.a(rectFD)) - cn4Var.V.a.c().f.a(rectFD)) / 2.0f;
                    }
                    om4 om4Var = (om4) tq1Var.V;
                    int i2 = (int) (fA * 0.11f);
                    if (om4Var.z0 != i2) {
                        om4Var.z0 = i2;
                        om4Var.s();
                        om4Var.invalidate();
                    }
                }
                cn4Var.invalidateSelf();
            }
        }
    }
}
