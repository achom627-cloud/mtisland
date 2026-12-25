package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ky3 implements jb3 {
    public static final ky3 a;
    private static final rl6 descriptor;

    static {
        ky3 ky3Var = new ky3();
        a = ky3Var;
        aq5 aq5Var = new aq5("com.pryshedko.mtisland.integrity.data.IntegrityResponse", ky3Var, 4);
        aq5Var.l("valid", true);
        aq5Var.l("checkedAt", true);
        aq5Var.l("validUntil", true);
        aq5Var.l("sessionToken", true);
        descriptor = aq5Var;
    }

    @Override // defpackage.jb3
    public final p34[] a() {
        p34 p34VarB = u7a.b(p50.a);
        ug4 ug4Var = ug4.a;
        return new p34[]{p34VarB, u7a.b(ug4Var), u7a.b(ug4Var), u7a.b(l27.a)};
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        rl6 rl6Var = descriptor;
        bl1 bl1VarA = v82Var.A(rl6Var);
        int i = 0;
        Boolean bool = null;
        Long l = null;
        Long l2 = null;
        String str = null;
        boolean z = true;
        while (z) {
            int i2 = bl1VarA.i(rl6Var);
            if (i2 == -1) {
                z = false;
            } else if (i2 == 0) {
                bool = (Boolean) bl1VarA.h(rl6Var, 0, p50.a, bool);
                i |= 1;
            } else if (i2 == 1) {
                l = (Long) bl1VarA.h(rl6Var, 1, ug4.a, l);
                i |= 2;
            } else if (i2 == 2) {
                l2 = (Long) bl1VarA.h(rl6Var, 2, ug4.a, l2);
                i |= 4;
            } else {
                if (i2 != 3) {
                    throw new um7(i2);
                }
                str = (String) bl1VarA.h(rl6Var, 3, l27.a, str);
                i |= 8;
            }
        }
        bl1VarA.p(rl6Var);
        return new my3(i, bool, l, l2, str);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return descriptor;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        my3 my3Var = (my3) obj;
        my3Var.getClass();
        String str = my3Var.d;
        Long l = my3Var.c;
        Long l2 = my3Var.b;
        Boolean bool = my3Var.a;
        rl6 rl6Var = descriptor;
        e27 e27VarA = e27Var.a(rl6Var);
        if (e27VarA.x(rl6Var) || bool != null) {
            e27VarA.q(rl6Var, 0, p50.a, bool);
        }
        if (e27VarA.x(rl6Var) || l2 != null) {
            e27VarA.q(rl6Var, 1, ug4.a, l2);
        }
        if (e27VarA.x(rl6Var) || l != null) {
            e27VarA.q(rl6Var, 2, ug4.a, l);
        }
        if (e27VarA.x(rl6Var) || str != null) {
            e27VarA.q(rl6Var, 3, l27.a, str);
        }
        e27VarA.w(rl6Var);
    }
}
