package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ul3 extends ku4 implements oq5 {
    public nx4 i0;
    public ol3 j0;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object X0(ul3 ul3Var, sp1 sp1Var) throws Throwable {
        rl3 rl3Var;
        ol3 ol3Var;
        if (sp1Var instanceof rl3) {
            rl3Var = (rl3) sp1Var;
            int i = rl3Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rl3Var.a0 = i - Integer.MIN_VALUE;
            } else {
                rl3Var = new rl3(ul3Var, sp1Var);
            }
        } else {
            rl3Var = new rl3(ul3Var, sp1Var);
        }
        Object obj = rl3Var.Y;
        int i2 = rl3Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            if (ul3Var.j0 == null) {
                ol3 ol3Var2 = new ol3();
                nx4 nx4Var = ul3Var.i0;
                rl3Var.X = ol3Var2;
                rl3Var.a0 = 1;
                Object objA = nx4Var.a(ol3Var2, rl3Var);
                hr1 hr1Var = hr1.U;
                if (objA == hr1Var) {
                    return hr1Var;
                }
                ol3Var = ol3Var2;
            }
            return mm7.a;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ol3Var = rl3Var.X;
        fy9.e(obj);
        ul3Var.j0 = ol3Var;
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object Y0(ul3 ul3Var, sp1 sp1Var) throws Throwable {
        sl3 sl3Var;
        if (sp1Var instanceof sl3) {
            sl3Var = (sl3) sp1Var;
            int i = sl3Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                sl3Var.Z = i - Integer.MIN_VALUE;
            } else {
                sl3Var = new sl3(ul3Var, sp1Var);
            }
        } else {
            sl3Var = new sl3(ul3Var, sp1Var);
        }
        Object obj = sl3Var.X;
        int i2 = sl3Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            ol3 ol3Var = ul3Var.j0;
            if (ol3Var != null) {
                pl3 pl3Var = new pl3(ol3Var);
                nx4 nx4Var = ul3Var.i0;
                sl3Var.Z = 1;
                Object objA = nx4Var.a(pl3Var, sl3Var);
                hr1 hr1Var = hr1.U;
                if (objA == hr1Var) {
                    return hr1Var;
                }
            }
            return mm7.a;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        ul3Var.j0 = null;
        return mm7.a;
    }

    @Override // defpackage.oq5
    public final void O(dq5 dq5Var, eq5 eq5Var, long j) {
        if (eq5Var == eq5.V) {
            int i = dq5Var.f;
            rp1 rp1Var = null;
            if (i == 4) {
                t7a.e(L0(), null, null, new tl3(this, rp1Var, 0), 3);
            } else if (i == 5) {
                t7a.e(L0(), null, null, new tl3(this, rp1Var, 1), 3);
            }
        }
    }

    @Override // defpackage.ku4
    public final void Q0() {
        Z0();
    }

    public final void Z0() {
        ol3 ol3Var = this.j0;
        if (ol3Var != null) {
            this.i0.b(new pl3(ol3Var));
            this.j0 = null;
        }
    }

    @Override // defpackage.oq5
    public final void n0() {
        Z0();
    }
}
