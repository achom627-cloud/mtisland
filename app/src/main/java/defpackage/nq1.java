package defpackage;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nq1 extends qb2 implements qk6 {
    public vh7 k0;
    public ac7 l0;
    public hb4 m0;
    public boolean n0;
    public s95 o0;
    public rb7 p0;
    public qt3 q0;
    public r43 r0;

    public static void a1(hb4 hb4Var, String str, boolean z) {
        if (z) {
            jc7 jc7Var = hb4Var.e;
            bq1 bq1Var = hb4Var.v;
            if (jc7Var == null) {
                int length = str.length();
                bq1Var.n(new ac7(str, faa.a(length, length), 4));
            } else {
                ac7 ac7VarR = hb4Var.d.r(qz8.l(new wb2(), new zh1(str, 1)));
                jc7Var.a(null, ac7VarR);
                bq1Var.n(ac7VarR);
            }
        }
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        nm nmVar = this.l0.a;
        o34[] o34VarArr = xk6.a;
        yk6 yk6Var = wk6.F;
        o34[] o34VarArr2 = xk6.a;
        o34 o34Var = o34VarArr2[18];
        yk6Var.getClass();
        zk6Var.b(yk6Var, nmVar);
        nm nmVar2 = this.k0.a;
        yk6 yk6Var2 = wk6.G;
        o34 o34Var2 = o34VarArr2[19];
        yk6Var2.getClass();
        zk6Var.b(yk6Var2, nmVar2);
        long j = this.l0.b;
        yk6 yk6Var3 = wk6.H;
        o34 o34Var3 = o34VarArr2[20];
        ad7 ad7Var = new ad7(j);
        yk6Var3.getClass();
        zk6Var.b(yk6Var3, ad7Var);
        xk6.d(zk6Var, ro3.l0);
        xk6.g(zk6Var, new ne(AutofillValue.forText(v4a.b(this.l0.a))));
        xk6.c(zk6Var, new mq1(this, 0));
        int i = this.q0.d;
        if (i == 6) {
            hp1.a.getClass();
            xk6.f(zk6Var, dp1.c);
        } else if (i == 7 || i == 8) {
            hp1.a.getClass();
            xk6.f(zk6Var, dp1.b);
        } else if (i == 4) {
            hp1.a.getClass();
            xk6.f(zk6Var, dp1.d);
        }
        if (!this.n0) {
            zk6Var.b(wk6.j, mm7.a);
        }
        boolean z = this.n0;
        yk6 yk6Var4 = wk6.Q;
        o34 o34Var4 = o34VarArr2[28];
        Boolean boolValueOf = Boolean.valueOf(z);
        yk6Var4.getClass();
        zk6Var.b(yk6Var4, boolValueOf);
        xk6.a(zk6Var, new mq1(this, 1));
        if (z) {
            zk6Var.b(mk6.k, new l1(null, new mq1(this, 2)));
            zk6Var.b(mk6.o, new l1(null, new mq1(this, zk6Var)));
        }
        zk6Var.b(mk6.j, new l1(null, new g8(7, this)));
        int i2 = this.q0.e;
        lq1 lq1Var = new lq1(this, 6);
        zk6Var.b(wk6.J, new pt3(i2));
        zk6Var.b(mk6.p, new l1(null, lq1Var));
        xk6.b(zk6Var, new lq1(this, 7));
        zk6Var.b(mk6.c, new l1(null, new lq1(this, 1)));
        if (!ad7.c(this.l0.b)) {
            zk6Var.b(mk6.q, new l1(null, new lq1(this, 2)));
            if (this.n0) {
                zk6Var.b(mk6.r, new l1(null, new lq1(this, 3)));
            }
        }
        if (this.n0) {
            zk6Var.b(mk6.s, new l1(null, new lq1(this, 5)));
        }
    }

    @Override // defpackage.qk6
    public final boolean q0() {
        return true;
    }
}
