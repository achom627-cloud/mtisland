package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fv9 {
    public static final fy4 a = new fy4(0, 0, 3);

    public static void a(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = p04.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = zl5.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static void b(mv6 mv6Var, List list, il1 il1Var) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iC = mv6Var.c((ma3) list.get(i));
            int iN = mv6Var.N(mv6Var.b, mv6Var.r(iC));
            Object obj = iN < mv6Var.g(mv6Var.b, mv6Var.r(iC + 1)) ? mv6Var.c[mv6Var.h(iN)] : wk1.a;
            m16 m16Var = obj instanceof m16 ? (m16) obj : null;
            if (m16Var != null) {
                m16Var.a = il1Var;
            }
        }
    }

    public static final vh7 c(b66 b66Var, nm nmVar) {
        b66Var.getClass();
        int length = nmVar.V.length();
        int length2 = nmVar.V.length();
        int iMin = Math.min(length, 100);
        for (int i = 0; i < iMin; i++) {
            e(i, length2, i);
        }
        e(length, length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < iMin2; i2++) {
            f(i2, length, i2);
        }
        f(length2, length, length2);
        return new vh7(nmVar, new fy4(nmVar.V.length(), nmVar.V.length(), 3));
    }

    public static String d(Throwable th) {
        th.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    public static final void e(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbN = hi0.n(i3, i, "OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", " is not in range of transformed text [0, ");
        sbN.append(i2);
        sbN.append("]");
        yv3.c(sbN.toString());
    }

    public static final void f(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbN = hi0.n(i3, i, "OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", " is not in range of original text [0, ");
        sbN.append(i2);
        sbN.append("]");
        yv3.c(sbN.toString());
    }
}
