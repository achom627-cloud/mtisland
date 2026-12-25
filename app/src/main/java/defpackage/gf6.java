package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gf6 {
    public static final ef6 a = new ef6();
    public static final ne2 b = new ne2(2);
    public static final vg5 c = new vg5(1);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(wf6 wf6Var, long j, sp1 sp1Var) {
        ff6 ff6Var;
        g26 g26Var;
        wf6 wf6Var2;
        if (sp1Var instanceof ff6) {
            ff6Var = (ff6) sp1Var;
            int i = ff6Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ff6Var.a0 = i - Integer.MIN_VALUE;
            } else {
                ff6Var = new ff6(sp1Var);
            }
        } else {
            ff6Var = new ff6(sp1Var);
        }
        Object obj = ff6Var.Z;
        int i2 = ff6Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            g26Var = new g26();
            r rVar = new r(wf6Var, j, g26Var, (rp1) null, 3);
            ff6Var.X = wf6Var;
            ff6Var.Y = g26Var;
            ff6Var.a0 = 1;
            Object objG = wf6Var.g(vy4.U, rVar, ff6Var);
            hr1 hr1Var = hr1.U;
            if (objG == hr1Var) {
                return hr1Var;
            }
            wf6Var2 = wf6Var;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g26 g26Var2 = ff6Var.Y;
            wf6 wf6Var3 = ff6Var.X;
            fy9.e(obj);
            g26Var = g26Var2;
            wf6Var2 = wf6Var3;
        }
        return new p95(wf6Var2.i(g26Var.U));
    }

    public static lu4 b(jb7 jb7Var, vd5 vd5Var, boolean z, boolean z2, nx4 nx4Var) {
        return new df6(jb7Var, vd5Var, z, z2, nx4Var);
    }
}
