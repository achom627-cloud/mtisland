package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wm8 {
    public static final ij1 a = new ij1(1225235931, false, new lj1(6));
    public static kt3 b;

    public static final void a(u10 u10Var, ra3 ra3Var, int i) {
        int i2;
        int i3;
        Object obj;
        int size;
        u10Var.getClass();
        ra3Var.c0(-655353102);
        int i4 = (ra3Var.h(u10Var) ? 4 : 2) | i;
        int i5 = 0;
        if (ra3Var.R(i4 & 1, (i4 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(u10Var.p, ra3Var);
            oy4 oy4VarC2 = a5a.c(u10Var.l, ra3Var);
            oy4 oy4VarC3 = a5a.c(u10Var.o, ra3Var);
            boolean zD = ra3Var.d(((y31) oy4VarC.getValue()).a.c.ordinal());
            Object objO = ra3Var.O();
            Object obj2 = wk1.a;
            if (zD || objO == obj2) {
                k21 k21Var = ((y31) oy4VarC.getValue()).a;
                k21Var.getClass();
                objO = Boolean.valueOf((k21Var.c == x31.Y || ym1.f(k21Var) == null) ? false : true);
                ra3Var.k0(objO);
            }
            if (!((Boolean) objO).booleanValue()) {
                m16 m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new js4(u10Var, i, i5);
                    return;
                }
                return;
            }
            Object[] objArr = new Object[0];
            Object objO2 = ra3Var.O();
            if (objO2 == obj2) {
                objO2 = new e04(22);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var = (oy4) iw9.c(objArr, (x83) objO2, ra3Var, 48);
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                ra3Var.a0(1297500525);
                String strC = p6a.c(R.string.player_mini_templates_title, ra3Var);
                k21 k21Var2 = ((y31) oy4VarC.getValue()).a;
                boolean z = ((n31) oy4VarC3.getValue()).b;
                k21 k21Var3 = ((y31) oy4VarC.getValue()).a;
                k21Var3.getClass();
                int iOrdinal = k21Var3.c.ordinal();
                if (iOrdinal == 3 || iOrdinal == 4) {
                    size = tu6.a.size();
                } else {
                    size = zk2.a.size() + o82.b(k21Var3.c).size();
                }
                int i6 = i4 & 14;
                boolean z2 = i6 == 4 || ra3Var.h(u10Var);
                Object objO3 = ra3Var.O();
                if (z2 || objO3 == obj2) {
                    objO3 = new js4(u10Var);
                    ra3Var.k0(objO3);
                }
                n93 n93Var = (n93) objO3;
                boolean z3 = i6 == 4 || ra3Var.h(u10Var);
                Object objO4 = ra3Var.O();
                if (z3 || objO4 == obj2) {
                    objO4 = new ks4(u10Var, i5);
                    ra3Var.k0(objO4);
                }
                z83 z83Var = (z83) objO4;
                Object objO5 = ra3Var.O();
                if (objO5 == obj2) {
                    objO5 = new ib4(10);
                    ra3Var.k0(objO5);
                }
                z83 z83Var2 = (z83) objO5;
                boolean zF = ra3Var.f(oy4VarC2);
                Object objO6 = ra3Var.O();
                if (zF || objO6 == obj2) {
                    objO6 = new yq(oy4VarC2, 9);
                    ra3Var.k0(objO6);
                }
                z83 z83Var3 = (z83) objO6;
                boolean z4 = i6 == 4 || ra3Var.h(u10Var);
                Object objO7 = ra3Var.O();
                if (z4 || objO7 == obj2) {
                    objO7 = new ls4(u10Var, 0);
                    ra3Var.k0(objO7);
                }
                x83 x83Var = (x83) objO7;
                boolean z5 = i6 == 4 || ra3Var.h(u10Var);
                Object objO8 = ra3Var.O();
                if (z5 || objO8 == obj2) {
                    objO8 = new ks4(u10Var, 1);
                    ra3Var.k0(objO8);
                }
                z83 z83Var4 = (z83) objO8;
                boolean zF2 = ra3Var.f(oy4Var);
                Object objO9 = ra3Var.O();
                if (zF2 || objO9 == obj2) {
                    objO9 = new l84(oy4Var, 7);
                    ra3Var.k0(objO9);
                }
                g77 g77Var = k21.h1;
                obj = obj2;
                i3 = 0;
                df9.b(strC, k21Var2, z, size, n93Var, z83Var, z83Var2, z83Var3, x83Var, z83Var4, (x83) objO9, v19.a, ra3Var, 1572928, 48);
                ra3Var.p(false);
            } else {
                i3 = 0;
                obj = obj2;
                ra3Var.a0(1298302960);
                ra3Var.p(false);
            }
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, i3);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var, iu4Var);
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
            wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.player_templates_section, kr2.U, null, null, ra3Var, 384, 24);
            int i7 = ((Boolean) oy4VarC2.getValue()).booleanValue() ? R.string.player_mini_templates_hint : R.string.player_mini_templates_hint_not_pro;
            mo6 mo6Var = sq1.Y.U;
            boolean zF3 = ra3Var.f(oy4Var);
            Object objO10 = ra3Var.O();
            if (zF3 || objO10 == obj) {
                objO10 = new l84(oy4Var, 6);
                ra3Var.k0(objO10);
            }
            ee9.d(R.string.player_mini_templates_title, i7, R.drawable.ic_mode_0, mo6Var, er3.v0, (x83) objO10, ze9.m(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f, 8), ra3Var, 221184);
            i2 = 1;
            ra3Var.p(true);
        } else {
            i2 = 1;
            ra3Var.U();
        }
        m16 m16VarT2 = ra3Var.t();
        if (m16VarT2 != null) {
            m16VarT2.d = new js4(u10Var, i, i2);
        }
    }

    public static final void b(long j, byte[] bArr, int i, int i2, int i3) {
        int i4 = 7 - i2;
        int i5 = 8 - i3;
        if (i5 > i4) {
            return;
        }
        while (true) {
            int i6 = uj3.a[(int) ((j >> (i4 << 3)) & 255)];
            int i7 = i + 1;
            bArr[i] = (byte) (i6 >> 8);
            i += 2;
            bArr[i7] = (byte) i6;
            if (i4 == i5) {
                return;
            } else {
                i4--;
            }
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Clear", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(19.0f, 6.41f, 17.59f, 5.0f);
        bj5VarK.h(12.0f, 10.59f);
        bj5VarK.h(6.41f, 5.0f);
        bj5VarK.h(5.0f, 6.41f);
        bj5VarK.h(10.59f, 12.0f);
        bj5VarK.h(5.0f, 17.59f);
        bj5VarK.h(6.41f, 19.0f);
        bj5VarK.h(12.0f, 13.41f);
        bj5VarK.h(17.59f, 19.0f);
        bj5VarK.h(19.0f, 17.59f);
        hi0.A(bj5VarK, 13.41f, 12.0f, 19.0f, 6.41f);
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final void d(int i, String str, String str2) {
        throw new IllegalArgumentException("Expected " + str2 + " at index " + i + ", but was '" + str.charAt(i) + '\'');
    }
}
