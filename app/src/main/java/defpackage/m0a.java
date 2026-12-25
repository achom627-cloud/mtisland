package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final void a(final int i, final int i2, lu4 lu4Var, final long j, ra3 ra3Var, int i3) {
        lu4 lu4Var2;
        ra3Var.c0(-1125962656);
        int i4 = i3 | (ra3Var.d(i) ? 4 : 2) | (ra3Var.d(i2) ? 32 : 16) | (ra3Var.e(j) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if (!ra3Var.R(i4 & 1, (74899 & i4) != 74898)) {
            lu4Var2 = lu4Var;
            ra3Var.U();
        } else {
            if (i <= 0 || i2 <= 0) {
                ev2.o("Failed requirement.");
                return;
            }
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            boolean z = false;
            final float fC = dc2Var.C(2.0f);
            final float fC2 = dc2Var.C(2.0f);
            final float fC3 = dc2Var.C(2.0f);
            boolean zC = ((i4 & 14) == 4) | ra3Var.c(fC2) | ra3Var.c(fC) | ((i4 & 112) == 32) | ra3Var.c(fC3);
            if ((i4 & 458752) == 131072) {
                z = true;
            }
            boolean z2 = zC | z;
            Object objO = ra3Var.O();
            if (z2 || objO == wk1.a) {
                z83 z83Var = new z83() { // from class: id6
                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        lj2 lj2Var = (lj2) obj;
                        lj2Var.getClass();
                        float f = fC;
                        float f2 = ((f / 2.0f) + fC2) * 2.0f;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - f2;
                        if (fIntBitsToFloat < 0.0f) {
                            fIntBitsToFloat = 0.0f;
                        }
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - f2;
                        float f3 = fIntBitsToFloat2 >= 0.0f ? fIntBitsToFloat2 : 0.0f;
                        float f4 = i;
                        float f5 = i2;
                        float fMin = Math.min(fIntBitsToFloat / f4, f3 / f5);
                        float f6 = f4 * fMin;
                        float f7 = f5 * fMin;
                        float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - f6) / 2.0f;
                        float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - f7) / 2.0f;
                        float fMin2 = Math.min(fC3, Math.min(f6 / 2.0f, f7 / 2.0f));
                        lj2.K(lj2Var, j, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L), (((long) Float.floatToRawIntBits(fMin2)) << 32) | (((long) Float.floatToRawIntBits(fMin2)) & 4294967295L), new a37(f, 0.0f, 0, 0, 30), 0.0f, 224);
                        return mm7.a;
                    }
                };
                ra3Var.k0(z83Var);
                objO = z83Var;
            }
            lu4Var2 = lu4Var;
            naa.a(lu4Var2, (z83) objO, ra3Var, 6);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new hn0(i, i2, lu4Var2, j, i3, 1);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Folder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(10.59f, 4.59f);
        bj5VarI.d(10.21f, 4.21f, 9.7f, 4.0f, 9.17f, 4.0f);
        bj5VarI.f(4.0f);
        bj5VarI.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5VarI.h(2.0f, 18.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(16.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.n(8.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.g(-8.0f);
        bj5VarI.i(-1.41f, -1.41f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
