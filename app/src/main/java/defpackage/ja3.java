package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ja3 implements jb3 {
    public static final ja3 a;
    private static final rl6 descriptor;

    static {
        ja3 ja3Var = new ja3();
        a = ja3Var;
        aq5 aq5Var = new aq5("io.ktor.util.date.GMTDate", ja3Var, 9);
        aq5Var.l("seconds", false);
        aq5Var.l("minutes", false);
        aq5Var.l("hours", false);
        aq5Var.l("dayOfWeek", false);
        aq5Var.l("dayOfMonth", false);
        aq5Var.l("dayOfYear", false);
        aq5Var.l("month", false);
        aq5Var.l("year", false);
        aq5Var.l("timestamp", false);
        descriptor = aq5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jb3
    public final p34[] a() {
        m74[] m74VarArr = la3.d0;
        rx3 rx3Var = rx3.a;
        return new p34[]{rx3Var, rx3Var, rx3Var, m74VarArr[3].getValue(), rx3Var, rx3Var, m74VarArr[6].getValue(), rx3Var, ug4.a};
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        rl6 rl6Var = descriptor;
        bl1 bl1VarA = v82Var.A(rl6Var);
        m74[] m74VarArr = la3.d0;
        wu4 wu4Var = null;
        int i = 0;
        int iV = 0;
        int iV2 = 0;
        int iV3 = 0;
        int iV4 = 0;
        int iV5 = 0;
        int iV6 = 0;
        cx7 cx7Var = null;
        long jZ = 0;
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
                    cx7Var = (cx7) bl1VarA.u(rl6Var, 3, (p34) m74VarArr[3].getValue(), cx7Var);
                    i |= 8;
                    break;
                case 4:
                    iV4 = bl1VarA.v(rl6Var, 4);
                    i |= 16;
                    break;
                case 5:
                    iV5 = bl1VarA.v(rl6Var, 5);
                    i |= 32;
                    break;
                case 6:
                    wu4Var = (wu4) bl1VarA.u(rl6Var, 6, (p34) m74VarArr[6].getValue(), wu4Var);
                    i |= 64;
                    break;
                case 7:
                    iV6 = bl1VarA.v(rl6Var, 7);
                    i |= 128;
                    break;
                case 8:
                    jZ = bl1VarA.z(rl6Var, 8);
                    i |= 256;
                    break;
                default:
                    throw new um7(i2);
            }
        }
        bl1VarA.p(rl6Var);
        return new la3(i, iV, iV2, iV3, cx7Var, iV4, iV5, wu4Var, iV6, jZ);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return descriptor;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        la3 la3Var = (la3) obj;
        la3Var.getClass();
        rl6 rl6Var = descriptor;
        e27 e27VarA = e27Var.a(rl6Var);
        m74[] m74VarArr = la3.d0;
        e27VarA.m(0, la3Var.U, rl6Var);
        e27VarA.m(1, la3Var.V, rl6Var);
        e27VarA.m(2, la3Var.W, rl6Var);
        e27VarA.r(rl6Var, 3, (p34) m74VarArr[3].getValue(), la3Var.X);
        e27VarA.m(4, la3Var.Y, rl6Var);
        e27VarA.m(5, la3Var.Z, rl6Var);
        e27VarA.r(rl6Var, 6, (p34) m74VarArr[6].getValue(), la3Var.a0);
        e27VarA.m(7, la3Var.b0, rl6Var);
        e27VarA.o(rl6Var, 8, la3Var.c0);
        e27VarA.w(rl6Var);
    }
}
