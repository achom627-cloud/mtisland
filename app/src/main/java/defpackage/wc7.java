package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wc7 {
    public final m53 a;
    public final dc2 b;
    public final d64 c;
    public final uu4 d = new uu4(15);

    public wc7(m53 m53Var, dc2 dc2Var, d64 d64Var) {
        this.a = m53Var;
        this.b = dc2Var;
        this.c = d64Var;
    }

    public static sc7 a(wc7 wc7Var, String str, hd7 hd7Var, int i, long j, int i2) {
        boolean z = (i2 & 8) != 0;
        int i3 = (i2 & 16) != 0 ? Integer.MAX_VALUE : i;
        long jB = (i2 & 32) != 0 ? jn1.b(0, 0, 0, 0, 15) : j;
        d64 d64Var = wc7Var.c;
        dc2 dc2Var = wc7Var.b;
        m53 m53Var = wc7Var.a;
        wc7Var.getClass();
        return b(wc7Var, new nm(str), hd7Var, 1, z, i3, jB, d64Var, dc2Var, m53Var, 32);
    }

    public static sc7 b(wc7 wc7Var, nm nmVar, hd7 hd7Var, int i, boolean z, int i2, long j, d64 d64Var, dc2 dc2Var, m53 m53Var, int i3) {
        sc7 sc7Var;
        m53 m53Var2 = (i3 & 512) != 0 ? wc7Var.a : m53Var;
        uu4 uu4Var = wc7Var.d;
        kr2 kr2Var = kr2.U;
        m53 m53Var3 = m53Var2;
        rc7 rc7Var = new rc7(nmVar, hd7Var, kr2Var, i2, z, i, dc2Var, d64Var, m53Var3, j);
        sc7 sc7Var2 = null;
        if (uu4Var != null) {
            uc0 uc0Var = new uc0(rc7Var);
            ij4 ij4Var = (ij4) uu4Var.V;
            if (ij4Var != null) {
                sc7Var = (sc7) ij4Var.c(uc0Var);
            } else if (oz3.d((uc0) uu4Var.W, uc0Var)) {
                sc7Var = (sc7) uu4Var.X;
            }
            if (sc7Var != null && !sc7Var.b.a.c()) {
                sc7Var2 = sc7Var;
            }
        }
        if (sc7Var2 != null) {
            vv4 vv4Var = sc7Var2.b;
            return new sc7(rc7Var, vv4Var, jn1.d(j, (((long) ((int) Math.ceil(vv4Var.e))) & 4294967295L) | (((long) ((int) Math.ceil(vv4Var.d))) << 32)));
        }
        kf1 kf1Var = new kf1(nmVar, haa.c(hd7Var, d64Var), kr2Var, dc2Var, m53Var3, z);
        int iJ = in1.j(j);
        int iH = ((z || i == 2 || i == 4 || i == 5) && in1.d(j)) ? in1.h(j) : Integer.MAX_VALUE;
        int i4 = (z || !(i == 2 || i == 4 || i == 5)) ? i2 : 1;
        if (iJ != iH) {
            iH = xu9.c((int) Math.ceil(kf1Var.i()), iJ, iH);
        }
        vv4 vv4Var2 = new vv4(kf1Var, x39.e(0, iH, 0, in1.g(j)), i4, i);
        sc7 sc7Var3 = new sc7(rc7Var, vv4Var2, jn1.d(j, (((long) ((int) Math.ceil(vv4Var2.e))) & 4294967295L) | (((long) ((int) Math.ceil(vv4Var2.d))) << 32)));
        if (uu4Var != null) {
            ij4 ij4Var2 = (ij4) uu4Var.V;
            if (ij4Var2 != null) {
                ij4Var2.d(new uc0(rc7Var), sc7Var3);
                return sc7Var3;
            }
            uu4Var.W = new uc0(rc7Var);
            uu4Var.X = sc7Var3;
        }
        return sc7Var3;
    }
}
