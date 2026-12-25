package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ta extends ni2 {
    public gb D0;
    public y60 E0;
    public v03 F0;
    public dc2 G0;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object s1(ta taVar, float f, sp1 sp1Var) {
        qa qaVar;
        g26 g26Var;
        if (sp1Var instanceof qa) {
            qaVar = (qa) sp1Var;
            int i = qaVar.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qaVar.a0 = i - Integer.MIN_VALUE;
            } else {
                qaVar = new qa(taVar, sp1Var);
            }
        } else {
            qaVar = new qa(taVar, sp1Var);
        }
        Object obj = qaVar.Y;
        int i2 = qaVar.a0;
        if (i2 == 0) {
            fy9.e(obj);
            taVar.D0.getClass();
            g26 g26Var2 = new g26();
            g26Var2.U = f;
            gb gbVar = taVar.D0;
            sa saVar = new sa(taVar, g26Var2, f, null);
            qaVar.X = g26Var2;
            qaVar.a0 = 2;
            Object objC = gb.c(gbVar, saVar, qaVar);
            hr1 hr1Var = hr1.U;
            if (objC == hr1Var) {
                return hr1Var;
            }
            g26Var = g26Var2;
        } else {
            if (i2 == 1) {
                fy9.e(obj);
                return obj;
            }
            if (i2 != 2) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g26Var = qaVar.X;
            fy9.e(obj);
        }
        return new Float(g26Var.U);
    }

    @Override // defpackage.ku4
    public final void P0() {
        u1(this.E0);
    }

    @Override // defpackage.ob2, defpackage.oq5
    public final void a() {
        n0();
        if (this.h0) {
            dc2 dc2Var = x99.h(this).s0;
            dc2 dc2Var2 = this.G0;
            if (dc2Var2 == null || !dc2Var2.equals(dc2Var)) {
                this.G0 = dc2Var;
                u1(this.E0);
            }
        }
    }

    @Override // defpackage.ni2
    public final Object e1(mi2 mi2Var, mi2 mi2Var2) {
        Object objC = gb.c(this.D0, new r8(mi2Var, this, (rp1) null), mi2Var2);
        return objC == hr1.U ? objC : mm7.a;
    }

    @Override // defpackage.ni2
    public final void k1(sh2 sh2Var) {
        if (this.h0) {
            t7a.e(L0(), null, null, new o(this, sh2Var, null, 8), 3);
        }
    }

    @Override // defpackage.ni2
    public final boolean p1() {
        return ((ji5) this.D0.f).getValue() != null;
    }

    public final boolean t1() {
        return x99.h(this).t0 == d64.V && this.k0 == vd5.V;
    }

    public final void u1(y60 y60Var) {
        v03 xv6Var = y60Var;
        if (y60Var == null) {
            lj7 lj7Var = ca.a;
            g1 g1Var = ca.b;
            dc2 dc2Var = x99.h(this).s0;
            this.G0 = dc2Var;
            xv6Var = new xv6(new ic1(4, this.D0, g1Var, new ea(dc2Var, 0)), o82.b, lj7Var);
        }
        this.F0 = xv6Var;
    }

    @Override // defpackage.ni2
    public final void j1(long j) {
    }
}
