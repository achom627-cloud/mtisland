package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ef7 extends cc6 implements Runnable {
    public final long a0;

    public ef7(long j, sp1 sp1Var) {
        super(sp1Var, sp1Var.i());
        this.a0 = j;
    }

    @Override // defpackage.f14
    public final String h0() {
        return super.h0() + "(timeMillis=" + this.a0 + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        xq1 xq1Var = this.Y;
        u99.d(xq1Var);
        cr1 cr1Var = (cr1) xq1Var.Q(cr1.W);
        String str = cr1Var != null ? cr1Var.V : null;
        String strM = kq5.m(this.a0, "Timed out waiting for ", " ms");
        if (str != null) {
            StringBuilder sbN = uq1.n("Coroutine \"", str, "\" ");
            if (strM.length() > 0) {
                strM = Character.toLowerCase(strM.charAt(0)) + strM.substring(1);
            }
            sbN.append(strM);
            strM = sbN.toString();
        }
        u(new df7(strM, this));
    }
}
