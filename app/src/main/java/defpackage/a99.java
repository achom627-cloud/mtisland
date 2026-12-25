package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a99 {
    public static final wd1 a = new wd1(17);

    public static final float a(q82 q82Var, float f, float f2) {
        e13 e13Var = q82Var.a;
        dm dmVar = new dm(0.0f);
        int iB = dmVar.b();
        int i = 0;
        while (i < iB) {
            dmVar.e(i, e13Var.i(i == 0 ? f : 0.0f, i == 0 ? f2 : 0.0f));
            i++;
        }
        return dmVar.a;
    }

    public static final sh5 b(long j, boolean z) {
        if (!z) {
            return sh5.X;
        }
        tg4 tg4Var = kh5.a;
        tg4Var.getClass();
        return (j > tg4Var.U || 1 > j) ? sh5.W : sh5.V;
    }

    public static final sh5 c(long j, boolean z) {
        if (!z || j >= 1000000) {
            return sh5.X;
        }
        return j < 15 ? sh5.V : sh5.W;
    }

    public static final sh5 d(long j) {
        if (j >= 1000000) {
            return sh5.X;
        }
        return j < 10 ? sh5.V : sh5.W;
    }

    public static final sh5 e(long j, boolean z) {
        if (z) {
            return j < 14 ? sh5.V : sh5.W;
        }
        return sh5.X;
    }

    public static String f(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String string;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(str2), (Throwable) e);
                    StringBuilder sbN = uq1.n("<", str2, " threw ");
                    sbN.append(e.getClass().getName());
                    sbN.append(">");
                    string = sbN.toString();
                }
            }
            objArr[i2] = string;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i++;
            i3 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }
}
