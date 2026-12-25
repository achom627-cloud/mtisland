package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q3a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(final lu4 lu4Var, final boolean z, final boolean z2, final x83 x83Var, final y31 y31Var, final pg1 pg1Var, final x83 x83Var2, final n93 n93Var, final x83 x83Var3, ra3 ra3Var, final int i) {
        int i2;
        boolean z3;
        boolean z4;
        x83 x83Var4;
        ra3 ra3Var2;
        x83Var.getClass();
        y31Var.getClass();
        pg1Var.getClass();
        n93Var.getClass();
        x83Var3.getClass();
        ra3Var.c0(240704008);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z3 = z;
            i2 |= ra3Var.g(z3) ? 32 : 16;
        } else {
            z3 = z;
        }
        if ((i & 384) == 0) {
            z4 = z2;
            i2 |= ra3Var.g(z4) ? 256 : 128;
        } else {
            z4 = z2;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(x83Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? ra3Var.f(y31Var) : ra3Var.h(y31Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? ra3Var.f(pg1Var) : ra3Var.h(pg1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.h(x83Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var.h(n93Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            x83Var4 = x83Var3;
            i2 |= ra3Var.h(x83Var4) ? 67108864 : 33554432;
        } else {
            x83Var4 = x83Var3;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (38347923 & i3) != 38347922)) {
            int i4 = i3 & 14;
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            int i5 = st6.a;
            ij1 ij1VarC = i29.c(-1870838183, new rr6(z3, y31Var, z4, pg1Var, x83Var2, n93Var, x83Var4), ra3Var);
            int i6 = i3 << 3;
            e49.a(lu4Var, 124.0f, z2, x83Var, ij1VarC, ra3Var, 196656 | i4 | (i6 & 7168) | (i6 & 57344));
            lu4 lu4VarD2 = hi0.d(ro3.i0, nt6.p(nt6.r(ze9.m(iu4.b, 0.0f, 8.0f, 0.0f, 0.0f, 5)), 2));
            String strC = p6a.c(R.string.edit_screen_preview_text, ra3Var);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarD2, ((hn4) ra3Var.j(i07Var)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.o, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: sr6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    q3a.a(lu4Var, z, z2, x83Var, y31Var, pg1Var, x83Var2, n93Var, x83Var3, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ArrowDownward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(11.0f, 5.0f);
        bj5Var.o(11.17f);
        bj5Var.i(-4.88f, -4.88f);
        bj5Var.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        bj5Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5Var.i(6.59f, 6.59f);
        bj5Var.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5Var.i(6.59f, -6.59f);
        bj5Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5Var.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5Var.h(13.0f, 16.17f);
        bj5Var.n(5.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.History", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(13.0f, 3.0f);
        bj5VarI.e(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        bj5VarI.h(1.0f, 12.0f);
        bj5VarI.i(3.89f, 3.89f);
        bj5VarI.i(0.07f, 0.14f);
        bj5VarI.h(9.0f, 12.0f);
        bj5VarI.h(6.0f, 12.0f);
        bj5VarI.e(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        bj5VarI.m(7.0f, 3.13f, 7.0f, 7.0f);
        bj5VarI.m(-3.13f, 7.0f, -7.0f, 7.0f);
        bj5VarI.e(-1.93f, 0.0f, -3.68f, -0.79f, -4.94f, -2.06f);
        bj5VarI.i(-1.42f, 1.42f);
        bj5VarI.d(8.27f, 19.99f, 10.51f, 21.0f, 13.0f, 21.0f);
        bj5VarI.e(4.97f, 0.0f, 9.0f, -4.03f, 9.0f, -9.0f);
        bj5VarI.m(-4.03f, -9.0f, -9.0f, -9.0f);
        kq5.u(bj5VarI, 12.0f, 8.0f, 5.0f);
        bj5VarI.i(4.25f, 2.52f);
        bj5VarI.i(0.77f, -1.28f);
        j33.x(bj5VarI, -3.52f, -2.09f, 13.5f, 8.0f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
