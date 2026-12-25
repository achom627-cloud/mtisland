package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pw7 {
    public static final lj7 a = u2a.f(500, 0, new ns1(0.2f, 0.0f, 0.0f, 1.0f), 2);
    public static final lj7 b = u2a.f(500, 0, new ns1(0.3f, 0.0f, 0.8f, 0.15f), 2);

    public static final void a(final x83 x83Var, final lu4 lu4Var, final long j, final long j2, final a37 a37Var, final a37 a37Var2, float f, final z83 z83Var, float f2, float f3, ra3 ra3Var, final int i) {
        int i2;
        final float f4;
        final float f5;
        final float f6;
        float f7;
        int i3;
        float f8;
        float f9;
        ra3Var.c0(-1437375010);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.e(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? ra3Var.f(a37Var) : ra3Var.h(a37Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? ra3Var.f(a37Var2) : ra3Var.h(a37Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var.h(z83Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= 268435456;
        }
        if (ra3Var.R(i2 & 1, (306783379 & i2) != 306783378)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                f7 = mw7.g;
                i3 = i2 & (-2117599233);
                f8 = mw7.e;
                f9 = f8;
            } else {
                ra3Var.U();
                i3 = i2 & (-2117599233);
                f7 = f;
                f8 = f2;
                f9 = f3;
            }
            int i4 = i3;
            ra3Var.q();
            lu4 lu4VarC = nt6.i(lu4Var, mw7.d).c(new nc2(f7, f8, f9, j, j2, x83Var, z83Var, a37Var, a37Var2));
            boolean z = (i4 & 14) == 4;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new cq0(11, x83Var);
                ra3Var.k0(objO);
            }
            h5a.b(ra3Var, pk6.b(lu4VarC, true, (z83) objO));
            f4 = f7;
            f5 = f8;
            f6 = f9;
        } else {
            ra3Var.U();
            f4 = f;
            f5 = f2;
            f6 = f3;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ow7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    pw7.a(x83Var, lu4Var, j, j2, a37Var, a37Var2, f4, z83Var, f5, f6, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final x83 x83Var, final lu4 lu4Var, final long j, final long j2, a37 a37Var, a37 a37Var2, float f, float f2, z83 z83Var, final float f3, final float f4, ra3 ra3Var, final int i, final int i2) {
        int i3;
        z83 z83Var2;
        final a37 a37Var3;
        final a37 a37Var4;
        final float f5;
        final float f6;
        final z83 z83Var3;
        float f7;
        z83 z83Var4;
        int i4;
        int i5;
        float f8;
        z83 z83Var5;
        a37 a37Var5;
        a37 a37Var6;
        ra3Var.c0(2019304030);
        if ((i & 6) == 0) {
            i3 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var.e(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i3 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            if ((i2 & 256) == 0) {
                z83Var2 = z83Var;
                int i6 = ra3Var.h(z83Var2) ? 67108864 : 33554432;
                i3 |= i6;
            } else {
                z83Var2 = z83Var;
            }
            i3 |= i6;
        } else {
            z83Var2 = z83Var;
        }
        if ((805306368 & i) == 0) {
            i3 |= ra3Var.c(f3) ? 536870912 : 268435456;
        }
        if (ra3Var.R(i3 & 1, (306783379 & i3) != 306783378)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                float f9 = mw7.a;
                i07 i07Var = ol1.h;
                a37 a37Var7 = new a37(((dc2) ra3Var.j(i07Var)).C(4.0f), 0.0f, 1, 0, 26);
                a37 a37Var8 = new a37(((dc2) ra3Var.j(i07Var)).C(4.0f), 0.0f, 1, 0, 26);
                f7 = mw7.f;
                float f10 = mw7.c;
                int i7 = i3 & (-33546241);
                if ((i2 & 256) != 0) {
                    z83Var4 = mw7.h;
                    i4 = i3 & (-268427265);
                } else {
                    z83Var4 = z83Var2;
                    i4 = i7;
                }
                z83 z83Var6 = z83Var4;
                i5 = i4;
                f8 = f10;
                z83Var5 = z83Var6;
                a37Var5 = a37Var7;
                a37Var6 = a37Var8;
            } else {
                ra3Var.U();
                int i8 = i3 & (-33546241);
                if ((i2 & 256) != 0) {
                    i8 = i3 & (-268427265);
                }
                a37Var5 = a37Var;
                a37Var6 = a37Var2;
                f8 = f2;
                z83Var5 = z83Var2;
                i5 = i8;
                f7 = f;
            }
            ra3Var.q();
            lu4 lu4VarC = lu4Var.c(l2.b);
            boolean z = (i5 & 14) == 4;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new cq0(10, x83Var);
                ra3Var.k0(objO);
            }
            lu4 lu4VarF = ln8.f(nt6.k(pk6.b(lu4VarC, true, (z83) objO), mw7.b, mw7.a));
            float f11 = f7;
            h5a.b(ra3Var, lu4VarF.c(new qc2(f11, f8, f3, f4, j, j2, x83Var, z83Var5, a37Var5, a37Var6)));
            f5 = f11;
            a37Var3 = a37Var5;
            a37Var4 = a37Var6;
            z83Var3 = z83Var5;
            f6 = f8;
        } else {
            ra3Var.U();
            a37Var3 = a37Var;
            a37Var4 = a37Var2;
            f5 = f;
            f6 = f2;
            z83Var3 = z83Var2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: nw7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    pw7.b(x83Var, lu4Var, j, j2, a37Var3, a37Var4, f5, f6, z83Var3, f3, f4, (ra3) obj, iJ, i2);
                    return mm7.a;
                }
            };
        }
    }
}
