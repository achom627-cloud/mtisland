package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k45 implements jb3 {
    public static final k45 a;
    private static final rl6 descriptor;

    static {
        k45 k45Var = new k45();
        a = k45Var;
        aq5 aq5Var = new aq5("com.pryshedko.mtisland.integrity.data.NonceResponse", k45Var, 1);
        aq5Var.l("nonce", false);
        descriptor = aq5Var;
    }

    @Override // defpackage.jb3
    public final p34[] a() {
        return new p34[]{l27.a};
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        rl6 rl6Var = descriptor;
        bl1 bl1VarA = v82Var.A(rl6Var);
        String strM = null;
        boolean z = true;
        int i = 0;
        while (z) {
            int i2 = bl1VarA.i(rl6Var);
            if (i2 == -1) {
                z = false;
            } else {
                if (i2 != 0) {
                    throw new um7(i2);
                }
                strM = bl1VarA.m(rl6Var, 0);
                i = 1;
            }
        }
        bl1VarA.p(rl6Var);
        return new m45(strM, i);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return descriptor;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        m45 m45Var = (m45) obj;
        m45Var.getClass();
        rl6 rl6Var = descriptor;
        e27 e27VarA = e27Var.a(rl6Var);
        e27VarA.v(rl6Var, 0, m45Var.a);
        e27VarA.w(rl6Var);
    }
}
