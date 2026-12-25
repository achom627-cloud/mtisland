package defpackage;

import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class kq5 {
    public static void A(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static void B(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.h(f, f2);
        bj5Var.o(f3);
        bj5Var.g(f4);
    }

    public static void C(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.c();
        bj5Var.j(f, f2);
        bj5Var.i(f3, f4);
    }

    public static /* synthetic */ String D(int i) {
        switch (i) {
            case 1:
                return "UNKNOWN";
            case 2:
                return "DEFAULT_ONESHOT";
            case 3:
                return "DEFAULT_CONTINUOUS";
            case 4:
                return "AMBIENT_ONESHOT";
            case 5:
                return "AMBIENT_CONTINUOUS";
            case 6:
                return "AMBIENT_TELEPHONY";
            case 7:
                return "FARFIELD_ONESHOT";
            case 8:
                return "FARFIELD_CONTINUOUS";
            case 9:
                return "NATCON_ONESHOT";
            case 10:
                return "HIGH_QUALITY_CONTINUOUS";
            case 11:
                return "BALANCED_CONTINUOUS";
            case 12:
                return "RAMBLE";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String a(int i) {
        if (i == 1) {
            return "bindService";
        }
        if (i == 2) {
            return "bindServiceAsUser";
        }
        if (i == 3) {
            return "DevicePolicyManager.bindDeviceAdminServiceAsUser";
        }
        throw null;
    }

    public static /* synthetic */ int b(int i) {
        switch (i) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 7;
            case 7:
                return 5;
            case 8:
                return 6;
            case 9:
                return 9;
            case 10:
                return 10;
            case 11:
                return 11;
            case 12:
                return 12;
            default:
                throw null;
        }
    }

    public static float c(float f, float f2, float f3, float f4, float f5) {
        return xu9.b((f - f2) / f3, f4, f5);
    }

    public static int d(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int e(int i, int i2, int i3, int i4, int i5) {
        return Math.max(((i * i2) / i3) + i4, i5);
    }

    public static int f(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int g(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static int h(hd7 hd7Var, int i, int i2) {
        return (hd7Var.hashCode() + i) * i2;
    }

    public static bj5 i(float f, float f2, float f3) {
        bj5 bj5Var = new bj5(0);
        bj5Var.j(f, f2);
        bj5Var.o(f3);
        return bj5Var;
    }

    public static j26 j(Object obj) {
        fy9.e(obj);
        return new j26();
    }

    public static String k(int i, int i2, String str, String str2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static String l(int i, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    public static String m(long j, String str, String str2) {
        return str + j + str2;
    }

    public static String n(String str, int i) {
        return str + i;
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String p(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String q(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String r(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static StringBuilder s(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static HashMap t(Class cls, o68 o68Var) {
        HashMap map = new HashMap();
        map.put(cls, o68Var);
        return map;
    }

    public static void u(bj5 bj5Var, float f, float f2, float f3) {
        bj5Var.c();
        bj5Var.j(f, f2);
        bj5Var.o(f3);
    }

    public static void v(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.g(f);
        bj5Var.n(f2);
        bj5Var.c();
        bj5Var.j(f3, f4);
    }

    public static void w(y47 y47Var, w47 w47Var, v47 v47Var, y47 y47Var2, w47 w47Var2) {
        b27 b27Var = z47.e;
        v47Var.a(hu4.f(y47Var, w47Var, b27Var));
        v47Var.a(hu4.f(y47Var2, w47Var2, b27Var));
    }

    public static /* synthetic */ void x(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            b66.j();
            return;
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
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

    public static void y(Integer num, lk lkVar, uz4 uz4Var) {
        num.getClass();
        lkVar.getClass();
        uz4Var.getClass();
    }

    public static /* synthetic */ void z(Object obj) {
        if (obj == null) {
            return;
        }
        e83.s();
    }
}
