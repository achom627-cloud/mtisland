package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pc8 {
    public static final pc8 f = new pc8(null, pe8.e, false, null, null);
    public final tc8 a;
    public final pe8 b;
    public final boolean c;
    public final String d;
    public final String e;

    public pc8(tc8 tc8Var, pe8 pe8Var, boolean z, String str, String str2) {
        this.a = tc8Var;
        c89.n(pe8Var, "status");
        this.b = pe8Var;
        this.c = z;
        this.d = str;
        this.e = str2;
    }

    public static pc8 a(pe8 pe8Var) {
        c89.e("error status shouldn't be OK", !pe8Var.f());
        return new pc8(null, pe8Var, false, null, null);
    }

    public static pc8 b(String str) {
        return new pc8(null, pe8.e, false, "connecting", str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pc8)) {
            return false;
        }
        pc8 pc8Var = (pc8) obj;
        return Objects.equals(this.a, pc8Var.a) && this.b == pc8Var.b && this.c == pc8Var.c;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, null, Boolean.valueOf(this.c));
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.a, "subchannel");
        j30VarC.i(null, "streamTracerFactory");
        j30VarC.i(this.b, "status");
        j30VarC.k("drop", this.c);
        j30VarC.i(null, "authority-override");
        return j30VarC.toString();
    }
}
