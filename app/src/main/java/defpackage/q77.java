package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q77 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;

    public q77(String str, String str2, boolean z, int i, String str3, int i2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.g = r27.w(upperCase, "INT", false) ? 3 : (r27.w(upperCase, "CHAR", false) || r27.w(upperCase, "CLOB", false) || r27.w(upperCase, "TEXT", false)) ? 2 : r27.w(upperCase, "BLOB", false) ? 5 : (r27.w(upperCase, "REAL", false) || r27.w(upperCase, "FLOA", false) || r27.w(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof q77) {
                boolean z = this.d > 0;
                q77 q77Var = (q77) obj;
                int i = q77Var.f;
                if (z == (q77Var.d > 0) && oz3.d(this.a, q77Var.a) && this.c == q77Var.c) {
                    String str = q77Var.e;
                    int i2 = this.f;
                    String str2 = this.e;
                    if ((i2 != 1 || i != 2 || str2 == null || g8a.c(str2, str)) && ((i2 != 2 || i != 1 || str == null || g8a.c(str, str2)) && ((i2 == 0 || i2 != i || (str2 == null ? str == null : g8a.c(str2, str))) && this.g == q77Var.g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.a);
        sb.append("',\n            |   type = '");
        sb.append(this.b);
        sb.append("',\n            |   affinity = '");
        sb.append(this.g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return s27.e(s27.h(sb.toString()));
    }
}
