package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n07 implements jb3 {
    public static final n07 a;
    private static final rl6 descriptor;

    static {
        n07 n07Var = new n07();
        a = n07Var;
        aq5 aq5Var = new aq5("com.pryshedko.mtisland.model.datastore.model.StatusBarHiddenElements", n07Var, 3);
        aq5Var.l("clock", true);
        aq5Var.l("notifications", true);
        aq5Var.l("systemIcons", true);
        descriptor = aq5Var;
    }

    @Override // defpackage.jb3
    public final p34[] a() {
        p50 p50Var = p50.a;
        return new p34[]{p50Var, p50Var, p50Var};
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        rl6 rl6Var = descriptor;
        bl1 bl1VarA = v82Var.A(rl6Var);
        boolean z = true;
        int i = 0;
        boolean zR = false;
        boolean zR2 = false;
        boolean zR3 = false;
        while (z) {
            int i2 = bl1VarA.i(rl6Var);
            if (i2 == -1) {
                z = false;
            } else if (i2 == 0) {
                zR = bl1VarA.r(rl6Var, 0);
                i |= 1;
            } else if (i2 == 1) {
                zR2 = bl1VarA.r(rl6Var, 1);
                i |= 2;
            } else {
                if (i2 != 2) {
                    throw new um7(i2);
                }
                zR3 = bl1VarA.r(rl6Var, 2);
                i |= 4;
            }
        }
        bl1VarA.p(rl6Var);
        return new p07(i, zR, zR2, zR3);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return descriptor;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        p07 p07Var = (p07) obj;
        p07Var.getClass();
        boolean z = p07Var.c;
        boolean z2 = p07Var.b;
        boolean z3 = p07Var.a;
        rl6 rl6Var = descriptor;
        e27 e27VarA = e27Var.a(rl6Var);
        if (e27VarA.x(rl6Var) || z3) {
            e27VarA.c(rl6Var, 0, z3);
        }
        if (e27VarA.x(rl6Var) || z2) {
            e27VarA.c(rl6Var, 1, z2);
        }
        if (e27VarA.x(rl6Var) || z) {
            e27VarA.c(rl6Var, 2, z);
        }
        e27VarA.w(rl6Var);
    }
}
