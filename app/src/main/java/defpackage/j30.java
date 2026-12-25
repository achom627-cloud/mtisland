package defpackage;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j30 {
    public final /* synthetic */ int a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;

    public j30(int i) {
        this.a = i;
        switch (i) {
            case 2:
                this.c = new Object();
                this.e = new ArrayList();
                this.d = new ArrayList();
                this.b = true;
                break;
            case 5:
                this.c = new Object();
                this.d = new ArrayDeque();
                this.e = new AtomicReference();
                break;
        }
    }

    public static void a(ps4[][][] ps4VarArr, int i, ps4 ps4Var) {
        ps4[] ps4VarArr2 = ps4VarArr[i + ps4Var.d][ps4Var.c];
        gu4 gu4Var = ps4Var.a;
        int iOrdinal = gu4Var.ordinal();
        char c = 2;
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                c = 1;
            } else if (iOrdinal == 4) {
                c = 3;
            } else {
                if (iOrdinal != 6) {
                    e83.z(gu4Var, "Illegal mode ");
                    return;
                }
                c = 0;
            }
        }
        ps4 ps4Var2 = ps4VarArr2[c];
        if (ps4Var2 == null || ps4Var2.f > ps4Var.f) {
            ps4VarArr2[c] = ps4Var;
        }
    }

    public static boolean c(gu4 gu4Var, char c) {
        int iOrdinal = gu4Var.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                if ((c < '`' ? ur2.a[c] : -1) == -1) {
                    return false;
                }
            } else if (iOrdinal != 4) {
                if (iOrdinal != 6) {
                    return false;
                }
                return ur2.c(String.valueOf(c));
            }
        } else if (c < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public static us7 g(int i) {
        int iD = uq1.D(i);
        if (iD != 0) {
            return iD != 1 ? us7.a(40) : us7.a(26);
        }
        return us7.a(9);
    }

    public void b(us7 us7Var, ps4[][][] ps4VarArr, int i, ps4 ps4Var) {
        int i2;
        String str = (String) this.c;
        jm2 jm2Var = (jm2) this.d;
        int length = jm2Var.a.length;
        int i3 = jm2Var.b;
        if (i3 < 0 || !jm2Var.a(str.charAt(i), i3)) {
            i3 = 0;
        } else {
            length = i3 + 1;
        }
        int i4 = length;
        for (int i5 = i3; i5 < i4; i5++) {
            if (jm2Var.a(str.charAt(i), i5)) {
                a(ps4VarArr, i, new ps4(this, gu4.BYTE, i, i5, 1, ps4Var, us7Var));
            }
        }
        char cCharAt = str.charAt(i);
        gu4 gu4Var = gu4.KANJI;
        if (c(gu4Var, cCharAt)) {
            a(ps4VarArr, i, new ps4(this, gu4Var, i, 0, 1, ps4Var, us7Var));
        }
        int length2 = str.length();
        char cCharAt2 = str.charAt(i);
        gu4 gu4Var2 = gu4.ALPHANUMERIC;
        int i6 = 2;
        if (c(gu4Var2, cCharAt2)) {
            int i7 = i + 1;
            a(ps4VarArr, i, new ps4(this, gu4Var2, i, 0, (i7 >= length2 || !c(gu4Var2, str.charAt(i7))) ? 1 : 2, ps4Var, us7Var));
        }
        char cCharAt3 = str.charAt(i);
        gu4 gu4Var3 = gu4.NUMERIC;
        if (c(gu4Var3, cCharAt3)) {
            int i8 = i + 1;
            if (i8 >= length2 || !c(gu4Var3, str.charAt(i8))) {
                i2 = 1;
            } else {
                int i9 = i + 2;
                if (i9 < length2 && c(gu4Var3, str.charAt(i9))) {
                    i6 = 3;
                }
                i2 = i6;
            }
            a(ps4VarArr, i, new ps4(this, gu4Var3, i, 0, i2, ps4Var, us7Var));
        }
    }

    public void d(boolean z) {
        se2 se2Var = (se2) this.e;
        synchronized (se2Var.b0) {
            try {
                if (this.b) {
                    throw new IllegalStateException("editor is closed");
                }
                if (oz3.d(((pe2) this.c).g, this)) {
                    se2.g(se2Var, this, z);
                }
                this.b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ic1 e(us7 us7Var) throws k30 {
        int i;
        String str = (String) this.c;
        int length = str.length();
        jm2 jm2Var = (jm2) this.d;
        CharsetEncoder[] charsetEncoderArr = jm2Var.a;
        CharsetEncoder[] charsetEncoderArr2 = jm2Var.a;
        ps4[][][] ps4VarArr = (ps4[][][]) Array.newInstance((Class<?>) ps4.class, length + 1, charsetEncoderArr.length, 4);
        b(us7Var, ps4VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr2.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    ps4 ps4Var = ps4VarArr[i2][i3][i4];
                    if (ps4Var != null && i2 < length) {
                        b(us7Var, ps4VarArr, i2, ps4Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr2.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                ps4 ps4Var2 = ps4VarArr[length][i8][i9];
                if (ps4Var2 != null && (i = ps4Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new ic1(this, us7Var, ps4VarArr[length][i5][i7]);
        }
        throw new k30(kq5.o("Internal error: failed to encode \"", str, "\""));
    }

    public aj5 f(int i) {
        aj5 aj5Var;
        se2 se2Var = (se2) this.e;
        synchronized (se2Var.b0) {
            if (this.b) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.d)[i] = true;
            Object obj = ((pe2) this.c).d.get(i);
            ry9.e(se2Var.k0, (aj5) obj);
            aj5Var = (aj5) obj;
        }
        return aj5Var;
    }

    public void h(Runnable runnable, Executor executor) {
        synchronized (this.c) {
            try {
                if (this.b) {
                    ((ArrayDeque) this.d).add(new ux9(runnable, executor));
                } else {
                    this.b = true;
                    j(runnable, executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(Object obj, String str) {
        uu4 uu4Var = new uu4(28, false);
        ((uu4) this.e).X = uu4Var;
        this.e = uu4Var;
        uu4Var.W = obj;
        uu4Var.V = str;
    }

    public void j(Runnable runnable, Executor executor) {
        try {
            executor.execute(new ju8(27, this, runnable));
        } catch (RejectedExecutionException unused) {
            l();
        }
    }

    public void k(String str, boolean z) {
        n(str, String.valueOf(z));
    }

    public void l() {
        synchronized (this.c) {
            ArrayDeque arrayDeque = (ArrayDeque) this.d;
            if (arrayDeque.isEmpty()) {
                this.b = false;
                return;
            }
            ux9 ux9Var = (ux9) arrayDeque.remove();
            j(ux9Var.b, ux9Var.a);
        }
    }

    public void m(long j, String str) {
        n(str, String.valueOf(j));
    }

    public void n(String str, String str2) {
        nu8 nu8Var = new nu8(28, false);
        ((uu4) this.e).X = nu8Var;
        this.e = nu8Var;
        nu8Var.W = str2;
        nu8Var.V = str;
    }

    public String toString() {
        switch (this.a) {
            case 6:
                boolean z = this.b;
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.c);
                sb.append('{');
                String str = "";
                for (uu4 uu4Var = (uu4) ((uu4) this.d).X; uu4Var != null; uu4Var = (uu4) uu4Var.X) {
                    boolean z2 = uu4Var instanceof nu8;
                    Object obj = uu4Var.W;
                    if (z2 || obj != null || !z) {
                        sb.append(str);
                        String str2 = (String) uu4Var.V;
                        if (str2 != null) {
                            sb.append(str2);
                            sb.append('=');
                        }
                        if (obj == null || !obj.getClass().isArray()) {
                            sb.append(obj);
                        } else {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        }
                        str = ", ";
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public j30(String str) {
        this.a = 6;
        uu4 uu4Var = new uu4(28, false);
        this.d = uu4Var;
        this.e = uu4Var;
        this.b = false;
        this.c = str;
    }

    public j30(String str, Charset charset, boolean z, rt2 rt2Var) {
        this.a = 3;
        this.c = str;
        this.b = z;
        this.d = new jm2(str, charset, -1);
        this.e = rt2Var;
    }

    public j30(j84 j84Var, m37 m37Var, os5 os5Var) {
        this.a = 4;
        this.c = j84Var;
        this.d = m37Var;
        this.e = os5Var;
        this.b = true;
    }

    public j30(se2 se2Var, pe2 pe2Var) {
        this.a = 1;
        this.e = se2Var;
        this.c = pe2Var;
        this.d = new boolean[2];
    }
}
