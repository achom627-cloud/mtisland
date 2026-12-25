package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nh5 {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;

    static {
        int i = st6.a;
        a = 56.0f;
        b = 16.0f;
        c = 16.0f - (56.0f - 48.0f);
        d = 46.0f;
        e = 8.0f;
        f = 10.0f;
        g = 8.0f;
    }

    public static final void a(sy4 sy4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        ra3Var.c0(547498098);
        int i2 = (ra3Var.f(sy4Var) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            do4.c(sy4Var, null, ts2.e(u2a.f(220, 0, null, 6), 2).a(ts2.h(u2a.e(0.6f, 400.0f, null, 4), 0.5f, 4)).a(ts2.b(u2a.e(0.85f, 400.0f, null, 4), 14)), ts2.g(u2a.f(100, 0, null, 6), 2).a(ts2.i(u2a.f(140, 0, null, 6), 0.5f, 4)).a(ts2.j(u2a.e(1.0f, 1500.0f, null, 4), 14)), null, i29.c(1414141082, new kn6(ij1Var, 5), ra3Var), ra3Var, 200064 | (i2 & 14));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, sy4Var, ij1Var, 16);
        }
    }

    public static final void b(List list, int i, long j, z83 z83Var, ij1 ij1Var, ra3 ra3Var, int i2) {
        oy4 oy4Var;
        list.getClass();
        z83Var.getClass();
        ra3Var.c0(225068983);
        int i3 = i2 | (ra3Var.f(list) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | (ra3Var.e(j) ? 256 : 128) | (ra3Var.h(z83Var) ? 2048 : 1024);
        if (ra3Var.R(i3 & 1, (i3 & 9363) != 9362)) {
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            int i4 = i3 & 14;
            oy4 oy4VarN = a5a.n(list, ra3Var);
            int size = list.size() - 1;
            if (size < 0) {
                size = 0;
            }
            int iC = xu9.c(i, 0, size);
            boolean zF = ra3Var.f(oy4VarN);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                objO = new l84(oy4VarN, 20);
                ra3Var.k0(objO);
            }
            v92 v92VarB = wg5.b(iC, (x83) objO, ra3Var, 2);
            oy4 oy4VarN2 = a5a.n(z83Var, ra3Var);
            Object objO2 = ra3Var.O();
            Object obj2 = objO2;
            if (objO2 == obj) {
                boolean[] zArr = {false};
                ra3Var.k0(zArr);
                obj2 = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj2;
            boolean zF2 = ra3Var.f(v92VarB) | ra3Var.h(zArr2) | ra3Var.h(dt7Var) | ra3Var.f(oy4VarN) | ra3Var.f(oy4VarN2);
            Object objO3 = ra3Var.O();
            if (zF2 || objO3 == obj) {
                oy4Var = oy4VarN;
                gf gfVar = new gf(v92VarB, zArr2, dt7Var, oy4Var, oy4VarN2, null, 11);
                ra3Var.k0(gfVar);
                objO3 = gfVar;
            } else {
                oy4Var = oy4VarN;
            }
            f79.c((n93) objO3, ra3Var, v92VarB);
            Integer numValueOf = Integer.valueOf(i);
            boolean zF3 = (i4 == 4) | ((i3 & 112) == 32) | ra3Var.f(v92VarB) | ra3Var.h(zArr2);
            Object objO4 = ra3Var.O();
            if (zF3 || objO4 == obj) {
                lh1 lh1Var = new lh1(i, list, v92VarB, zArr2, (rp1) null);
                ra3Var.k0(lh1Var);
                objO4 = lh1Var;
            }
            f79.c((n93) objO4, ra3Var, numValueOf);
            b7a.a(nt6.c, null, i29.c(2097435041, new v25(v92VarB, oy4Var, list, j, ij1Var, 1), ra3Var), ra3Var, 3078, 6);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fu4(list, i, j, z83Var, ij1Var, i2);
        }
    }

    public static final void c(List list, long j, ij1 ij1Var, ra3 ra3Var, int i) {
        tw6 tw6Var;
        vw6 vw6Var;
        list.getClass();
        ra3Var.c0(-850452895);
        int i2 = (ra3Var.f(list) ? 4 : 2) | i | (ra3Var.e(j) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            Object obj2 = objO;
            if (objO == obj) {
                tw6 tw6Var2 = new tw6();
                tw6Var2.addAll(list);
                ra3Var.k0(tw6Var2);
                obj2 = tw6Var2;
            }
            tw6 tw6Var3 = (tw6) obj2;
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = new vw6();
                ra3Var.k0(objO2);
            }
            vw6 vw6Var2 = (vw6) objO2;
            boolean z = (i2 & 14) == 4;
            Object objO3 = ra3Var.O();
            if (z || objO3 == obj) {
                tw6Var = tw6Var3;
                vw6Var = vw6Var2;
                objO3 = new wc3(list, tw6Var, vw6Var, (rp1) null, 8);
                ra3Var.k0(objO3);
            } else {
                tw6Var = tw6Var3;
                vw6Var = vw6Var2;
            }
            f79.c((n93) objO3, ra3Var, list);
            b7a.a(ze9.j(nt6.c(iu4.b, 1.0f), 16.0f, (st6.b - 48.0f) / 2.0f), null, i29.c(-811553077, new v25(tw6Var, list, j, vw6Var, ij1Var), ra3Var), ra3Var, 3072, 6);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new qd(list, j, ij1Var, i);
        }
    }
}
