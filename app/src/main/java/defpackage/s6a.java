package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s6a {
    public static kt3 a;

    public static final void a(final Integer num, final Integer num2, final int i, final Integer num3, final sq1 sq1Var, final n53 n53Var, final x83 x83Var, final String str, final boolean z, final boolean z2, final String str2, final String str3, ra3 ra3Var, final int i2) {
        iu4 iu4Var;
        int i3;
        String str4;
        String str5;
        long jC;
        boolean z3;
        String strC;
        x83Var.getClass();
        ra3Var.c0(-439804005);
        int i4 = i2 | (ra3Var.f(num) ? 32 : 16) | (ra3Var.f(num2) ? 256 : 128) | (ra3Var.d(i) ? 2048 : 1024) | (ra3Var.f(num3) ? 16384 : 8192) | (ra3Var.d(sq1Var == null ? -1 : sq1Var.ordinal()) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.f(n53Var) ? 1048576 : 524288) | (ra3Var.h(x83Var) ? 8388608 : 4194304) | (ra3Var.g(true) ? 67108864 : 33554432) | (ra3Var.f(str) ? 536870912 : 268435456);
        int i5 = (ra3Var.g(z) ? 4 : 2) | (ra3Var.g(z2) ? 32 : 16) | (ra3Var.f(str2) ? 256 : 128) | (ra3Var.f(str3) ? 2048 : 1024);
        if (ra3Var.R(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 1171) == 1170) ? false : true)) {
            float f = st6.w;
            iu4 iu4Var2 = iu4.b;
            lu4 lu4VarE = ln8.e(nt6.c(nt6.a(iu4Var2, f, Float.NaN), 1.0f), sq1Var.U);
            boolean z4 = (i4 & 29360128) == 8388608;
            Object objO = ra3Var.O();
            if (z4 || objO == wk1.a) {
                objO = new xs1(20, x83Var);
                ra3Var.k0(objO);
            }
            lu4 lu4VarJ = ze9.j(r48.d(u58.b(lu4VarE, true, null, null, (x83) objO, 14), p58.f(ra3Var).D, sq1Var.U), 16.0f, 16.0f);
            float f2 = gn1.a;
            lu4 lu4VarA = s1a.a(lu4VarJ, 1.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarA);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z5 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z5) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            if (num != null) {
                ra3Var.a0(91655848);
                iu4Var = iu4Var2;
                s4a.a(num.intValue(), i4 & 112, ra3Var, ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11));
                ra3Var.p(false);
            } else {
                iu4Var = iu4Var2;
                ra3Var.a0(-1453535101);
                ra3Var.p(false);
            }
            if (str3 != null) {
                ra3Var.a0(91660554);
                s4a.e(ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), str3, ra3Var, (i5 >> 6) & 112);
                i3 = 0;
                ra3Var.p(false);
            } else if (num2 != null) {
                ra3Var.a0(91664784);
                s4a.d(num2.intValue(), (i4 >> 3) & 112, ra3Var, ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11));
                i3 = 0;
                ra3Var.p(false);
            } else {
                i3 = 0;
                ra3Var.a0(-1453250397);
                ra3Var.p(false);
            }
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, i3);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, iu4Var);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            lu4 lu4VarP = nt6.p(iu4Var, 3);
            if (str2 == null) {
                ra3Var.a0(1032688786);
                String strC2 = p6a.c(i, ra3Var);
                ra3Var.p(false);
                str4 = strC2;
            } else {
                ra3Var.a0(1032688383);
                ra3Var.p(false);
                str4 = str2;
            }
            int i6 = (i4 << 3) & 29360128;
            nc7.b(str4, lu4VarP, p58.f(ra3Var).q, null, 0L, null, n53Var, 0L, new z87(5), 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, i6 | 48, 0, 129912);
            if (str == null) {
                ra3Var.a0(1948901619);
                if (num3 == null) {
                    ra3Var.a0(1948901618);
                    z3 = false;
                    ra3Var.p(false);
                    strC = null;
                } else {
                    z3 = false;
                    ra3Var.a0(1948901619);
                    strC = p6a.c(num3.intValue(), ra3Var);
                    ra3Var.p(false);
                }
                ra3Var.p(z3);
                str5 = strC;
            } else {
                ra3Var.a0(1032697879);
                ra3Var.p(false);
                str5 = str;
            }
            if (str5 != null) {
                ra3Var.a0(1949005903);
                lu4 lu4VarM = ze9.m(nt6.p(iu4Var, 3), 0.0f, 4.0f, 0.0f, 0.0f, 13);
                hd7 hd7Var = p58.g(ra3Var).k;
                n63 n63Var = n63.a0;
                if (z) {
                    ra3Var.a0(1032716506);
                    jC = p58.f(ra3Var).w;
                    ra3Var.p(false);
                } else if (z2) {
                    ra3Var.a0(1032721012);
                    jC = dx2.GREEN.c(((Boolean) ra3Var.j(xq7.g)).booleanValue());
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(1032724869);
                    jC = p58.f(ra3Var).s;
                    ra3Var.p(false);
                }
                nc7.b(str5, lu4VarM, jC, null, 0L, n63Var, n53Var, 0L, new z87(5), 0L, 0, false, 0, 0, hd7Var, ra3Var, i6 | 1572864, 0, 129848);
                ra3Var.p(false);
            } else {
                ra3Var.a0(1949803533);
                ra3Var.p(false);
            }
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(num, num2, i, num3, sq1Var, n53Var, x83Var, str, z, z2, str2, str3, i2) { // from class: o04
                public final /* synthetic */ Integer U;
                public final /* synthetic */ Integer V;
                public final /* synthetic */ int W;
                public final /* synthetic */ Integer X;
                public final /* synthetic */ sq1 Y;
                public final /* synthetic */ n53 Z;
                public final /* synthetic */ x83 a0;
                public final /* synthetic */ String b0;
                public final /* synthetic */ boolean c0;
                public final /* synthetic */ boolean d0;
                public final /* synthetic */ String e0;
                public final /* synthetic */ String f0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(7);
                    s6a.a(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(n04 n04Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2;
        n04Var.getClass();
        ra3Var.c0(1822282178);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(n04Var) : ra3Var.h(n04Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            boolean z = (i2 & 112) == 32;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new xs1(18, x83Var);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(1146643405, new yn2(19, n04Var, x83Var), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(i, n04Var, x83Var, 8);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.BluetoothSearching", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(15.98f, 10.28f, -1.38f, 1.38f);
        bj5VarW.e(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        bj5VarW.i(1.38f, 1.38f);
        bj5VarW.e(0.28f, 0.28f, 0.75f, 0.15f, 0.85f, -0.23f);
        bj5VarW.e(0.11f, -0.5f, 0.17f, -1.0f, 0.17f, -1.52f);
        bj5VarW.e(0.0f, -0.51f, -0.06f, -1.01f, -0.18f, -1.48f);
        bj5VarW.e(-0.09f, -0.38f, -0.56f, -0.52f, -0.84f, -0.24f);
        bj5VarW.c();
        bj5VarW.j(20.1f, 7.78f);
        bj5VarW.e(-0.25f, -0.55f, -0.98f, -0.67f, -1.4f, -0.24f);
        bj5VarW.e(-0.26f, 0.26f, -0.31f, 0.64f, -0.17f, 0.98f);
        bj5VarW.e(0.46f, 1.07f, 0.72f, 2.24f, 0.72f, 3.47f);
        bj5VarW.e(0.0f, 1.24f, -0.26f, 2.42f, -0.73f, 3.49f);
        bj5VarW.e(-0.14f, 0.32f, -0.09f, 0.69f, 0.16f, 0.94f);
        bj5VarW.e(0.41f, 0.41f, 1.1f, 0.29f, 1.35f, -0.23f);
        bj5VarW.e(0.63f, -1.3f, 0.98f, -2.76f, 0.98f, -4.3f);
        bj5VarW.e(-0.01f, -1.45f, -0.33f, -2.85f, -0.91f, -4.11f);
        hi0.y(bj5VarW, 11.41f, 12.0f, 15.0f, 8.42f);
        bj5VarW.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.42f);
        bj5VarW.i(-4.29f, -4.29f);
        bj5VarW.e(-0.63f, -0.63f, -1.71f, -0.19f, -1.71f, 0.7f);
        bj5VarW.o(6.18f);
        bj5VarW.h(5.11f, 5.7f);
        bj5VarW.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarW.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarW.h(8.59f, 12.0f);
        bj5VarW.h(3.7f, 16.89f);
        bj5VarW.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarW.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarW.h(9.0f, 14.41f);
        bj5VarW.o(6.18f);
        bj5VarW.e(0.0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f);
        bj5VarW.h(15.0f, 17.0f);
        bj5VarW.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.42f);
        hi0.z(bj5VarW, 11.41f, 12.0f, 11.0f, 5.83f);
        bj5VarW.i(1.88f, 1.88f);
        hi0.A(bj5VarW, 11.0f, 9.59f, 11.0f, 5.83f);
        bj5VarW.j(11.0f, 18.17f);
        bj5VarW.o(-3.76f);
        j33.x(bj5VarW, 1.88f, 1.88f, 11.0f, 18.17f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static String d(String str, Object... objArr) {
        int iIndexOf;
        String string;
        int i = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str2), (Throwable) e);
                    StringBuilder sbN = uq1.n("<", str2, " threw ");
                    sbN.append(e.getClass().getName());
                    sbN.append(">");
                    string = sbN.toString();
                }
            }
            objArr[i2] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i3 = 0;
        while (i < objArr.length && (iIndexOf = str.indexOf("%s", i3)) != -1) {
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }
}
