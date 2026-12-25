package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wj {
    public static final xy6 a = u2a.e(0.0f, 0.0f, null, 7);
    public static final xy6 b;
    public static final xy6 c;

    static {
        Map map = dv7.a;
        b = u2a.e(0.0f, 0.0f, new ch2(0.4f), 3);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        c = u2a.e(0.0f, 0.0f, 1, 3);
    }

    public static final qz6 a(float f, yl ylVar, String str, ra3 ra3Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            ylVar = b;
        }
        yl ylVar2 = ylVar;
        if ((i2 & 4) != 0) {
            str = "DpAnimation";
        }
        ch2 ch2Var = new ch2(f);
        int i3 = (i & 14) | ((i << 3) & 896);
        int i4 = i << 6;
        return d(ch2Var, hv9.c, ylVar2, null, str, ra3Var, i3 | (57344 & i4) | (i4 & 458752), 8);
    }

    public static final qz6 b(float f, yl ylVar, String str, ra3 ra3Var, int i, int i2) {
        int i3 = i2 & 2;
        xy6 xy6Var = a;
        if (i3 != 0) {
            ylVar = xy6Var;
        }
        if ((i2 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (ylVar == xy6Var) {
            ra3Var.a0(1144115775);
            boolean z = (((i & 896) ^ 384) > 256 && ra3Var.c(0.01f)) || (i & 384) == 256;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = u2a.e(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                ra3Var.k0(objO);
            }
            ylVar = (xy6) objO;
            ra3Var.p(false);
        } else {
            ra3Var.a0(1144225701);
            ra3Var.p(false);
        }
        yl ylVar2 = ylVar;
        int i4 = i << 3;
        return d(Float.valueOf(f), hv9.a, ylVar2, null, str2, ra3Var, (i & 14) | (57344 & i4) | (i4 & 458752), 0);
    }

    public static final qz6 c(int i, lj7 lj7Var, ra3 ra3Var, int i2) {
        yl ylVar = lj7Var;
        if ((i2 & 2) != 0) {
            ylVar = c;
        }
        return d(Integer.valueOf(i), hv9.b, ylVar, null, "IntAnimation", ra3Var, 0, 8);
    }

    public static final qz6 d(Object obj, oj7 oj7Var, yl ylVar, Float f, String str, ra3 ra3Var, int i, int i2) {
        yl xy6Var = ylVar;
        Float f2 = (i2 & 8) != 0 ? null : f;
        Object objO = ra3Var.O();
        Object obj2 = wk1.a;
        if (objO == obj2) {
            objO = a5a.k(null);
            ra3Var.k0(objO);
        }
        oy4 oy4Var = (oy4) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == obj2) {
            objO2 = new lj(obj, oj7Var, f2);
            ra3Var.k0(objO2);
        }
        lj ljVar = (lj) objO2;
        Object objN = a5a.n(null, ra3Var);
        if (f2 != null && (xy6Var instanceof xy6)) {
            xy6 xy6Var2 = (xy6) xy6Var;
            if (!oz3.d(xy6Var2.c, f2)) {
                xy6Var = new xy6(xy6Var2.a, xy6Var2.b, f2);
            }
        }
        Object objN2 = a5a.n(xy6Var, ra3Var);
        Object objO3 = ra3Var.O();
        if (objO3 == obj2) {
            objO3 = d58.a(-1, null, null, 6);
            ra3Var.k0(objO3);
        }
        Object obj3 = (q81) objO3;
        boolean zH = ra3Var.h(obj3) | ((((i & 14) ^ 6) > 4 && ra3Var.h(obj)) || (i & 6) == 4);
        Object objO4 = ra3Var.O();
        if (zH || objO4 == obj2) {
            objO4 = new p3(7, obj3, obj);
            ra3Var.k0(objO4);
        }
        f79.g((x83) objO4, ra3Var);
        boolean zH2 = ra3Var.h(obj3) | ra3Var.h(ljVar) | ra3Var.f(objN2) | ra3Var.f(objN);
        Object objO5 = ra3Var.O();
        if (zH2 || objO5 == obj2) {
            Object vjVar = new vj(obj3, ljVar, objN2, objN, null, 0);
            ra3Var.k0(vjVar);
            objO5 = vjVar;
        }
        f79.c((n93) objO5, ra3Var, obj3);
        qz6 qz6Var = (qz6) oy4Var.getValue();
        return qz6Var == null ? ljVar.c : qz6Var;
    }
}
