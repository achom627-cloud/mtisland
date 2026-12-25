package defpackage;

import com.pryshedko.mtisland.R;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oz3 {
    public static final si a = new si();
    public static final /* synthetic */ int b = 0;
    public static kt3 c;

    public static final void a(lu4 lu4Var, int i, x83 x83Var, ra3 ra3Var, int i2) {
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        x83Var.getClass();
        ra3Var2.c0(1487596376);
        int i3 = i2 | (ra3Var2.f(lu4Var) ? 4 : 2) | (ra3Var2.d(i) ? 32 : 16) | (ra3Var2.d(R.string.dialog_guide_title) ? 256 : 128) | (ra3Var2.h(x83Var) ? 16384 : 8192);
        if (ra3Var2.R(i3 & 1, (i3 & 9363) != 9362)) {
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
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
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD2 = x29.d(ra3Var2, iu4Var);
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
            lu4 lu4VarP = nt6.p(ze9.m(g96.b(iu4Var, 1.0f), 8.0f, 0.0f, 0.0f, 0.0f, 14), 2);
            String strC = p6a.c(i, ra3Var2);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarP, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            do4.e(true, null, mn1.s, mn1.t, null, i29.c(402466058, new kq0(15, x83Var), ra3Var2), ra3Var2, 1572918, 18);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new h31(i, i2, 2, x83Var, lu4Var);
        }
    }

    public static final void b(zt7 zt7Var, u64 u64Var) {
        long jT = ((bw3) u64Var.z0.d).T(0L);
        int iRound = Math.round(Float.intBitsToFloat((int) (jT >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jT & 4294967295L)));
        zt7Var.layout(iRound, iRound2, zt7Var.getMeasuredWidth() + iRound, zt7Var.getMeasuredHeight() + iRound2);
    }

    public static boolean c(float f, Float f2) {
        return f2 != null && f == f2.floatValue();
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int e(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static int f(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static final kt3 g() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Looks5", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(19.0f, 3.0f, 5.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(14.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(21.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        uq1.t(bj5VarK, 14.0f, 9.0f, -3.0f, 2.0f);
        bj5VarK.g(2.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.e(0.0f, 1.11f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarK.g(-3.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(3.0f);
        bj5VarK.o(-2.0f);
        bj5VarK.g(-3.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.h(9.0f, 8.0f);
        bj5VarK.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(4.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static void h(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static void i(String str) {
        ii1 ii1Var = new ii1(kq5.o("lateinit property ", str, " has not been initialized"));
        h(ii1Var, oz3.class.getName());
        throw ii1Var;
    }
}
