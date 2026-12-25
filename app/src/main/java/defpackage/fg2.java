package defpackage;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fg2 implements jr7 {
    public static final fg2 U = new fg2();
    public static final ds1 V = ds1.R("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // defpackage.jr7
    public final Object n(u24 u24Var, float f) {
        u24Var.h();
        String strG = null;
        float fE = 0.0f;
        float fE2 = 0.0f;
        float fE3 = 0.0f;
        float fE4 = 0.0f;
        int iF = 0;
        int iA = 0;
        int iA2 = 0;
        boolean z = true;
        int i = 3;
        String strG2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (u24Var.y()) {
            switch (u24Var.R(V)) {
                case 0:
                    strG = u24Var.G();
                    break;
                case 1:
                    strG2 = u24Var.G();
                    break;
                case 2:
                    fE = (float) u24Var.E();
                    break;
                case 3:
                    int iF2 = u24Var.F();
                    i = (iF2 <= 2 && iF2 >= 0) ? uq1.E(3)[iF2] : 3;
                    break;
                case 4:
                    iF = u24Var.F();
                    break;
                case 5:
                    fE2 = (float) u24Var.E();
                    break;
                case 6:
                    fE3 = (float) u24Var.E();
                    break;
                case 7:
                    iA = a34.a(u24Var);
                    break;
                case 8:
                    iA2 = a34.a(u24Var);
                    break;
                case 9:
                    fE4 = (float) u24Var.E();
                    break;
                case 10:
                    z = u24Var.z();
                    break;
                case 11:
                    u24Var.g();
                    pointF = new PointF(((float) u24Var.E()) * f, ((float) u24Var.E()) * f);
                    u24Var.m();
                    break;
                case 12:
                    u24Var.g();
                    pointF = pointF;
                    pointF2 = new PointF(((float) u24Var.E()) * f, ((float) u24Var.E()) * f);
                    u24Var.m();
                    break;
                default:
                    u24Var.T();
                    u24Var.U();
                    break;
            }
        }
        u24Var.r();
        eg2 eg2Var = new eg2();
        eg2Var.a = strG;
        eg2Var.b = strG2;
        eg2Var.c = fE;
        eg2Var.d = i;
        eg2Var.e = iF;
        eg2Var.f = fE2;
        eg2Var.g = fE3;
        eg2Var.h = iA;
        eg2Var.i = iA2;
        eg2Var.j = fE4;
        eg2Var.k = z;
        eg2Var.l = pointF;
        eg2Var.m = pointF2;
        return eg2Var;
    }
}
