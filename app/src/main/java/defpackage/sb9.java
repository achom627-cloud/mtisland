package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sb9 {
    public static kt3 a;
    public static kt3 b;

    public static final void a(float f, int i, lu4 lu4Var, a01 a01Var, ra3 ra3Var, int i2) {
        float f2;
        int i3;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        a01Var.getClass();
        ra3Var2.c0(1375825769);
        if ((i2 & 6) == 0) {
            f2 = f;
            i3 = (ra3Var2.c(f2) ? 4 : 2) | i2;
        } else {
            f2 = f;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var2.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var2.f(lu4Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? ra3Var2.f(a01Var) : ra3Var2.h(a01Var) ? 2048 : 1024;
        }
        int i4 = i3;
        if (ra3Var2.R(i4 & 1, (i4 & 1171) != 1170)) {
            oy4 oy4VarF = kw9.f(i, ra3Var2, (i4 >> 3) & 14);
            oy4 oy4VarF2 = kw9.f(346, ra3Var2, 6);
            long jC = a01Var.c(null);
            lu4 lu4VarB = c2a.b(lu4Var, a01Var, null, ra3Var2, (i4 >> 6) & 126, 2);
            qz6 qz6VarB = wj.b(f2, null, null, ra3Var, i4 & 14, 30);
            ui4 ui4VarF = r48.f(jC, ra3Var);
            ji4 ji4Var = (ji4) oy4VarF.getValue();
            ra3Var.b0(683659508);
            if (Float.isInfinite(0.3f) || Float.isNaN(0.3f)) {
                ev2.g("Speed must be a finite number. It is 0.3.");
                return;
            }
            zh4 zh4VarE = t18.e(ra3Var);
            ra3Var.b0(-180606964);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.TRUE);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            ra3Var.p(false);
            ra3Var.b0(-180606834);
            Context context = (Context) ra3Var.j(id.b);
            Matrix matrix = pq7.a;
            float f3 = 0.3f / Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            ra3Var.p(false);
            f79.f(new Object[]{ji4Var, Boolean.TRUE, null, Float.valueOf(f3), Integer.MAX_VALUE}, new xj(zh4VarE, ji4Var, f3, fi4.U, oy4Var, null, 0), ra3Var);
            ra3Var.p(false);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarB);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            ji4 ji4Var2 = (ji4) oy4VarF.getValue();
            xz2 xz2Var = nt6.c;
            boolean zF = ra3Var.f(qz6VarB);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == lo8Var) {
                objO2 = new fq0(qz6VarB, 18);
                ra3Var.k0(objO2);
            }
            q48.b(ji4Var2, (x83) objO2, xz2Var, ui4VarF, ra3Var, 1073742208);
            ji4 ji4Var3 = (ji4) oy4VarF2.getValue();
            boolean zF2 = ra3Var.f(zh4VarE);
            Object objO3 = ra3Var.O();
            if (zF2 || objO3 == lo8Var) {
                objO3 = new nz2(20, zh4VarE);
                ra3Var.k0(objO3);
            }
            q48.b(ji4Var3, (x83) objO3, xz2Var, ui4VarF, ra3Var, 1073742208);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new gt4(f, i, lu4Var, a01Var, i2);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Dining", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(20.0f, 2.0f, 4.0f);
        bj5VarJ.d(2.9f, 2.0f, 2.0f, 2.9f, 2.0f, 4.0f);
        bj5VarJ.o(16.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(16.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(4.0f);
        bj5VarJ.d(22.0f, 2.9f, 21.1f, 2.0f, 20.0f, 2.0f);
        bj5VarJ.c();
        bj5VarJ.j(11.0f, 10.3f);
        bj5VarJ.e(0.0f, 0.93f, -0.64f, 1.71f, -1.5f, 1.93f);
        bj5VarJ.o(6.02f);
        bj5VarJ.d(9.5f, 18.66f, 9.16f, 19.0f, 8.75f, 19.0f);
        bj5VarJ.g(0.0f);
        bj5VarJ.d(8.34f, 19.0f, 8.0f, 18.66f, 8.0f, 18.25f);
        bj5VarJ.o(-6.02f);
        bj5VarJ.e(-0.86f, -0.22f, -1.5f, -1.0f, -1.5f, -1.93f);
        bj5VarJ.n(6.5f);
        bj5VarJ.d(6.5f, 6.22f, 6.72f, 6.0f, 7.0f, 6.0f);
        bj5VarJ.m(0.5f, 0.22f, 0.5f, 0.5f);
        bj5VarJ.n(9.0f);
        bj5VarJ.g(0.75f);
        bj5VarJ.n(6.5f);
        bj5VarJ.e(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        bj5VarJ.m(0.5f, 0.22f, 0.5f, 0.5f);
        bj5VarJ.n(9.0f);
        bj5VarJ.f(10.0f);
        bj5VarJ.n(6.5f);
        bj5VarJ.d(10.0f, 6.22f, 10.23f, 6.0f, 10.5f, 6.0f);
        bj5VarJ.d(10.78f, 6.0f, 11.0f, 6.22f, 11.0f, 6.5f);
        bj5VarJ.n(10.3f);
        bj5VarJ.c();
        bj5VarJ.j(15.58f, 12.59f);
        bj5VarJ.i(-0.08f, 0.03f);
        bj5VarJ.o(5.63f);
        bj5VarJ.e(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        bj5VarJ.g(0.0f);
        bj5VarJ.d(14.34f, 19.0f, 14.0f, 18.66f, 14.0f, 18.25f);
        bj5VarJ.o(-5.63f);
        bj5VarJ.i(-0.08f, -0.04f);
        bj5VarJ.e(-0.97f, -0.47f, -1.67f, -1.7f, -1.67f, -3.18f);
        bj5VarJ.e(0.0f, -1.88f, 1.13f, -3.4f, 2.5f, -3.4f);
        bj5VarJ.e(1.38f, 0.0f, 2.5f, 1.53f, 2.5f, 3.41f);
        bj5VarJ.d(17.25f, 10.89f, 16.55f, 12.12f, 15.58f, 12.59f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.PhotoCamera", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(14.12f, 4.0f, 1.83f, 2.0f);
        bj5VarW.h(20.0f, 6.0f);
        bj5VarW.o(12.0f);
        bj5VarW.h(4.0f, 18.0f);
        bj5VarW.h(4.0f, 6.0f);
        bj5VarW.g(4.05f);
        bj5VarW.i(1.83f, -2.0f);
        bj5VarW.g(4.24f);
        bj5VarW.j(15.0f, 2.0f);
        bj5VarW.h(9.0f, 2.0f);
        bj5VarW.h(7.17f, 4.0f);
        bj5VarW.h(4.0f, 4.0f);
        bj5VarW.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarW.o(12.0f);
        bj5VarW.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarW.g(16.0f);
        bj5VarW.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarW.h(22.0f, 6.0f);
        bj5VarW.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarW.g(-3.17f);
        bj5VarW.h(15.0f, 2.0f);
        bj5VarW.c();
        bj5VarW.j(12.0f, 9.0f);
        bj5VarW.e(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        bj5VarW.m(-1.35f, 3.0f, -3.0f, 3.0f);
        bj5VarW.m(-3.0f, -1.35f, -3.0f, -3.0f);
        bj5VarW.m(1.35f, -3.0f, 3.0f, -3.0f);
        bj5VarW.k(0.0f, -2.0f);
        bj5VarW.e(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        bj5VarW.m(2.24f, 5.0f, 5.0f, 5.0f);
        bj5VarW.m(5.0f, -2.24f, 5.0f, -5.0f);
        bj5VarW.m(-2.24f, -5.0f, -5.0f, -5.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
