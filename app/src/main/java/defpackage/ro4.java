package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ro4 implements u13 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    public ro4(fr0 fr0Var, oy4 oy4Var, a01 a01Var, oy4 oy4Var2, a01 a01Var2, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5) {
        this.V = fr0Var;
        this.W = oy4Var;
        this.X = a01Var;
        this.Y = oy4Var2;
        this.Z = a01Var2;
        this.a0 = oy4Var3;
        this.b0 = oy4Var4;
        this.c0 = oy4Var5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(ps1 ps1Var, rp1 rp1Var) {
        wo5 wo5Var;
        if (rp1Var instanceof wo5) {
            wo5Var = (wo5) rp1Var;
            int i = wo5Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                wo5Var.Z = i - Integer.MIN_VALUE;
            } else {
                wo5Var = new wo5(this, rp1Var);
            }
        } else {
            wo5Var = new wo5(this, rp1Var);
        }
        Object obj = wo5Var.X;
        int i2 = wo5Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            if (ps1Var != null) {
                fr0 fr0Var = (fr0) this.V;
                oy4 oy4Var = (oy4) this.W;
                a01 a01Var = (a01) this.X;
                oy4 oy4Var2 = (oy4) this.Y;
                a01 a01Var2 = (a01) this.Z;
                oy4 oy4Var3 = (oy4) this.a0;
                oy4 oy4Var4 = (oy4) this.b0;
                oy4Var3.setValue(ps1Var.e());
                oy4Var4.setValue(ps1Var.d((ao5) oy4Var4.getValue()));
                ef1 ef1Var = ps1Var.i;
                k21 k21Var = fr0Var.a;
                k21Var.getClass();
                boolean z = k21Var.A;
                boolean z2 = k21Var.w0;
                oy4Var.setValue(new ef1((!(!z2 ? z : k21Var.M0) || ef1Var == null) ? a01Var.b : ef1Var.a));
                if (z2) {
                    z = k21Var.N0;
                }
                oy4Var2.setValue(new ef1((!z || ef1Var == null) ? a01Var2.b : ef1Var.a));
            }
            wd1 wd1Var = rk2.V;
            long jK = ag9.k((ps1Var != null ? ps1Var.f : null) == null ? 1000L : 0L, wk2.MILLISECONDS);
            wo5Var.Z = 1;
            Object objC = u99.c(jK, wo5Var);
            hr1 hr1Var = hr1.U;
            if (objC == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        oy4 oy4Var5 = (oy4) this.c0;
        vm0.a();
        oy4Var5.setValue(350);
        return mm7.a;
    }

    @Override // defpackage.u13
    public final /* bridge */ /* synthetic */ Object b(Object obj, rp1 rp1Var) {
        switch (this.U) {
            case 0:
                return c((List) obj, rp1Var);
            default:
                return a((ps1) obj, rp1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public Object c(List list, rp1 rp1Var) throws Throwable {
        qo4 qo4Var;
        j26 j26Var = (j26) this.V;
        if (rp1Var instanceof qo4) {
            qo4Var = (qo4) rp1Var;
            int i = qo4Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                qo4Var.Z = i - Integer.MIN_VALUE;
            } else {
                qo4Var = new qo4(this, rp1Var);
            }
        } else {
            qo4Var = new qo4(this, rp1Var);
        }
        qo4 qo4Var2 = qo4Var;
        Object obj = qo4Var2.X;
        int i2 = qo4Var2.Z;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(obj);
            da2 da2Var = af2.a;
            ei3 ei3Var = yj4.a.Z;
            wc3 wc3Var = new wc3(j26Var, (Object) list, this.Y, (rp1) null, 2);
            qo4Var2.Z = 1;
            if (t7a.g(ei3Var, wc3Var, qo4Var2) != hr1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fy9.e(obj);
                return obj;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        pp4 pp4Var = (pp4) this.Z;
        j26 j26Var2 = (j26) this.W;
        ez4 ez4Var = (ez4) this.a0;
        j26 j26Var3 = (j26) this.X;
        cv5 cv5Var = (cv5) this.b0;
        oo4 oo4Var = (oo4) this.c0;
        qo4Var2.Z = 2;
        Object objC = cp4.C(pp4Var, j26Var, j26Var2, ez4Var, j26Var3, cv5Var, oo4Var, qo4Var2);
        return objC == hr1Var ? hr1Var : objC;
    }

    public ro4(j26 j26Var, xo4 xo4Var, pp4 pp4Var, j26 j26Var2, ez4 ez4Var, j26 j26Var3, cv5 cv5Var, oo4 oo4Var) {
        this.V = j26Var;
        this.Y = xo4Var;
        this.Z = pp4Var;
        this.W = j26Var2;
        this.a0 = ez4Var;
        this.X = j26Var3;
        this.b0 = cv5Var;
        this.c0 = oo4Var;
    }
}
