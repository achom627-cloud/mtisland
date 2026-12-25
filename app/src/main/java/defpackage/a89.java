package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a89 {
    public static final void a(Object obj, lu4 lu4Var, int i, ij1 ij1Var, ra3 ra3Var, int i2) {
        int i3;
        ra3Var.c0(-193674168);
        int i4 = 4;
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? ra3Var.f(obj) : ra3Var.h(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.d(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        int i5 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = (i3 & 896) == 256;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new kc(i, i4);
                ra3Var.k0(objO);
            }
            ln4.b(obj, lu4Var, (z83) objO, null, "animated_content", null, i29.c(848198807, new eu1(i3, i5, ij1Var), ra3Var), ra3Var, 1597440 | (i3 & 8) | (i3 & 14) | (i3 & 112), 40);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ui(obj, lu4Var, i, ij1Var, i2);
        }
    }

    public static long b(long j, j74 j74Var) {
        j74 j74Var2 = j74.U;
        return jn1.a(j74Var == j74Var2 ? in1.j(j) : in1.i(j), j74Var == j74Var2 ? in1.h(j) : in1.g(j), j74Var == j74Var2 ? in1.i(j) : in1.j(j), j74Var == j74Var2 ? in1.g(j) : in1.h(j));
    }

    public static long c(int i, long j) {
        return jn1.a(0, in1.h(j), (i & 4) != 0 ? in1.i(j) : 0, in1.g(j));
    }

    public static final lu4 d(lu4 lu4Var, r43 r43Var) {
        return lu4Var.c(new s43(r43Var));
    }

    public static final long e(long j) {
        return jn1.a(in1.j(j), in1.h(j), in1.i(j), in1.g(j));
    }

    public static boolean f(String str) {
        return str == null || str.isEmpty();
    }
}
