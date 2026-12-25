package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b59 {
    public static final ij1 a = new ij1(880137518, false, new uj1(28));
    public static final ij1 b = new ij1(990497520, false, new uj1(29));
    public static kt3 c;

    public static final void a(long j, long j2, x83 x83Var, x83 x83Var2, x83 x83Var3, ra3 ra3Var, int i) {
        int i2;
        int i3;
        e04 e04Var;
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var2.c0(-441283539);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.e(j2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.h(x83Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var2.h(x83Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var2.h(x83Var3) ? 16384 : 8192;
        }
        if (ra3Var2.R(i2 & 1, (i2 & 9363) != 9362)) {
            String strC = p6a.c(R.string.gesture_action_capsule_notes, ra3Var2);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(iu4Var, 16.0f, 22.0f, 16.0f, 0.0f, 8);
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarM);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var2 = u64.M0;
            if (z) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            a30 a30Var = ro3.e0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarP);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            nc7.b(strC, ze9.m(nt6.p(g96.b(iu4Var, 1.0f), 3), 8.0f, 0.0f, 0.0f, 0.0f, 14), p58.f(ra3Var2).a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).h, ra3Var, 0, 0, 131064);
            lu4 lu4VarE = ln8.e(nt6.r(ze9.m(iu4Var, 0.0f, 0.0f, 0.0f, 0.0f, 11)), t86.a(100));
            a30 a30Var2 = ro3.f0;
            lu4 lu4VarP2 = nt6.p(lu4VarE, 2);
            boolean z2 = (i2 & 7168) == 2048;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new f55(0, x83Var2);
                ra3Var.k0(objO);
            }
            nc7.b(p6a.c(R.string.dialog_guide_title, ra3Var), ze9.k(w2a.c(lu4VarP2, (x83) objO, ra3Var), 8.0f, 0.0f, 2), p58.f(ra3Var).f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).h, ra3Var, 0, 0, 131064);
            ra3Var.p(true);
            lu4 lu4VarF = nt6.f(nt6.c(ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13), 1.0f), 88.0f, Float.NaN);
            s86 s86Var = lk4.a;
            lu4VarF.getClass();
            x83Var3.getClass();
            lu4 lu4VarD3 = r48.d(ln8.e(j89.b(lu4VarF, new cq0(3, x83Var3)), t86.b(20.0f)), p58.f(ra3Var).D, ej9.a);
            boolean z3 = (i2 & 896) == 256;
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                i3 = 1;
                objO2 = new f55(1, x83Var);
                ra3Var.k0(objO2);
            } else {
                i3 = 1;
            }
            lu4 lu4VarK = ze9.k(u58.b(lu4VarD3, false, null, null, (x83) objO2, 15), 0.0f, 16.0f, i3);
            boolean zF = ra3Var.f(strC);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == lo8Var) {
                objO3 = new m5(strC, 24);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarB = pk6.b(lu4VarK, false, (z83) objO3);
            f96 f96VarA2 = e96.a(isVar, a30Var2, ra3Var, 48);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, lu4VarB);
            ra3Var.e0();
            if (ra3Var.S) {
                e04Var = e04Var2;
                ra3Var.k(e04Var);
            } else {
                e04Var = e04Var2;
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD4);
            lu4 lu4VarD5 = r48.d(nt6.i(ze9.l(iu4Var, 32.0f, 16.0f, 24.0f, 16.0f), st6.x), j2, sq1.Z.U);
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = new i35(17);
                ra3Var.k0(objO4);
            }
            lu4 lu4VarA = pk6.a(lu4VarD5, (z83) objO4);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode4 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL4 = ra3Var.l();
            lu4 lu4VarD6 = x29.d(ra3Var, lu4VarA);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL4);
            hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD6);
            e04 e04Var3 = e04Var;
            uq3.a(no8.e(R.drawable.ic_note_list, ra3Var, 6), null, null, j, ra3Var, ((i2 << 9) & 7168) | 48, 4);
            ra3Var.p(true);
            lu4 lu4VarB2 = g96.b(nt6.p(ze9.m(iu4Var, 0.0f, 0.0f, 24.0f, 0.0f, 11), 3), 1.0f);
            hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var, 0);
            int iHashCode5 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL5 = ra3Var.l();
            lu4 lu4VarD7 = x29.d(ra3Var, lu4VarB2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var3);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL5);
            hi0.r(iHashCode5, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD7);
            nc7.b(p6a.c(R.string.notes_tab_title, ra3Var), null, p58.f(ra3Var).z, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).h, ra3Var, 0, 0, 131066);
            lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13);
            nc7.b(p6a.c(R.string.capsule_notes_block_description, ra3Var), lu4VarM2, p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            lu4 lu4VarR = nt6.r(nt6.b(iu4Var, 1.0f));
            f96 f96VarA3 = e96.a(isVar, a30Var2, ra3Var2, 48);
            int iHashCode6 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL6 = ra3Var2.l();
            lu4 lu4VarD8 = x29.d(ra3Var2, lu4VarR);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var3);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA3);
            t58.e(xj1Var2, ra3Var2, qk5VarL6);
            hi0.r(iHashCode6, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD8);
            m7a.h0.n(ln8.e(nt6.n(nt6.e(iu4Var, 40.0f), 2.0f), t86.a(100)), 0.0f, p58.f(ra3Var2).B, ra3Var2, 3072);
            uq3.a(no8.e(R.drawable.ic_move_right, ra3Var2, 6), null, ze9.k(iu4Var, 16.0f, 0.0f, 2), p58.f(ra3Var2).B, ra3Var2, 432, 0);
            uq1.s(ra3Var2, true, true, true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xe4(j, j2, x83Var, x83Var2, x83Var3, i);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.ContentPaste", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(19.0f, 2.0f, -4.18f);
        bj5VarV.d(14.4f, 0.84f, 13.3f, 0.0f, 12.0f, 0.0f);
        bj5VarV.l(9.6f, 0.84f, 9.18f, 2.0f);
        bj5VarV.h(5.0f, 2.0f);
        bj5VarV.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarV.o(16.0f);
        bj5VarV.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarV.g(14.0f);
        bj5VarV.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarV.h(21.0f, 4.0f);
        bj5VarV.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarV.c();
        bj5VarV.j(12.0f, 2.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarV.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarV.m(-1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarV.m(0.45f, -1.0f, 1.0f, -1.0f);
        hi0.y(bj5VarV, 19.0f, 20.0f, 5.0f, 20.0f);
        uq1.B(bj5VarV, 5.0f, 4.0f, 2.0f, 3.0f);
        uq1.C(bj5VarV, 10.0f, 17.0f, 4.0f, 2.0f);
        bj5VarV.o(16.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static void c(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 35) {
            window.setDecorFitsSystemWindows(z);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-257) : systemUiVisibility | 256);
        window.setDecorFitsSystemWindows(z);
    }
}
