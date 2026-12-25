package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e3a {
    public static kt3 a;

    public static final void a(boolean z, int i, String str, ra3 ra3Var, int i2) {
        String str2;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(79125773);
        int i3 = i2 | (ra3Var2.g(z) ? 4 : 2) | (ra3Var2.d(R.string.notification_materialpods_not_installed) ? 32 : 16) | (ra3Var2.d(i) ? 256 : 128);
        if (ra3Var2.R(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z2 = !z;
            Context context = (Context) ra3Var2.j(id.b);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            str2 = str;
            do4.b(ih1.a, z2, x79.e(iu4Var, 22.0f, 0.0f, 0.0f, ra3Var2, 14), null, null, null, i29.c(302404315, new v4(i, context, str2), ra3Var2), ra3Var, 1572870, 28);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            str2 = str;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new tq(z, i, str2, i2, 0);
        }
    }

    public static final zf b(long j, long j2, float f, float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        int i = (int) (j2 >> 32);
        float fIntBitsToFloat3 = Float.intBitsToFloat(i) + fIntBitsToFloat;
        int i2 = (int) (j2 & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2) + fIntBitsToFloat2;
        float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f;
        float fB = xu9.b(f, 0.0f, fMin);
        if (fB <= 0.0f) {
            zf zfVarA = bg.a();
            zf.b(zfVarA, nv9.c(j, j2));
            return zfVarA;
        }
        float fB2 = xu9.b(f2, 0.0f, 1.0f);
        float f3 = (fMin / fB) - 1.0f;
        float f4 = f3 >= 0.0f ? f3 : 0.0f;
        if (fB2 > f4) {
            fB2 = f4;
        }
        rv6 rv6Var = new rv6(fB, fB2);
        zf zfVarA2 = bg.a();
        float f5 = rv6Var.b;
        float f6 = fIntBitsToFloat + f5;
        zfVarA2.i(f6, fIntBitsToFloat2);
        zfVarA2.h(fIntBitsToFloat3 - f5, fIntBitsToFloat2);
        rv6Var.a(zfVarA2, fIntBitsToFloat3, fIntBitsToFloat2, 1.0f, 0.0f, 0.0f, 1.0f);
        zfVarA2.h(fIntBitsToFloat3, fIntBitsToFloat4 - f5);
        rv6Var.a(zfVarA2, fIntBitsToFloat3, fIntBitsToFloat4, 0.0f, 1.0f, -1.0f, 0.0f);
        zfVarA2.h(f6, fIntBitsToFloat4);
        rv6Var.a(zfVarA2, fIntBitsToFloat, fIntBitsToFloat4, -1.0f, 0.0f, 0.0f, -1.0f);
        zfVarA2.h(fIntBitsToFloat, fIntBitsToFloat2 + f5);
        rv6Var.a(zfVarA2, fIntBitsToFloat, fIntBitsToFloat2, 0.0f, -1.0f, 1.0f, 0.0f);
        zfVarA2.e();
        return zfVarA2;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Headphones", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 3.0f);
        bj5VarI.e(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        bj5VarI.o(7.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(4.0f);
        bj5VarI.o(-8.0f);
        bj5VarI.f(5.0f);
        bj5VarI.o(-1.0f);
        bj5VarI.e(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        bj5VarI.m(7.0f, 3.13f, 7.0f, 7.0f);
        bj5VarI.o(1.0f);
        bj5VarI.g(-4.0f);
        bj5VarI.o(8.0f);
        bj5VarI.g(4.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.o(-7.0f);
        bj5VarI.d(21.0f, 7.03f, 16.97f, 3.0f, 12.0f, 3.0f);
        bj5VarI.c();
        bj5VarI.j(7.0f, 15.0f);
        bj5VarI.o(4.0f);
        bj5VarI.f(5.0f);
        bj5VarI.o(-4.0f);
        bj5VarI.f(7.0f);
        bj5VarI.c();
        bj5VarI.j(19.0f, 19.0f);
        bj5VarI.g(-2.0f);
        bj5VarI.o(-4.0f);
        bj5VarI.g(2.0f);
        bj5VarI.n(19.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
