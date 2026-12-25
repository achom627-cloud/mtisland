package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vk2 implements p34 {
    public static final vk2 a = new vk2();
    public static final ku5 b = new ku5("kotlin.time.Duration", hu5.j);

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        wd1 wd1Var = rk2.V;
        String strX = v82Var.x();
        strX.getClass();
        try {
            long jH = ag9.h(strX);
            if (jH == rk2.Y) {
                throw new IllegalStateException("invariant failed");
            }
            return new rk2(jH);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(kq5.o("Invalid ISO duration string format: '", strX, "'."), e);
        }
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return b;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        long j = ((rk2) obj).U;
        wd1 wd1Var = rk2.V;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append('-');
        }
        sb.append("PT");
        long jH = j < 0 ? rk2.h(j) : j;
        long jG = rk2.g(jH, wk2.HOURS);
        boolean z = false;
        int iG = rk2.e(jH) ? 0 : (int) (rk2.g(jH, wk2.MINUTES) % 60);
        int iG2 = rk2.e(jH) ? 0 : (int) (rk2.g(jH, wk2.SECONDS) % 60);
        int iD = rk2.d(jH);
        if (rk2.e(j)) {
            jG = 9999999999999L;
        }
        boolean z2 = jG != 0;
        boolean z3 = (iG2 == 0 && iD == 0) ? false : true;
        if (iG != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jG);
            sb.append('H');
        }
        if (z) {
            sb.append(iG);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            rk2.b(sb, iG2, iD, 9, "S", true);
        }
        e27Var.u(sb.toString());
    }
}
