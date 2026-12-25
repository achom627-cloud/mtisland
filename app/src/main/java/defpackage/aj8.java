package defpackage;

import android.graphics.drawable.Drawable;
import com.pryshedko.mtisland.R;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aj8 {
    public static final ij1 a = new ij1(-1104060618, false, new yj1(1));
    public static kt3 b;

    public static final void a(ex7 ex7Var, x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        int i2;
        float f;
        String strC;
        ex7 ex7Var2 = ex7Var;
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var2.c0(-298891420);
        int i3 = i | (ra3Var2.h(ex7Var2) ? 4 : 2) | (ra3Var2.h(x83Var) ? 32 : 16) | (ra3Var2.h(x83Var2) ? 256 : 128);
        if (ra3Var2.R(i3 & 1, (i3 & 147) != 146)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var2.k(e04Var);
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
            lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 16.0f, 22.0f, 16.0f, 0.0f, 8);
            boolean z2 = (i3 & 112) == 32;
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new s1(11, x83Var);
                ra3Var2.k0(objO);
            }
            oz3.a(lu4VarM, R.string.choose_widget, (x83) objO, ra3Var2, 3072);
            lu4 lu4VarD2 = r48.d(ln8.e(nt6.f(ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f), st6.c, Float.NaN), sq1.Y.U), p58.f(ra3Var2).D, sq1.V.U);
            boolean z3 = (i3 & 896) == 256;
            Object objO2 = ra3Var2.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new s1(12, x83Var2);
                ra3Var2.k0(objO2);
            }
            lu4 lu4VarB = u58.b(lu4VarD2, false, null, null, (x83) objO2, 15);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarB);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD3);
            lu4 lu4VarM2 = ze9.m(iu4Var, 16.0f, 16.0f, 0.0f, 16.0f, 4);
            a30 a30Var = ro3.f0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 48);
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarM2);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD4);
            if (ex7Var != null) {
                ex7Var2 = ex7Var;
                Object obj = ex7Var2.k;
                ra3Var2.a0(512223991);
                boolean zF = ra3Var2.f(obj);
                Object objO3 = ra3Var2.O();
                if (zF || objO3 == lo8Var) {
                    ra3Var2.k0(obj);
                } else {
                    obj = objO3;
                }
                f = 1.0f;
                d4a.a((Drawable) obj, g0a.b(ln8.e(nt6.i(iu4Var, st6.m), t86.a), 1.0f, 1.0f), ra3Var2);
                i2 = 0;
                ra3Var2.p(false);
            } else {
                i2 = 0;
                f = 1.0f;
                ex7Var2 = ex7Var;
                ra3Var2.a0(512691998);
                ra3Var2.p(false);
            }
            lu4 lu4VarK = ze9.k(nt6.p(new k74(f, true), 3), 16.0f, 0.0f, 2);
            hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var2, i2);
            int iHashCode4 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL4 = ra3Var2.l();
            lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarK);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, hh1VarA2);
            t58.e(xj1Var2, ra3Var2, qk5VarL4);
            hi0.r(iHashCode4, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD5);
            lu4 lu4VarP2 = nt6.p(iu4Var, 3);
            if (ex7Var2 == null) {
                ra3Var2.a0(510283508);
                strC = p6a.c(R.string.choose_widget, ra3Var2);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(510285109);
                ra3Var2.p(false);
                strC = ex7Var2.a;
            }
            nc7.b(strC, lu4VarP2, p58.f(ra3Var2).q, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, p58.g(ra3Var2).k, ra3Var, 48, 24960, 110584);
            ra3Var2 = ra3Var;
            if ((ex7Var2 != null ? ex7Var2.b : null) != null) {
                ra3Var2.a0(-1360697646);
                lu4 lu4VarM3 = ze9.m(nt6.p(iu4Var, 3), 0.0f, 4.0f, 0.0f, 0.0f, 13);
                nc7.b(ex7Var2.b, lu4VarM3, p58.f(ra3Var2).s, null, 0L, n63.a0, null, 0L, null, 0L, 2, false, 1, 0, p58.g(ra3Var2).k, ra3Var, 1572864, 24960, 110520);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-1360172940);
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            lu4 lu4VarR = nt6.r(nt6.p(iu4Var, 3));
            f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var2, 48);
            int iHashCode5 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL5 = ra3Var2.l();
            lu4 lu4VarD6 = x29.d(ra3Var2, lu4VarR);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA2);
            t58.e(xj1Var2, ra3Var2, qk5VarL5);
            hi0.r(iHashCode5, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD6);
            m7a.h0.n(ln8.e(nt6.n(nt6.e(iu4Var, 40.0f), 2.0f), t86.a(100)), 0.0f, p58.f(ra3Var2).B, ra3Var2, 3072);
            uq3.a(no8.e(R.drawable.ic_move_right, ra3Var2, 6), null, ze9.k(iu4Var, 16.0f, 0.0f, 2), p58.f(ra3Var2).B, ra3Var2, 432, 0);
            ra3Var2.p(true);
            ra3Var2.p(true);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(i, 16, ex7Var2, x83Var, x83Var2);
        }
    }

    public static final String b(d90 d90Var, long j) throws EOFException {
        if (j == 0) {
            return "";
        }
        mg6 mg6Var = d90Var.U;
        if (mg6Var == null) {
            ev2.r("Unreacheable");
            return null;
        }
        if (mg6Var.b() < j) {
            byte[] bArrC = g5a.c(d90Var, (int) j);
            return c69.c(bArrC, 0, bArrC.length);
        }
        byte[] bArr = mg6Var.a;
        int i = mg6Var.b;
        String strC = c69.c(bArr, i, Math.min(mg6Var.c, ((int) j) + i));
        d90Var.skip(j);
        return strC;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.MicOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(15.0f, 10.6f, 15.0f, 5.0f);
        bj5VarK.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        bj5VarK.e(-1.54f, 0.0f, -2.79f, 1.16f, -2.96f, 2.65f);
        hi0.z(bj5VarK, 15.0f, 10.6f, 18.08f, 11.0f);
        bj5VarK.e(-0.41f, 0.0f, -0.77f, 0.3f, -0.83f, 0.71f);
        bj5VarK.e(-0.05f, 0.32f, -0.12f, 0.64f, -0.22f, 0.93f);
        bj5VarK.i(1.27f, 1.27f);
        bj5VarK.e(0.3f, -0.6f, 0.52f, -1.25f, 0.63f, -1.94f);
        bj5VarK.e(0.07f, -0.51f, -0.33f, -0.97f, -0.85f, -0.97f);
        bj5VarK.c();
        bj5VarK.j(3.71f, 3.56f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarK.h(9.0f, 10.27f);
        bj5VarK.o(0.43f);
        bj5VarK.e(0.0f, 1.19f, 0.6f, 2.32f, 1.63f, 2.91f);
        bj5VarK.e(0.75f, 0.43f, 1.41f, 0.44f, 2.02f, 0.31f);
        bj5VarK.i(1.66f, 1.66f);
        bj5VarK.e(-0.71f, 0.33f, -1.5f, 0.52f, -2.31f, 0.52f);
        bj5VarK.e(-2.54f, 0.0f, -4.88f, -1.77f, -5.25f, -4.39f);
        bj5VarK.e(-0.06f, -0.41f, -0.42f, -0.71f, -0.83f, -0.71f);
        bj5VarK.e(-0.52f, 0.0f, -0.92f, 0.46f, -0.85f, 0.97f);
        bj5VarK.e(0.46f, 2.96f, 2.96f, 5.3f, 5.93f, 5.75f);
        bj5VarK.h(11.0f, 20.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.o(-2.28f);
        bj5VarK.e(0.91f, -0.13f, 1.77f, -0.45f, 2.55f, -0.9f);
        bj5VarK.i(3.49f, 3.49f);
        bj5VarK.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarK.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarK.h(5.12f, 3.56f);
        bj5VarK.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
