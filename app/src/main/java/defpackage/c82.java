package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c82 {
    public final ov1 a;

    public c82(ov1 ov1Var) {
        ov1Var.getClass();
        this.a = ov1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(vd6 vd6Var, sp1 sp1Var) {
        r72 r72Var;
        if (sp1Var instanceof r72) {
            r72Var = (r72) sp1Var;
            int i = r72Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                r72Var.Z = i - Integer.MIN_VALUE;
            } else {
                r72Var = new r72(this, sp1Var);
            }
        } else {
            r72Var = new r72(this, sp1Var);
        }
        Object obj = r72Var.X;
        int i2 = r72Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            s72 s72Var = new s72(vd6Var, rp1Var, 0);
            r72Var.Z = 1;
            Object objR = this.a.r(s72Var, r72Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    public final x72 b(String str) {
        str.getClass();
        return new x72(this.a.v(), this, str, 0);
    }

    public final xv0 c() {
        return new xv0(this.a.v(), 15);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(sp1 sp1Var) {
        a82 a82Var;
        if (sp1Var instanceof a82) {
            a82Var = (a82) sp1Var;
            int i = a82Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                a82Var.Z = i - Integer.MIN_VALUE;
            } else {
                a82Var = new a82(this, sp1Var);
            }
        } else {
            a82Var = new a82(this, sp1Var);
        }
        Object obj = a82Var.X;
        int i2 = a82Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            q3 q3Var = new q3(2, 10, rp1Var);
            a82Var.Z = 1;
            Object objR = this.a.r(q3Var, a82Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(vd6 vd6Var, rp1 rp1Var) {
        b82 b82Var;
        if (rp1Var instanceof b82) {
            b82Var = (b82) rp1Var;
            int i = b82Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                b82Var.Z = i - Integer.MIN_VALUE;
            } else {
                b82Var = new b82(this, rp1Var);
            }
        } else {
            b82Var = new b82(this, rp1Var);
        }
        Object obj = b82Var.X;
        int i2 = b82Var.Z;
        rp1 rp1Var2 = null;
        int i3 = 1;
        if (i2 == 0) {
            fy9.e(obj);
            s72 s72Var = new s72(vd6Var, rp1Var2, i3);
            b82Var.Z = 1;
            Object objR = this.a.r(s72Var, b82Var);
            hr1 hr1Var = hr1.U;
            if (objR == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }
}
