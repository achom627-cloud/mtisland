package defpackage;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r99 {
    public static kt3 a;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Pause", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(6.0f, 19.0f);
        bj5Var.g(4.0f);
        bj5Var.h(10.0f, 5.0f);
        j33.s(bj5Var, 6.0f, 5.0f, 14.0f);
        bj5Var.j(14.0f, 5.0f);
        bj5Var.o(14.0f);
        bj5Var.g(4.0f);
        bj5Var.h(18.0f, 5.0f);
        bj5Var.g(-4.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static void b(List list) throws cb2 {
        if (list.isEmpty()) {
            return;
        }
        int i = 0;
        do {
            try {
                ((db2) list.get(i)).d();
                i++;
            } catch (cb2 e) {
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    ((db2) list.get(i2)).b();
                }
                throw e;
            }
        } while (i < list.size());
    }

    public static final lu4 c(lu4 lu4Var, z83 z83Var) {
        return lu4Var.c(new a44(z83Var, null));
    }

    public static final lu4 d(lu4 lu4Var, z83 z83Var) {
        return lu4Var.c(new a44(null, z83Var));
    }

    public static String e(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(f(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(f(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String f(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
            sb.append(name);
            sb.append('@');
            sb.append(hexString);
            String string = sb.toString();
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(string), (Throwable) e);
            String name2 = e.getClass().getName();
            StringBuilder sb2 = new StringBuilder(string.length() + 8 + name2.length() + 1);
            sb2.append('<');
            sb2.append(string);
            sb2.append(" threw ");
            sb2.append(name2);
            sb2.append('>');
            return sb2.toString();
        }
    }
}
