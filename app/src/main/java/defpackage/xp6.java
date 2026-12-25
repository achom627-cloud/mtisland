package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xp6 implements jb3 {
    public static final xp6 a;
    private static final rl6 descriptor;

    static {
        xp6 xp6Var = new xp6();
        a = xp6Var;
        aq5 aq5Var = new aq5("com.pryshedko.mtisland.model.datastore.model.ShareProfilesInfo", xp6Var, 4);
        aq5Var.l("m", true);
        aq5Var.l("c", true);
        aq5Var.l("mB", true);
        aq5Var.l("p", true);
        descriptor = aq5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jb3
    public final p34[] a() {
        m74[] m74VarArr = zp6.e;
        l27 l27Var = l27.a;
        return new p34[]{l27Var, l27Var, rx3.a, m74VarArr[3].getValue()};
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        rl6 rl6Var = descriptor;
        bl1 bl1VarA = v82Var.A(rl6Var);
        m74[] m74VarArr = zp6.e;
        int i = 0;
        int iV = 0;
        String strM = null;
        String strM2 = null;
        List list = null;
        boolean z = true;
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
            } else if (i2 == 2) {
                iV = bl1VarA.v(rl6Var, 2);
                i |= 4;
            } else {
                if (i2 != 3) {
                    throw new um7(i2);
                }
                list = (List) bl1VarA.u(rl6Var, 3, (p34) m74VarArr[3].getValue(), list);
                i |= 8;
            }
        }
        bl1VarA.p(rl6Var);
        return new zp6(i, strM, strM2, iV, list);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return descriptor;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        zp6 zp6Var = (zp6) obj;
        zp6Var.getClass();
        List list = zp6Var.d;
        int i = zp6Var.c;
        String str = zp6Var.b;
        String str2 = zp6Var.a;
        rl6 rl6Var = descriptor;
        e27 e27VarA = e27Var.a(rl6Var);
        m74[] m74VarArr = zp6.e;
        if (e27VarA.x(rl6Var) || !oz3.d(str2, "")) {
            e27VarA.v(rl6Var, 0, str2);
        }
        if (e27VarA.x(rl6Var) || !oz3.d(str, "")) {
            e27VarA.v(rl6Var, 1, str);
        }
        if (e27VarA.x(rl6Var) || i != 0) {
            e27VarA.m(2, i, rl6Var);
        }
        if (e27VarA.x(rl6Var) || !oz3.d(list, kr2.U)) {
            e27VarA.r(rl6Var, 3, (p34) m74VarArr[3].getValue(), list);
        }
        e27VarA.w(rl6Var);
    }
}
