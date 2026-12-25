package defpackage;

import android.graphics.RuntimeShader;
import android.os.Build;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jt2 {
    public static final String a = (String) ok7.f.getValue();

    public static final void a(boolean z, long j, lu4 lu4Var, ra3 ra3Var, int i) {
        int i2;
        m16 m16VarT;
        it2 it2Var;
        lu4Var = lu4Var;
        ra3Var.c0(1108311339);
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.c(16.0f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.c(4.0f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.c(1.6f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.e(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (74899 & i3) != 74898)) {
            if (Build.VERSION.SDK_INT < 33) {
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                } else {
                    it2Var = new it2(z, j, lu4Var, i, 1);
                }
            } else {
                Object objO = ra3Var.O();
                Object obj = wk1.a;
                if (objO == obj) {
                    vl2.g();
                    objO = vl2.b(a);
                    ra3Var.k0(objO);
                }
                RuntimeShader runtimeShaderA = vl2.a(objO);
                boolean z2 = (i3 & 896) == 256;
                Object objO2 = ra3Var.O();
                if (z2 || objO2 == obj) {
                    objO2 = Float.valueOf(xu9.b(0.16666667f, 0.015f, 0.25f));
                    ra3Var.k0(objO2);
                }
                float fFloatValue = ((Number) objO2).floatValue();
                boolean z3 = (i3 & 112) == 32;
                Object objO3 = ra3Var.O();
                if (z3 || objO3 == obj) {
                    objO3 = Float.valueOf(xu9.b(0.6666667f, 0.05f, 0.37f));
                    ra3Var.k0(objO3);
                }
                float fFloatValue2 = ((Number) objO3).floatValue();
                qz6 qz6VarB = wj.b(z ? 1.0f : 0.0f, u2a.f(700, 0, nm2.a, 2), "equalizer_play_amount", ra3Var, 3072, 20);
                Object objO4 = ra3Var.O();
                if (objO4 == obj) {
                    objO4 = j33.g(0.0f, ra3Var);
                }
                fi5 fi5Var = (fi5) objO4;
                Object objN = a5a.n(Float.valueOf(1.6f), ra3Var);
                boolean zF = ra3Var.f(qz6VarB) | ra3Var.f(objN);
                Object objO5 = ra3Var.O();
                if (zF || objO5 == obj) {
                    objO5 = new hf(objN, qz6VarB, fi5Var, (rp1) null, 9);
                    fi5Var = fi5Var;
                    ra3Var.k0(objO5);
                }
                f79.c((n93) objO5, ra3Var, mm7.a);
                boolean zH = ra3Var.h(runtimeShaderA) | ((57344 & i3) == 16384) | ra3Var.c(fFloatValue) | ra3Var.c(fFloatValue2) | ra3Var.f(qz6VarB);
                Object objO6 = ra3Var.O();
                if (zH || objO6 == obj) {
                    Object ht2Var = new ht2(runtimeShaderA, j, fFloatValue, fFloatValue2, fi5Var, qz6VarB);
                    ra3Var.k0(ht2Var);
                    objO6 = ht2Var;
                }
                naa.a(lu4Var, (z83) objO6, ra3Var, (i3 >> 15) & 14);
            }
            m16VarT.d = it2Var;
        }
        ra3Var.U();
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            it2Var = new it2(z, j, lu4Var, i, 0);
            m16VarT.d = it2Var;
        }
    }
}
