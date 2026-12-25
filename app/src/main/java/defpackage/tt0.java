package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tt0 {
    public static final ns1 a = new ns1(0.3f, 0.0f, 0.8f, 0.15f);
    public static final ns1 b = new ns1(0.2f, 0.0f, 0.0f, 1.0f);

    public static final lu4 a(lu4 lu4Var, x83 x83Var, t13 t13Var, boolean z, ra3 ra3Var, int i, int i2) {
        lu4Var.getClass();
        x83Var.getClass();
        t13Var.getClass();
        long j = ((hn4) ra3Var.j(jn4.a)).a.a;
        boolean z2 = (i2 & 8) != 0 ? ((ed0) ra3Var.j(xq7.c)).Q : z;
        oy4 oy4VarN = a5a.n(new ef1(j), ra3Var);
        Object objO = ra3Var.O();
        boolean z3 = true;
        Object obj = wk1.a;
        if (objO == obj) {
            objO = a5a.k(new ef1(vz0.e(j, true).a));
            ra3Var.k0(objO);
        }
        oy4 oy4Var = (oy4) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == obj) {
            objO2 = pk4.a(0.0f);
            ra3Var.k0(objO2);
        }
        lj ljVar = (lj) objO2;
        Boolean boolValueOf = Boolean.valueOf(z2);
        boolean zH = ((((i & 896) ^ 384) > 256 && ra3Var.h(t13Var)) || (i & 384) == 256) | ra3Var.h(ljVar) | ra3Var.f(oy4VarN) | ((((57344 & i) ^ 24576) > 16384 && ra3Var.g(z2)) || (i & 24576) == 16384);
        Object objO3 = ra3Var.O();
        if (zH || objO3 == obj) {
            Object enVar = new en(t13Var, ljVar, z2, oy4VarN, oy4Var, (rp1) null);
            ra3Var.k0(enVar);
            objO3 = enVar;
        }
        f79.d(t13Var, boolValueOf, (n93) objO3, ra3Var);
        boolean zH2 = ra3Var.h(ljVar) | ((((i & 112) ^ 48) > 32 && ra3Var.f(x83Var)) || (i & 48) == 32);
        if ((((458752 & i) ^ 196608) <= 131072 || !ra3Var.c(4.0f)) && (i & 196608) != 131072) {
            z3 = false;
        }
        boolean z4 = zH2 | z3;
        Object objO4 = ra3Var.O();
        if (z4 || objO4 == obj) {
            objO4 = new ni(7, ljVar, x83Var, oy4Var);
            ra3Var.k0(objO4);
        }
        return d79.b(lu4Var, (z83) objO4);
    }
}
