package defpackage;

import com.pryshedko.mtisland.R;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dy9 {
    public static kt3 a;

    public static final void a(Set set, x83 x83Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        set.getClass();
        x83Var.getClass();
        z83Var.getClass();
        ra3Var.c0(-594346204);
        int i2 = (ra3Var.f(set) ? 4 : 2) | i | (ra3Var.h(x83Var) ? 32 : 16) | (ra3Var.h(z83Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            boolean z = (i2 & 112) == 32;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new f55(13, x83Var);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(-715955079, new a66(set, x83Var, z83Var), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new a66(set, x83Var, z83Var, i);
        }
    }

    public static final void b(ez ezVar, boolean z, boolean z2, sq1 sq1Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        zf6 zf6Var;
        boolean z3;
        z83 z83Var2 = z83Var;
        ra3Var.c0(-1757992980);
        int i2 = i | (ra3Var.d(ezVar.ordinal()) ? 4 : 2) | (ra3Var.g(z) ? 32 : 16) | (ra3Var.g(z2) ? 256 : 128) | (ra3Var.d(sq1Var.ordinal()) ? 2048 : 1024) | (ra3Var.h(z83Var2) ? 16384 : 8192);
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            int iOrdinal = ezVar.ordinal();
            if (iOrdinal == 0) {
                zf6Var = new zf6(R.drawable.ic_capsule_scale_1_0, R.string.profile_settings_title, dx2.PINK);
            } else if (iOrdinal == 1) {
                zf6Var = new zf6(R.drawable.ic_charging_2, R.string.main_screen_mini_capsule_events, dx2.CYAN);
            } else if (iOrdinal == 2) {
                zf6Var = new zf6(R.drawable.ic_player, R.string.main_screen_dynamic_card_title, dx2.BURGUNDY);
            } else if (iOrdinal == 3) {
                zf6Var = new zf6(R.drawable.ic_tap_gesture, R.string.main_screen_gestures, dx2.ORANGE);
            } else if (iOrdinal == 4) {
                zf6Var = new zf6(R.drawable.ic_notification, R.string.notifications_title, dx2.MINT);
            } else {
                if (iOrdinal != 5) {
                    ev2.m();
                    return;
                }
                zf6Var = new zf6(R.drawable.ic_paint_outline, R.string.backup_section_appearance, dx2.PURPLE);
            }
            zf6 zf6Var2 = zf6Var;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = ln8.e(nt6.f(ze9.m(nt6.c(iu4Var, 1.0f), 16.0f, sq1Var == sq1.V ? 0.0f : 2.0f, 16.0f, 0.0f, 8), st6.n, Float.NaN), sq1Var.U);
            boolean zH = ((i2 & 112) == 32) | ra3Var.h(dt7Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new i71(z, dt7Var, 6);
                ra3Var.k0(objO);
            }
            lu4 lu4VarK = x79.k(lu4VarE, (x83) objO);
            int i3 = i2 & 57344;
            boolean zH2 = ((i2 & 896) == 256) | ra3Var.h(dt7Var) | (i3 == 16384);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == lo8Var) {
                objO2 = new yv2(dt7Var, z83Var2, z2, 4);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarB = u58.b(lu4VarK, z, null, null, (x83) objO2, 14);
            i07 i07Var = jn4.a;
            lu4 lu4VarL = ze9.l(r48.d(lu4VarB, ((hn4) ra3Var.j(i07Var)).a.I, sq1Var.U), 16.0f, 16.0f, 8.0f, 16.0f);
            float f = gn1.a;
            lu4 lu4VarA = s1a.a(lu4VarL, z ? 1.0f : 0.5f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarA);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z4 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z4) {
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
            dx2 dx2Var = zf6Var2.b;
            s4a.b(iu4Var, dx2Var.c(zBooleanValue), dx2Var.a(zBooleanValue), zf6Var2.a, ra3Var, 6);
            lu4 lu4VarK2 = ze9.k(new k74(1.0f, true), 16.0f, 0.0f, 2);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarK2);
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
            nc7.b(p6a.c(zf6Var2.c, ra3Var), null, ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 0, 0, 131066);
            ra3 ra3Var3 = ra3Var;
            if (z) {
                z3 = false;
                ra3Var3.a0(-1297072068);
                ra3Var3.p(false);
            } else {
                ra3Var3.a0(-1297282527);
                nc7.b(p6a.c(R.string.backup_section_missing, ra3Var3), null, ((hn4) ra3Var3.j(i07Var)).a.s, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var3.j(i07Var)).b.l, ra3Var3, 0, 0, 131066);
                ra3Var3 = ra3Var3;
                z3 = false;
                ra3Var3.p(false);
            }
            ra3Var3.p(true);
            boolean zH3 = ra3Var3.h(dt7Var) | (i3 == 16384 ? true : z3);
            Object objO3 = ra3Var3.O();
            if (zH3 || objO3 == lo8Var) {
                z83Var2 = z83Var;
                objO3 = new gl2(dt7Var, z83Var2, 4);
                ra3Var3.k0(objO3);
            } else {
                z83Var2 = z83Var;
            }
            ra3Var2 = ra3Var3;
            f68.a(z2, (z83) objO3, null, z, null, ra3Var2, ((i2 >> 6) & 14) | ((i2 << 6) & 7168), 52);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vu6(ezVar, z, z2, sq1Var, z83Var2, i);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(13.35f, 20.13f);
        bj5VarI.e(-0.76f, 0.69f, -1.93f, 0.69f, -2.69f, -0.01f);
        bj5VarI.i(-0.11f, -0.1f);
        bj5VarI.d(5.3f, 15.27f, 1.87f, 12.16f, 2.0f, 8.28f);
        bj5VarI.e(0.06f, -1.7f, 0.93f, -3.33f, 2.34f, -4.29f);
        bj5VarI.e(2.64f, -1.8f, 5.9f, -0.96f, 7.66f, 1.1f);
        bj5VarI.e(1.76f, -2.06f, 5.02f, -2.91f, 7.66f, -1.1f);
        bj5VarI.e(1.41f, 0.96f, 2.28f, 2.59f, 2.34f, 4.29f);
        bj5VarI.e(0.14f, 3.88f, -3.3f, 6.99f, -8.55f, 11.76f);
        bj5VarI.i(-0.1f, 0.09f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    public static final int d(sg6 sg6Var, int i) {
        int i2;
        int[] iArr = sg6Var.Z;
        int i3 = i + 1;
        int length = sg6Var.Y.length;
        iArr.getClass();
        int i4 = length - 1;
        int i5 = 0;
        while (i5 <= i4) {
            i2 = (i5 + i4) >>> 1;
            int i6 = iArr[i2];
            if (i6 < i3) {
                i5 = i2 + 1;
            } else {
                if (i6 <= i3) {
                    if (i2 >= 0) {
                        return i2;
                    }
                    return ~i2;
                }
                i4 = i2 - 1;
            }
        }
        i2 = (-i5) - 1;
        if (i2 >= 0) {
            return i2;
        }
        return ~i2;
    }
}
