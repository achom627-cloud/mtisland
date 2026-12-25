package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ay5 {
    public static final ic0 b = new ic0(Arrays.copyOf(new byte[]{42}, 1));
    public static final List c = qz8.k("*");
    public static final ay5 d = new ay5(new xo(1));
    public final xo a;

    public ay5(xo xoVar) {
        this.a = xoVar;
    }

    public static List b(String str) {
        List listQ = r27.Q(str, new char[]{'.'});
        return oz3.d(df1.P(listQ), "") ? df1.B(listQ) : listQ;
    }

    public final String a(String str) {
        String strB;
        String strB2;
        String strB3;
        List listQ;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listB = b(unicode);
        xo xoVar = this.a;
        AtomicBoolean atomicBoolean = (AtomicBoolean) xoVar.a;
        if (atomicBoolean.get() || !atomicBoolean.compareAndSet(false, true)) {
            try {
                ((CountDownLatch) xoVar.b).await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        xoVar.h();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e) {
                        xoVar.e = e;
                        if (z) {
                        }
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (((ic0) xoVar.c) == null) {
            StringBuilder sb = new StringBuilder("Unable to load ");
            sb.append(xoVar.f);
            sb.append(" resource.");
            IllegalStateException illegalStateException = new IllegalStateException(sb.toString());
            illegalStateException.initCause((IOException) xoVar.e);
            throw illegalStateException;
        }
        int size3 = listB.size();
        ic0[] ic0VarArr = new ic0[size3];
        for (int i = 0; i < size3; i++) {
            ic0 ic0Var = ic0.X;
            ic0VarArr[i] = cn2.u((String) listB.get(i));
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                strB = null;
                break;
            }
            ic0 ic0Var2 = (ic0) xoVar.c;
            if (ic0Var2 == null) {
                oz3.i("bytes");
                throw null;
            }
            strB = z09.b(ic0Var2, ic0VarArr, i2);
            if (strB != null) {
                break;
            }
            i2++;
        }
        if (size3 <= 1) {
            strB2 = null;
            break;
        }
        ic0[] ic0VarArr2 = (ic0[]) ic0VarArr.clone();
        int length = ic0VarArr2.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                strB2 = null;
                break;
            }
            ic0VarArr2[i3] = b;
            ic0 ic0Var3 = (ic0) xoVar.c;
            if (ic0Var3 == null) {
                oz3.i("bytes");
                throw null;
            }
            strB2 = z09.b(ic0Var3, ic0VarArr2, i3);
            if (strB2 != null) {
                break;
            }
            i3++;
        }
        if (strB2 == null) {
            strB3 = null;
            break;
        }
        int i4 = size3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                strB3 = null;
                break;
            }
            ic0 ic0Var4 = (ic0) xoVar.d;
            if (ic0Var4 == null) {
                oz3.i("exceptionBytes");
                throw null;
            }
            strB3 = z09.b(ic0Var4, ic0VarArr, i5);
            if (strB3 != null) {
                break;
            }
            i5++;
        }
        if (strB3 != null) {
            listQ = r27.Q("!".concat(strB3), new char[]{'.'});
        } else if (strB == null && strB2 == null) {
            listQ = c;
        } else {
            List listQ2 = kr2.U;
            List listQ3 = strB != null ? r27.Q(strB, new char[]{'.'}) : listQ2;
            if (strB2 != null) {
                listQ2 = r27.Q(strB2, new char[]{'.'});
            }
            listQ = listQ3.size() > listQ2.size() ? listQ3 : listQ2;
        }
        if (listB.size() == listQ.size() && ((String) listQ.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listQ.get(0)).charAt(0) == '!') {
            size = listB.size();
            size2 = listQ.size();
        } else {
            size = listB.size();
            size2 = listQ.size() + 1;
        }
        int i6 = size - size2;
        ll6 cf1Var = new cf1(0, b(str));
        if (i6 < 0) {
            ev2.g(j33.m(i6, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i6 != 0) {
            cf1Var = cf1Var instanceof kk2 ? ((kk2) cf1Var).a(i6) : new fk2(cf1Var, i6);
        }
        return nl6.e(cf1Var, ".");
    }
}
