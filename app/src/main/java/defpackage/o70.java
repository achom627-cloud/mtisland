package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o70 {
    public static final hy4 a = c(true);
    public static final hy4 b = c(false);
    public static final be c = be.d;

    public static final void a(lu4 lu4Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-211209833);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            int iHashCode = Long.hashCode(ra3Var.T);
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk5 qk5VarL = ra3Var.l();
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, c);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new rd(lu4Var, i);
        }
    }

    public static final void b(sl5 sl5Var, tl5 tl5Var, nn4 nn4Var, d64 d64Var, int i, int i2, o9 o9Var) {
        b30 b30Var;
        Object objL = nn4Var.l();
        n70 n70Var = objL instanceof n70 ? (n70) objL : null;
        sl5.k(sl5Var, tl5Var, ((n70Var == null || (b30Var = n70Var.i0) == null) ? o9Var : b30Var).a((((long) tl5Var.U) << 32) | (((long) tl5Var.V) & 4294967295L), (((long) i) << 32) | (((long) i2) & 4294967295L), d64Var));
    }

    public static final hy4 c(boolean z) {
        hy4 hy4Var = new hy4(9);
        b30 b30Var = ro3.V;
        hy4Var.m(b30Var, new r70(b30Var, z));
        b30 b30Var2 = ro3.W;
        hy4Var.m(b30Var2, new r70(b30Var2, z));
        b30 b30Var3 = ro3.X;
        hy4Var.m(b30Var3, new r70(b30Var3, z));
        b30 b30Var4 = ro3.Y;
        hy4Var.m(b30Var4, new r70(b30Var4, z));
        b30 b30Var5 = ro3.Z;
        hy4Var.m(b30Var5, new r70(b30Var5, z));
        b30 b30Var6 = ro3.a0;
        hy4Var.m(b30Var6, new r70(b30Var6, z));
        b30 b30Var7 = ro3.b0;
        hy4Var.m(b30Var7, new r70(b30Var7, z));
        b30 b30Var8 = ro3.c0;
        hy4Var.m(b30Var8, new r70(b30Var8, z));
        b30 b30Var9 = ro3.d0;
        hy4Var.m(b30Var9, new r70(b30Var9, z));
        return hy4Var;
    }

    public static final sn4 d(o9 o9Var, boolean z) {
        sn4 sn4Var = (sn4) (z ? a : b).g(o9Var);
        return sn4Var == null ? new r70(o9Var, z) : sn4Var;
    }
}
