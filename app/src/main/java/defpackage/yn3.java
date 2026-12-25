package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yn3 {
    public static final yn3 b;
    public static final yn3 c;
    public static final yn3 d;
    public static final yn3 e;
    public static final yn3 f;
    public static final List g;
    public final String a;

    static {
        yn3 yn3Var = new yn3("GET");
        b = yn3Var;
        yn3 yn3Var2 = new yn3("POST");
        c = yn3Var2;
        yn3 yn3Var3 = new yn3("PUT");
        yn3 yn3Var4 = new yn3("PATCH");
        yn3 yn3Var5 = new yn3("DELETE");
        yn3 yn3Var6 = new yn3("HEAD");
        d = yn3Var6;
        yn3 yn3Var7 = new yn3("OPTIONS");
        e = yn3Var7;
        f = new yn3("TRACE");
        g = qz8.l(yn3Var, yn3Var2, yn3Var3, yn3Var4, yn3Var5, yn3Var6, yn3Var7);
    }

    public yn3(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yn3) && this.a.equals(((yn3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
