package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pd6 {
    public static final float a = b(1.0f, 1.0f);
    public static final i07 b = new i07(new ba5(22));

    public static final void a(q05 q05Var, ij1 ij1Var, ra3 ra3Var, int i) {
        ra3Var.c0(2096550951);
        int i2 = (ra3Var.h(q05Var) ? 4 : 2) | i;
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ey eyVarD = d(q05Var, ra3Var, 0);
            e39.a(b.a(eyVarD), i29.c(323827943, new ud0(i3, eyVarD, ij1Var), ra3Var), ra3Var, 48);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new p15(q05Var, ij1Var, i, 1);
        }
    }

    public static final float b(float f, float f2) {
        return j33.a(f2, 0.050000012f, 1.0f, (1.0f - ((1.0f - ((float) Math.pow(1.0f - xu9.b(f / 0.1f, 0.0f, 1.0f), 1.5d))) * 0.024999976f)) - ((1.0f - ((float) Math.pow(1.0f - xu9.b((f - 0.1f) / 0.9f, 0.0f, 1.0f), 1.5d))) * 0.06f));
    }

    public static final float c(float f) {
        return (xu9.b((1.0f - f) / (1.0f - a), 0.0f, 1.0f) * 0.05f) + 0.12f;
    }

    public static final ey d(q05 q05Var, ra3 ra3Var, int i) {
        q05 q05Var2 = (i & 1) != 0 ? null : q05Var;
        h15 h15VarA = ef4.a(ra3Var);
        int i2 = wg3.b;
        rg3 rg3Var = (rg3) ra3Var.j(ol1.g);
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (objO == obj) {
            objO = new sg3(rg3Var);
            ra3Var.k0(objO);
        }
        tg3 tg3Var = ((sg3) objO).V;
        Object objO2 = ra3Var.O();
        if (objO2 == obj) {
            objO2 = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO2);
        }
        oy4 oy4Var = (oy4) objO2;
        int iA = (int) (((ab4) ((dy7) ra3Var.j(ol1.u))).a() & 4294967295L);
        Object objO3 = ra3Var.O();
        if (objO3 == obj) {
            objO3 = pk4.a(0.0f);
            ra3Var.k0(objO3);
        }
        lj ljVar = (lj) objO3;
        Object objO4 = ra3Var.O();
        if (objO4 == obj) {
            objO4 = pk4.a(0.0f);
            ra3Var.k0(objO4);
        }
        lj ljVar2 = (lj) objO4;
        Object objO5 = ra3Var.O();
        if (objO5 == obj) {
            objO5 = pk4.a(0.0f);
            ra3Var.k0(objO5);
        }
        lj ljVar3 = (lj) objO5;
        Object objO6 = ra3Var.O();
        if (objO6 == obj) {
            objO6 = j33.g(0.0f, ra3Var);
        }
        fi5 fi5Var = (fi5) objO6;
        Object objO7 = ra3Var.O();
        if (objO7 == obj) {
            objO7 = new n67();
            ra3Var.k0(objO7);
        }
        n67 n67Var = (n67) objO7;
        Integer numValueOf = Integer.valueOf(iA);
        boolean zH = ra3Var.h(h15VarA) | ra3Var.d(iA) | ra3Var.h(ljVar3) | ra3Var.h(q05Var2) | ra3Var.h(ljVar) | ra3Var.h(n67Var) | ra3Var.h(ljVar2);
        Object objO8 = ra3Var.O();
        if (zH || objO8 == obj) {
            Object nk3Var = new nk3(h15VarA, iA, fi5Var, q05Var2, oy4Var, n67Var, ljVar, ljVar2, ljVar3, null);
            ra3Var.k0(nk3Var);
            objO8 = nk3Var;
        }
        f79.d(h15VarA, numValueOf, (n93) objO8, ra3Var);
        Object objO9 = ra3Var.O();
        if (objO9 == obj) {
            Object eyVar = new ey(ljVar.c, ljVar2.c, ljVar3.c, fi5Var, n67Var, tg3Var, oy4Var);
            ra3Var.k0(eyVar);
            objO9 = eyVar;
        }
        return (ey) objO9;
    }

    public static final void e(n05 n05Var, q05 q05Var, String str, List list, ij1 ij1Var) {
        d29.a(n05Var, str, list, new ij1(-1509892551, true, new kd6(0, q05Var, ij1Var)), 252);
    }
}
