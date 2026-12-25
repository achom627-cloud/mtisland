package defpackage;

import android.os.SystemClock;
import android.os.Trace;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class uq1 implements je0 {
    public static final /* synthetic */ int[] U = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138, 139, 140, 141, 142, 143, 144, 145, 146};

    public static void A(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.h(f, f2);
        bj5Var.g(f3);
        bj5Var.o(f4);
        bj5Var.c();
    }

    public static void B(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.h(f, f2);
        bj5Var.g(f3);
        bj5Var.o(f4);
    }

    public static void C(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.g(f);
        bj5Var.h(f2, f3);
        bj5Var.g(f4);
    }

    public static /* synthetic */ int D(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] E(int i) {
        int[] iArr = new int[i];
        System.arraycopy(U, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ boolean a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static float b(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static int c(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int d(List list, int i, int i2) {
        return (list.hashCode() + i) * i2;
    }

    public static long e(long j) {
        Trace.endSection();
        return SystemClock.elapsedRealtimeNanos() - j;
    }

    public static ii1 f(String str) {
        vv3.c(str);
        return new ii1();
    }

    public static ClassCastException g(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static ClassCastException h(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String i(char c, String str, String str2) {
        return str + str2 + c;
    }

    public static String j(String str, float f, String str2) {
        return str + f + str2;
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static String l(Object[] objArr, int i, Locale locale, String str, StringBuilder sb) {
        sb.append(String.format(locale, str, Arrays.copyOf(objArr, i)));
        return sb.toString();
    }

    public static StringBuilder m(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder n(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder o(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static Map p(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static void q(w80 w80Var, rv2 rv2Var) {
        w80Var.b(w80Var.c(rv2Var).e());
    }

    public static void r(ic1 ic1Var, long j) {
        ic1Var.q().j();
        ic1Var.H(j);
    }

    public static void s(ra3 ra3Var, boolean z, boolean z2, boolean z3) {
        ra3Var.p(z);
        ra3Var.p(z2);
        ra3Var.p(z3);
    }

    public static void t(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.c();
        bj5Var.j(f, f2);
        bj5Var.g(f3);
        bj5Var.o(f4);
    }

    public static /* synthetic */ void u(Object obj) throws Exception {
        boolean zIsTerminated;
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (!(obj instanceof ExecutorService)) {
            b66.j();
            return;
        }
        ExecutorService executorService = (ExecutorService) obj;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void v(String str, ei1 ei1Var) {
        ei1Var.y0(new k30(str));
    }

    public static float x(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }

    public static void y(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.g(f);
        bj5Var.o(f2);
        bj5Var.c();
        bj5Var.j(f3, f4);
    }

    public static float z(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }
}
