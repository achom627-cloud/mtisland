package defpackage;

import android.graphics.Paint;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j2a {
    public static kt3 a;

    public static final void a(final s70 s70Var, final int i, final int i2, x83 x83Var, final x83 x83Var2, int i3, final x83 x83Var3, final String str, ra3 ra3Var, final int i4, final int i5) {
        int i6;
        x83 x83Var4;
        final int i7;
        ra3 ra3Var2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        ra3 ra3Var3;
        dt7 dt7Var;
        boolean z2;
        Object obj;
        s70Var.getClass();
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var.c0(-1473310512);
        if ((i4 & 6) == 0) {
            i6 = (ra3Var.f(s70Var) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= ra3Var.d(i) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= ra3Var.d(i2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= ra3Var.h(x83Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= ra3Var.h(x83Var2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= ((i5 & 16) == 0 && ra3Var.d(i3)) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= ra3Var.h(x83Var3) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= ra3Var.f(str) ? 8388608 : 4194304;
        }
        if (ra3Var.R(i6 & 1, (i6 & 4793491) != 4793490)) {
            ra3Var.W();
            if ((i4 & 1) == 0 || ra3Var.A()) {
                if ((i5 & 16) != 0) {
                    i6 &= -458753;
                    i8 = R.string.events_edit_selected;
                } else {
                    i8 = i3;
                }
                int i12 = i8;
                i9 = i6;
                i10 = i12;
            } else {
                ra3Var.U();
                if ((i5 & 16) != 0) {
                    i6 &= -458753;
                }
                i9 = i6;
                i10 = i3;
            }
            ra3Var.q();
            dt7 dt7Var2 = (dt7) ra3Var.j(xq7.f);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarG = x79.g(s70Var.a(nt6.q(iu4Var, 3), ro3.c0));
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarG);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, f96VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            String str2 = p6a.c(i10, ra3Var) + " (" + i + "/" + i2 + ")";
            lo8 lo8Var = wk1.a;
            if (x83Var3 != null) {
                ra3Var.a0(1916785570);
                i07 i07Var = jn4.a;
                lq3 lq3Var = new lq3(((hn4) ra3Var.j(i07Var)).a.h, ((hn4) ra3Var.j(i07Var)).a.i, ((hn4) ra3Var.j(i07Var)).a.h, ((hn4) ra3Var.j(i07Var)).a.i);
                s86 s86VarB = t86.b(20.0f);
                lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11);
                int i13 = st6.a;
                lu4 lu4VarC = z2a.c(x79.n(nt6.i(lu4VarM, 56.0f)), 1.0f, t86.b(20.0f), 0L, 28);
                boolean zH = ra3Var.h(dt7Var2) | ((3670016 & i9) == 1048576);
                Object objO = ra3Var.O();
                Object obj2 = objO;
                if (zH || objO == lo8Var) {
                    b51 b51Var = new b51(dt7Var2, x83Var3, 4);
                    ra3Var.k0(b51Var);
                    obj2 = b51Var;
                }
                byte b = 0;
                z = false;
                dt7Var = dt7Var2;
                i11 = i9;
                r4a.b((x83) obj2, lu4VarC, false, lq3Var, null, s86VarB, i29.c(1404427155, new ah3(str, b, b), ra3Var), ra3Var, 1572864, 20);
                ra3Var3 = ra3Var;
                ra3Var3.p(false);
            } else {
                i11 = i9;
                z = false;
                ra3Var3 = ra3Var;
                dt7Var = dt7Var2;
                ra3Var3.a0(1917614262);
                ra3Var3.p(false);
            }
            lu4 lu4VarM2 = ze9.m(x79.n(new k74(1.0f, z)), 0.0f, 0.0f, 16.0f, 0.0f, 11);
            Integer numValueOf = Integer.valueOf(R.drawable.ic_edit);
            i07 i07Var2 = jn4.a;
            long j = ((hn4) ra3Var3.j(i07Var2)).a.j;
            long j2 = ((hn4) ra3Var3.j(i07Var2)).a.k;
            s86 s86VarA = t86.a(100);
            boolean z3 = (i11 & 7168) == 2048;
            Object objO2 = ra3Var3.O();
            if (z3 || objO2 == lo8Var) {
                x83Var4 = x83Var;
                objO2 = new xs1(13, x83Var4);
                ra3Var3.k0(objO2);
            } else {
                x83Var4 = x83Var;
            }
            ra3 ra3Var4 = ra3Var3;
            z5a.c(lu4VarM2, numValueOf, str2, j, j2, s86VarA, (x83) objO2, ra3Var4, 0);
            ra3 ra3Var5 = ra3Var4;
            String strC = p6a.c(R.string.accessibility_save, ra3Var5);
            lu4 lu4VarG2 = gf5.g(i > 0, ra3Var5);
            boolean zF = ra3Var5.f(strC);
            Object objO3 = ra3Var5.O();
            Object obj3 = objO3;
            if (zF || objO3 == lo8Var) {
                m5 m5Var = new m5(strC, 16);
                ra3Var5.k0(m5Var);
                obj3 = m5Var;
            }
            lu4 lu4VarB = pk6.b(lu4VarG2, false, (z83) obj3);
            boolean zH2 = ((i11 & 57344) == 16384) | ((i11 & 112) == 32) | ra3Var5.h(dt7Var);
            Object objO4 = ra3Var5.O();
            if (zH2 || objO4 == lo8Var) {
                z2 = true;
                ct2 ct2Var = new ct2(i, (Object) x83Var2, (Object) dt7Var, (int) (true ? 1 : 0));
                ra3Var5.k0(ct2Var);
                obj = ct2Var;
            } else {
                z2 = true;
                obj = objO4;
            }
            cl8.a(lu4VarB, (x83) obj, ra3Var5, 0);
            ra3Var5.p(z2);
            i7 = i10;
            ra3Var2 = ra3Var5;
        } else {
            ra3 ra3Var6 = ra3Var;
            x83Var4 = x83Var;
            ra3Var6.U();
            i7 = i3;
            ra3Var2 = ra3Var6;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final x83 x83Var5 = x83Var4;
            m16VarT.d = new n93() { // from class: bh3
                @Override // defpackage.n93
                public final Object k(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    j2a.a(s70Var, i, i2, x83Var5, x83Var2, i7, x83Var3, str, (ra3) obj4, hv9.j(i4 | 1), i5);
                    return mm7.a;
                }
            };
        }
    }

    public static final sf b() {
        return new sf(new Paint(7));
    }

    public static final Paint c(sf sfVar) {
        if (sfVar == null) {
            uv3.a("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + m26.a(sfVar.getClass()).c());
        }
        return (Paint) sfVar.c;
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SettingsEthernet", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(7.77f, 6.76f, 6.23f, 5.48f);
        bj5VarK.h(0.82f, 12.0f);
        bj5VarK.i(5.41f, 6.52f);
        bj5VarK.i(1.54f, -1.28f);
        bj5VarK.h(3.42f, 12.0f);
        bj5VarK.i(4.35f, -5.24f);
        bj5VarK.c();
        hi0.B(bj5VarK, 7.0f, 13.0f, 2.0f, -2.0f);
        j33.s(bj5VarK, 7.0f, 11.0f, 2.0f);
        hi0.B(bj5VarK, 17.0f, 11.0f, -2.0f, 2.0f);
        uq1.y(bj5VarK, 2.0f, -2.0f, 11.0f, 13.0f);
        bj5VarK.g(2.0f);
        bj5VarK.o(-2.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.c();
        bj5VarK.j(17.77f, 5.48f);
        bj5VarK.i(-1.54f, 1.28f);
        bj5VarK.h(20.58f, 12.0f);
        bj5VarK.i(-4.35f, 5.24f);
        bj5VarK.i(1.54f, 1.28f);
        bj5VarK.h(23.18f, 12.0f);
        bj5VarK.i(-5.41f, -6.52f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
