package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sj8 {
    public static final ij1 a = new ij1(-973176017, false, new lj1(4));
    public static kt3 b;

    public static final void a(lu4 lu4Var, sx7 sx7Var, boolean z, zf zfVar, m04 m04Var, x83 x83Var, z83 z83Var, ra3 ra3Var, int i) {
        mo6 mo6Var;
        mo6 mo6Var2;
        iu4 iu4Var;
        float f;
        ra3 ra3Var2 = ra3Var;
        sx7Var.getClass();
        ra3Var2.c0(1379018408);
        int i2 = i | (ra3Var2.f(lu4Var) ? 4 : 2) | (ra3Var2.h(sx7Var) ? 32 : 16) | (ra3Var2.g(z) ? 256 : 128) | (ra3Var2.f(zfVar) ? 2048 : 1024) | (ra3Var2.d(m04Var.ordinal()) ? 16384 : 8192) | (ra3Var2.h(x83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var2.h(z83Var) ? 1048576 : 524288);
        if (ra3Var2.R(i2 & 1, (i2 & 599187) != 599186)) {
            ra3Var2.W();
            if ((i & 1) != 0 && !ra3Var2.A()) {
                ra3Var2.U();
            }
            ra3Var2.q();
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            int iOrdinal = m04Var.ordinal();
            if (iOrdinal == 0) {
                mo6Var = sq1.V.U;
            } else if (iOrdinal == 1) {
                mo6Var = sq1.W.U;
            } else if (iOrdinal == 2) {
                mo6Var = (z ? sq1.W : sq1.X).U;
            } else {
                if (iOrdinal != 3) {
                    ev2.m();
                    return;
                }
                mo6Var = (z ? sq1.V : sq1.Y).U;
            }
            int iOrdinal2 = m04Var.ordinal();
            if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                mo6Var2 = sq1.W.U;
            } else {
                if (iOrdinal2 != 2 && iOrdinal2 != 3) {
                    ev2.m();
                    return;
                }
                mo6Var2 = sq1.X.U;
            }
            mo6 mo6Var3 = mo6Var2;
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            iu4 iu4Var2 = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var2, iu4Var2);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z2 = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z2) {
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
            lu4 lu4VarE = ln8.e(nt6.f(nt6.c(lu4Var, 1.0f), st6.n, Float.NaN), mo6Var);
            v76 v76VarA = k76.a(0L, null, 255);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = hi0.e(ra3Var2);
            }
            nx4 nx4Var = (nx4) objO;
            boolean z3 = (i2 & 458752) == 131072;
            Object objO2 = ra3Var2.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new s1(13, x83Var);
                ra3Var2.k0(objO2);
            }
            lu4 lu4VarJ = ze9.j(r48.d(u58.a(lu4VarE, nx4Var, v76VarA, false, null, (x83) objO2, 28), p58.f(ra3Var2).D, mo6Var), 16.0f, 16.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarJ);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            Drawable drawable = sx7Var.c;
            if (drawable == null) {
                ra3Var2.a0(507498074);
                ra3Var2.p(false);
                iu4Var = iu4Var2;
                f = 1.0f;
            } else {
                ra3Var2.a0(507498075);
                iu4Var = iu4Var2;
                f = 1.0f;
                d4a.a(drawable, g0a.b(ln8.e(nt6.i(iu4Var, st6.m), new ck5(zfVar)), 1.0f, 1.0f), ra3Var2);
                ra3Var2.p(false);
            }
            lu4 lu4VarC = hi0.c(f, nt6.c(ze9.k(iu4Var, 16.0f, 0.0f, 2), f), true);
            hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var2, 0);
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarC);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, hh1VarA2);
            t58.e(xj1Var2, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD3);
            iu4 iu4Var3 = iu4Var;
            nc7.b(sx7Var.b, nt6.p(iu4Var, 3), p58.f(ra3Var2).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).k, ra3Var2, 48, 0, 131064);
            lu4 lu4VarM = ze9.m(nt6.p(iu4Var3, 3), 0.0f, 4.0f, 0.0f, 0.0f, 13);
            nc7.b(sx7Var.a, lu4VarM, p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 1, 0, p58.g(ra3Var).k, ra3Var, 1572864, 24576, 114616);
            ra3Var.p(true);
            qz6 qz6VarB = wj.b(z ? 0.0f : 180.0f, null, null, ra3Var, 0, 30);
            lu4 lu4VarD4 = r48.d(ln8.e(nt6.k(iu4Var3, 40.0f, 24.0f), t86.a(100)), p58.f(ra3Var).h, ej9.a);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode4 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL4 = ra3Var.l();
            lu4 lu4VarD5 = x29.d(ra3Var, lu4VarD4);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL4);
            hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD5);
            uq3.a(no8.e(R.drawable.ic_move_up, ra3Var, 6), null, ny9.d(nt6.q(iu4Var3, 3), ((Number) qz6VarB.getValue()).floatValue()), p58.f(ra3Var).i, ra3Var, 48, 0);
            ra3Var.p(true);
            ra3Var.p(true);
            do4.b(ih1.a, z, null, null, null, null, i29.c(1039630326, new e01(mo6Var3, sx7Var, dt7Var, z83Var, 4), ra3Var), ra3Var, 1572870 | ((i2 >> 3) & 112), 30);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new kn(lu4Var, sx7Var, z, zfVar, m04Var, x83Var, z83Var, i, 2);
        }
    }

    public static final Activity b(Context context) {
        context.getClass();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        baseContext.getClass();
        return b(baseContext);
    }

    public static final float c(long j, vd5 vd5Var) {
        vd5Var.getClass();
        int iOrdinal = vd5Var.ordinal();
        if (iOrdinal == 0) {
            return p95.f(j);
        }
        if (iOrdinal == 1) {
            return p95.e(j);
        }
        ev2.m();
        return 0.0f;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.MicOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(10.8f, 4.9f);
        bj5VarI.e(0.0f, -0.66f, 0.54f, -1.2f, 1.2f, -1.2f);
        bj5VarI.m(1.2f, 0.54f, 1.2f, 1.2f);
        bj5VarI.i(-0.01f, 3.91f);
        bj5VarI.h(15.0f, 10.6f);
        bj5VarI.n(5.0f);
        bj5VarI.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        bj5VarI.e(-1.54f, 0.0f, -2.79f, 1.16f, -2.96f, 2.65f);
        bj5VarI.i(1.76f, 1.76f);
        bj5VarI.n(4.9f);
        bj5VarI.c();
        bj5VarI.j(19.0f, 11.0f);
        bj5VarI.g(-1.7f);
        bj5VarI.e(0.0f, 0.58f, -0.1f, 1.13f, -0.27f, 1.64f);
        bj5VarI.i(1.27f, 1.27f);
        bj5VarI.e(0.44f, -0.88f, 0.7f, -1.87f, 0.7f, -2.91f);
        hi0.y(bj5VarI, 4.41f, 2.86f, 3.0f, 4.27f);
        bj5VarI.i(6.0f, 6.0f);
        bj5VarI.n(11.0f);
        bj5VarI.e(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarI.e(0.23f, 0.0f, 0.44f, -0.03f, 0.65f, -0.08f);
        bj5VarI.i(1.66f, 1.66f);
        bj5VarI.e(-0.71f, 0.33f, -1.5f, 0.52f, -2.31f, 0.52f);
        bj5VarI.e(-2.76f, 0.0f, -5.3f, -2.1f, -5.3f, -5.1f);
        bj5VarI.f(5.0f);
        bj5VarI.e(0.0f, 3.41f, 2.72f, 6.23f, 6.0f, 6.72f);
        bj5VarI.n(21.0f);
        bj5VarI.g(2.0f);
        bj5VarI.o(-3.28f);
        bj5VarI.e(0.91f, -0.13f, 1.77f, -0.45f, 2.55f, -0.9f);
        bj5VarI.i(4.2f, 4.2f);
        j33.x(bj5VarI, 1.41f, -1.41f, 4.41f, 2.86f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
