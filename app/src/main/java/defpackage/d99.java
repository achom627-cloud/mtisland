package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d99 {
    public static final yx2 a = new yx2(Boolean.TRUE);
    public static final /* synthetic */ int b = 0;

    public static final void a(lu4 lu4Var, String str, String str2, boolean z, ra3 ra3Var, int i) {
        boolean z2;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        str2.getClass();
        ra3Var2.c0(1291475623);
        int i2 = 16;
        int i3 = i | (ra3Var2.f(lu4Var) ? 4 : 2) | (ra3Var2.f(str) ? 32 : 16) | (ra3Var2.f(str2) ? 256 : 128) | 3072;
        if (ra3Var2.R(i3 & 1, (i3 & 1171) != 1170)) {
            lu4 lu4VarQ = nt6.q(lu4Var, 3);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarQ);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, f96VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            iu4 iu4Var = iu4.b;
            ln4.b(str2, nt6.p(iu4Var, 3), mn1.r, null, null, null, i29.c(106508377, new yj1(i2), ra3Var2), ra3Var2, 1572912 | ((i3 >> 6) & 14), 56);
            lu4 lu4VarP = nt6.p(iu4Var, 3);
            i07 i07Var = jn4.a;
            hd7 hd7Var = ((hn4) ra3Var2.j(i07Var)).b.h;
            ra3Var2.a0(1561212682);
            long j = ((hn4) ra3Var2.j(i07Var)).a.a;
            ra3Var2.p(false);
            nc7.b(str, lu4VarP, j, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, hd7Var, ra3Var, ((i3 >> 3) & 14) | 48, 24960, 110584);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            z2 = true;
        } else {
            ra3Var2.U();
            z2 = z;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new g71(lu4Var, str, str2, z2, i);
        }
    }

    public static final e59 b(Object obj, Object obj2) {
        e59 e59Var = (e59) obj;
        e59 e59Var2 = (e59) obj2;
        if (!e59Var2.isEmpty()) {
            if (!e59Var.U) {
                if (e59Var.isEmpty()) {
                    e59Var = new e59();
                } else {
                    e59 e59Var3 = new e59(e59Var);
                    e59Var3.U = true;
                    e59Var = e59Var3;
                }
            }
            e59Var.b();
            if (!e59Var2.isEmpty()) {
                e59Var.putAll(e59Var2);
            }
        }
        return e59Var;
    }
}
