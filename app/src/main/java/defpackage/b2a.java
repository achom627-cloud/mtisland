package defpackage;

import android.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b2a {
    public static final /* synthetic */ int a = 0;

    public static final ku5 a(String str) {
        hu5 hu5Var = hu5.j;
        if (r27.G(str)) {
            ev2.o("Blank serial names are prohibited");
            return null;
        }
        Object it = ((y51) lu5.a.values()).iterator();
        while (((il4) it).hasNext()) {
            p34 p34Var = (p34) ((gl4) it).next();
            if (str.equals(p34Var.c().b())) {
                StringBuilder sbN = uq1.n("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbN.append(m26.a(p34Var.getClass()).d());
                sbN.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                ev2.o(s27.g(sbN.toString()));
                return null;
            }
        }
        return new ku5(str, hu5Var);
    }

    public static final void b(i2 i2Var, sk6 sk6Var) {
        nk6 nk6Var = sk6Var.d;
        hy4 hy4Var = nk6Var.U;
        Object objG = nk6Var.U.g(wk6.z);
        if (objG == null) {
            objG = null;
        }
        y76 y76Var = (y76) objG;
        if (c2a.a(sk6Var)) {
            if (y76Var != null && y76Var.a == 8) {
                return;
            }
            Object objG2 = hy4Var.g(mk6.y);
            if (objG2 == null) {
                objG2 = null;
            }
            l1 l1Var = (l1) objG2;
            if (l1Var != null) {
                i2Var.a(new e2(l1Var.a, R.id.accessibilityActionPageUp));
            }
            Object objG3 = hy4Var.g(mk6.A);
            if (objG3 == null) {
                objG3 = null;
            }
            l1 l1Var2 = (l1) objG3;
            if (l1Var2 != null) {
                i2Var.a(new e2(l1Var2.a, R.id.accessibilityActionPageDown));
            }
            Object objG4 = hy4Var.g(mk6.z);
            if (objG4 == null) {
                objG4 = null;
            }
            l1 l1Var3 = (l1) objG4;
            if (l1Var3 != null) {
                i2Var.a(new e2(l1Var3.a, R.id.accessibilityActionPageLeft));
            }
            Object objG5 = hy4Var.g(mk6.B);
            l1 l1Var4 = (l1) (objG5 != null ? objG5 : null);
            if (l1Var4 != null) {
                i2Var.a(new e2(l1Var4.a, R.id.accessibilityActionPageRight));
            }
        }
    }

    public static final tl6 c(String str, c2a c2aVar, rl6[] rl6VarArr, z83 z83Var) {
        if (r27.G(str)) {
            ev2.o("Blank serial names are prohibited");
            return null;
        }
        if (c2aVar.equals(c37.b)) {
            ev2.o("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        qb1 qb1Var = new qb1(str);
        z83Var.n(qb1Var);
        return new tl6(str, c2aVar, qb1Var.b.size(), bt.I(rl6VarArr), qb1Var);
    }

    public static tl6 d(String str, c2a c2aVar, rl6[] rl6VarArr) {
        if (r27.G(str)) {
            ev2.o("Blank serial names are prohibited");
            return null;
        }
        if (c2aVar.equals(c37.b)) {
            ev2.o("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        qb1 qb1Var = new qb1(str);
        return new tl6(str, c2aVar, qb1Var.b.size(), bt.I(rl6VarArr), qb1Var);
    }
}
