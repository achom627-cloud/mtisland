package defpackage;

import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n18 {
    public static final TimeZone a;
    public static final String b;

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        timeZone.getClass();
        a = timeZone;
        String strO = r27.O("okhttp3.", z95.class.getName());
        if (r27.z(strO, "Client")) {
            strO = strO.substring(0, strO.length() - "Client".length());
        }
        b = strO;
    }

    public static final boolean a(op3 op3Var, op3 op3Var2) {
        op3Var.getClass();
        op3Var2.getClass();
        return oz3.d(op3Var.d, op3Var2.d) && op3Var.e == op3Var2.e && oz3.d(op3Var.a, op3Var2.a);
    }

    public static final int b(long j) {
        TimeUnit.MILLISECONDS.getClass();
        if (j < 0) {
            e83.f("timeout".concat(" < 0"));
            return 0;
        }
        if (j > 2147483647L) {
            ev2.g("timeout".concat(" too large"));
            return 0;
        }
        if (j != 0 || j <= 0) {
            return (int) j;
        }
        ev2.g("timeout".concat(" too small"));
        return 0;
    }

    public static final void c(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!oz3.d(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    public static final String d(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final long e(w56 w56Var) {
        String strB = w56Var.Z.b("Content-Length");
        if (strB == null) {
            return -1L;
        }
        byte[] bArr = l18.a;
        try {
            return Long.parseLong(strB);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final boolean f(ix6 ix6Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jC = ix6Var.j().e() ? ix6Var.j().c() - jNanoTime : Long.MAX_VALUE;
        ix6Var.j().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            c90 c90Var = new c90();
            while (ix6Var.K(8192L, c90Var) != -1) {
                c90Var.g();
            }
            if (jC == Long.MAX_VALUE) {
                ix6Var.j().a();
                return true;
            }
            ix6Var.j().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                ix6Var.j().a();
                return false;
            }
            ix6Var.j().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                ix6Var.j().a();
            } else {
                ix6Var.j().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final gj3 g(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bj3 bj3Var = (bj3) it.next();
            ic0 ic0Var = bj3Var.a;
            ic0 ic0Var2 = bj3Var.b;
            String strS = ic0Var.s();
            String strS2 = ic0Var2.s();
            arrayList.add(strS);
            arrayList.add(r27.Z(strS2).toString());
        }
        return new gj3((String[]) arrayList.toArray(new String[0]));
    }

    public static final String h(op3 op3Var, boolean z) {
        int i;
        op3Var.getClass();
        int i2 = op3Var.e;
        String strI = op3Var.d;
        if (r27.w(strI, ":", false)) {
            strI = uq1.i(']', "[", strI);
        }
        if (!z) {
            String str = op3Var.a;
            str.getClass();
            if (str.equals("http")) {
                i = 80;
            } else {
                i = str.equals("https") ? 443 : -1;
            }
            if (i2 == i) {
                return strI;
            }
        }
        return strI + ':' + i2;
    }

    public static final List i(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return kr2.U;
        }
        if (list.size() == 1) {
            List listSingletonList = Collections.singletonList(list.get(0));
            listSingletonList.getClass();
            return listSingletonList;
        }
        Object[] array = list.toArray();
        array.getClass();
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(listAsList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final List j(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return kr2.U;
        }
        if (objArr.length == 1) {
            List listSingletonList = Collections.singletonList(objArr[0]);
            listSingletonList.getClass();
            return listSingletonList;
        }
        List listUnmodifiableList = Collections.unmodifiableList(bt.d((Object[]) objArr.clone()));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }
}
