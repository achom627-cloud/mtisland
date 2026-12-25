package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y07 implements jb3 {
    public static final y07 a;
    private static final rl6 descriptor;

    static {
        y07 y07Var = new y07();
        a = y07Var;
        aq5 aq5Var = new aq5("com.pryshedko.mtisland.model.datastore.model.StatusBarHidingSettings", y07Var, 3);
        aq5Var.l("collapsed", true);
        aq5Var.l("mini", true);
        aq5Var.l("expanded", true);
        descriptor = aq5Var;
    }

    @Override // defpackage.jb3
    public final p34[] a() {
        n07 n07Var = n07.a;
        return new p34[]{n07Var, n07Var, n07Var};
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        rl6 rl6Var = descriptor;
        bl1 bl1VarA = v82Var.A(rl6Var);
        p07 p07Var = null;
        boolean z = true;
        int i = 0;
        p07 p07Var2 = null;
        p07 p07Var3 = null;
        while (z) {
            int i2 = bl1VarA.i(rl6Var);
            if (i2 == -1) {
                z = false;
            } else if (i2 == 0) {
                p07Var = (p07) bl1VarA.u(rl6Var, 0, n07.a, p07Var);
                i |= 1;
            } else if (i2 == 1) {
                p07Var2 = (p07) bl1VarA.u(rl6Var, 1, n07.a, p07Var2);
                i |= 2;
            } else {
                if (i2 != 2) {
                    throw new um7(i2);
                }
                p07Var3 = (p07) bl1VarA.u(rl6Var, 2, n07.a, p07Var3);
                i |= 4;
            }
        }
        bl1VarA.p(rl6Var);
        return new a17(i, p07Var, p07Var2, p07Var3);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return descriptor;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        a17 a17Var = (a17) obj;
        a17Var.getClass();
        p07 p07Var = a17Var.c;
        p07 p07Var2 = a17Var.b;
        p07 p07Var3 = a17Var.a;
        rl6 rl6Var = descriptor;
        e27 e27VarA = e27Var.a(rl6Var);
        if (e27VarA.x(rl6Var) || !oz3.d(p07Var3, new p07(false, false, false))) {
            e27VarA.r(rl6Var, 0, n07.a, p07Var3);
        }
        if (e27VarA.x(rl6Var) || !oz3.d(p07Var2, new p07(false, false, false))) {
            e27VarA.r(rl6Var, 1, n07.a, p07Var2);
        }
        if (e27VarA.x(rl6Var) || !oz3.d(p07Var, new p07(false, false, false))) {
            e27VarA.r(rl6Var, 2, n07.a, p07Var);
        }
        e27VarA.w(rl6Var);
    }
}
