package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yg5 implements v03 {
    public final xv6 a;
    public final ug5 b;

    public yg5(xv6 xv6Var, ug5 ug5Var) {
        this.a = xv6Var;
        this.b = ug5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.v03
    public final Object a(xe6 xe6Var, float f, rp1 rp1Var) throws Throwable {
        xg5 xg5Var;
        if (rp1Var instanceof xg5) {
            xg5Var = (xg5) rp1Var;
            int i = xg5Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                xg5Var.Z = i - Integer.MIN_VALUE;
            } else {
                xg5Var = new xg5(this, (sp1) rp1Var);
            }
        } else {
            xg5Var = new xg5(this, (sp1) rp1Var);
        }
        Object objD = xg5Var.X;
        int i2 = xg5Var.Z;
        rp1 rp1Var2 = null;
        if (i2 == 0) {
            fy9.e(objD);
            h84 h84Var = new h84(18, this, xe6Var);
            xg5Var.Z = 1;
            objD = this.a.d(xe6Var, f, h84Var, xg5Var);
            hr1 hr1Var = hr1.U;
            if (objD == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objD);
        }
        float fFloatValue = ((Number) objD).floatValue();
        ug5 ug5Var = this.b;
        ng5 ng5Var = ug5Var.d;
        ng5 ng5Var2 = ug5Var.d;
        if (((fi5) ng5Var.Y).i() != 0.0f && Math.abs(((fi5) ng5Var2.Y).i()) < 0.001d) {
            int iK = ug5Var.k();
            if (ug5Var.k.b()) {
                t7a.e(((lg5) ug5Var.m.getValue()).s, null, null, new hg5(ug5Var, rp1Var2, 2), 3);
            }
            ug5Var.t(iK, 0.0f, false);
        } else {
            new Float(((fi5) ng5Var2.Y).i());
        }
        return new Float(fFloatValue);
    }
}
