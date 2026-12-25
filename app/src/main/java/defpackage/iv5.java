package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iv5 implements jb3 {
    public static final iv5 a;
    private static final rl6 descriptor;

    static {
        iv5 iv5Var = new iv5();
        a = iv5Var;
        aq5 aq5Var = new aq5("com.pryshedko.mtisland.model.datastore.model.ProfileInfo", iv5Var, 8);
        aq5Var.l("sW", false);
        aq5Var.l("sH", false);
        aq5Var.l("o", true);
        aq5Var.l("cW", false);
        aq5Var.l("cH", false);
        aq5Var.l("cX", false);
        aq5Var.l("cY", false);
        aq5Var.l("cA", false);
        descriptor = aq5Var;
    }

    @Override // defpackage.jb3
    public final p34[] a() {
        rx3 rx3Var = rx3.a;
        return new p34[]{rx3Var, rx3Var, rx3Var, rx3Var, rx3Var, rx3Var, rx3Var, h13.a};
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        rl6 rl6Var = descriptor;
        bl1 bl1VarA = v82Var.A(rl6Var);
        int i = 0;
        int iV = 0;
        int iV2 = 0;
        int iV3 = 0;
        int iV4 = 0;
        int iV5 = 0;
        int iV6 = 0;
        int iV7 = 0;
        float fG = 0.0f;
        boolean z = true;
        while (z) {
            int i2 = bl1VarA.i(rl6Var);
            switch (i2) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iV = bl1VarA.v(rl6Var, 0);
                    i |= 1;
                    break;
                case 1:
                    iV2 = bl1VarA.v(rl6Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iV3 = bl1VarA.v(rl6Var, 2);
                    i |= 4;
                    break;
                case 3:
                    iV4 = bl1VarA.v(rl6Var, 3);
                    i |= 8;
                    break;
                case 4:
                    iV5 = bl1VarA.v(rl6Var, 4);
                    i |= 16;
                    break;
                case 5:
                    iV6 = bl1VarA.v(rl6Var, 5);
                    i |= 32;
                    break;
                case 6:
                    iV7 = bl1VarA.v(rl6Var, 6);
                    i |= 64;
                    break;
                case 7:
                    fG = bl1VarA.g(rl6Var, 7);
                    i |= 128;
                    break;
                default:
                    throw new um7(i2);
            }
        }
        bl1VarA.p(rl6Var);
        return new kv5(i, iV, iV2, iV3, iV4, iV5, iV6, iV7, fG);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return descriptor;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        kv5 kv5Var = (kv5) obj;
        kv5Var.getClass();
        rl6 rl6Var = descriptor;
        e27 e27VarA = e27Var.a(rl6Var);
        int i = kv5Var.a;
        int i2 = kv5Var.c;
        e27VarA.m(0, i, rl6Var);
        e27VarA.m(1, kv5Var.b, rl6Var);
        if (e27VarA.x(rl6Var) || i2 != 0) {
            e27VarA.m(2, i2, rl6Var);
        }
        e27VarA.m(3, kv5Var.d, rl6Var);
        e27VarA.m(4, kv5Var.e, rl6Var);
        e27VarA.m(5, kv5Var.f, rl6Var);
        e27VarA.m(6, kv5Var.g, rl6Var);
        e27VarA.i(rl6Var, 7, kv5Var.h);
        e27VarA.w(rl6Var);
    }
}
