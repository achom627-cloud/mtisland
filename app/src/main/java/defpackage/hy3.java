package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hy3 implements jb3 {
    public static final hy3 a;
    private static final rl6 descriptor;

    static {
        hy3 hy3Var = new hy3();
        a = hy3Var;
        aq5 aq5Var = new aq5("com.pryshedko.mtisland.integrity.data.IntegrityRequest", hy3Var, 3);
        aq5Var.l("installationId", false);
        aq5Var.l("nonce", false);
        aq5Var.l("integrityToken", false);
        descriptor = aq5Var;
    }

    @Override // defpackage.jb3
    public final p34[] a() {
        l27 l27Var = l27.a;
        return new p34[]{l27Var, l27Var, l27Var};
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        rl6 rl6Var = descriptor;
        bl1 bl1VarA = v82Var.A(rl6Var);
        String strM = null;
        boolean z = true;
        int i = 0;
        String strM2 = null;
        String strM3 = null;
        while (z) {
            int i2 = bl1VarA.i(rl6Var);
            if (i2 == -1) {
                z = false;
            } else if (i2 == 0) {
                strM = bl1VarA.m(rl6Var, 0);
                i |= 1;
            } else if (i2 == 1) {
                strM2 = bl1VarA.m(rl6Var, 1);
                i |= 2;
            } else {
                if (i2 != 2) {
                    throw new um7(i2);
                }
                strM3 = bl1VarA.m(rl6Var, 2);
                i |= 4;
            }
        }
        bl1VarA.p(rl6Var);
        return new jy3(i, strM, strM2, strM3);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return descriptor;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        jy3 jy3Var = (jy3) obj;
        jy3Var.getClass();
        rl6 rl6Var = descriptor;
        e27 e27VarA = e27Var.a(rl6Var);
        e27VarA.v(rl6Var, 0, jy3Var.a);
        e27VarA.v(rl6Var, 1, jy3Var.b);
        e27VarA.v(rl6Var, 2, jy3Var.c);
        e27VarA.w(rl6Var);
    }
}
