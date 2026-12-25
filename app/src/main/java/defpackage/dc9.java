package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dc9 {
    public static final v2 a = new v2("NO_OWNER", 2);

    public static final void a(wl0 wl0Var, rp1 rp1Var, boolean z) {
        Object objW = wl0Var.w();
        Throwable thE = wl0Var.e(objW);
        Object g66Var = thE != null ? new g66(thE) : wl0Var.g(objW);
        if (!z) {
            rp1Var.j(g66Var);
            return;
        }
        rp1Var.getClass();
        ue2 ue2Var = (ue2) rp1Var;
        sp1 sp1Var = ue2Var.Y;
        Object obj = ue2Var.a0;
        xq1 xq1VarI = sp1Var.i();
        Object objE = bu9.e(xq1VarI, obj);
        cm7 cm7VarF = objE != bu9.a ? g69.f(sp1Var, xq1VarI, objE) : null;
        try {
            sp1Var.j(g66Var);
        } finally {
            if (cm7VarF == null || cm7VarF.C0()) {
                bu9.c(xq1VarI, objE);
            }
        }
    }
}
