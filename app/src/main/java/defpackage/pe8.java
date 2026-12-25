package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pe8 {
    public static final List d;
    public static final pe8 e;
    public static final pe8 f;
    public static final pe8 g;
    public static final pe8 h;
    public static final pe8 i;
    public static final pe8 j;
    public static final pe8 k;
    public static final pe8 l;
    public static final pe8 m;
    public static final pe8 n;
    public final me8 a;
    public final String b;
    public final Throwable c;

    static {
        TreeMap treeMap = new TreeMap();
        boolean z = false;
        for (me8 me8Var : me8.values()) {
            pe8 pe8Var = (pe8) treeMap.put(Integer.valueOf(me8Var.U), new pe8(me8Var, null, null));
            if (pe8Var != null) {
                String strName = pe8Var.a.name();
                String strName2 = me8Var.name();
                ev2.r(hi0.m(new StringBuilder(String.valueOf(strName).length() + 34 + String.valueOf(strName2).length()), "Code value duplication between ", strName, " & ", strName2));
                return;
            }
        }
        d = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        e = me8.W.a();
        f = me8.X.a();
        g = me8.Y.a();
        me8.Z.a();
        h = me8.a0.a();
        me8.b0.a();
        me8.c0.a();
        i = me8.d0.a();
        me8.m0.a();
        j = me8.e0.a();
        k = me8.f0.a();
        me8.g0.a();
        me8.h0.a();
        l = me8.i0.a();
        m = me8.j0.a();
        n = me8.k0.a();
        me8.l0.a();
        ne8 ne8Var = new ne8();
        BitSet bitSet = jd8.d;
        new md8("grpc-status", z, ne8Var);
        new md8("grpc-message", z, new oe8());
    }

    public pe8(me8 me8Var, String str, Throwable th) {
        c89.n(me8Var, "code");
        this.a = me8Var;
        this.b = str;
        this.c = th;
    }

    public static pe8 a(int i2) {
        if (i2 >= 0) {
            List list = d;
            if (i2 < list.size()) {
                return (pe8) list.get(i2);
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 13);
        sb.append("Unknown code ");
        sb.append(i2);
        return g.e(sb.toString());
    }

    public static pe8 b(Throwable th) {
        c89.n(th, "t");
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof qe8) {
                return ((qe8) cause).U;
            }
            if (cause instanceof te8) {
                return ((te8) cause).U;
            }
        }
        return g.d(th);
    }

    public static String c(pe8 pe8Var) {
        String str = pe8Var.b;
        me8 me8Var = pe8Var.a;
        if (str == null) {
            return me8Var.toString();
        }
        String string = me8Var.toString();
        return kq5.r(new StringBuilder(string.length() + 2 + str.length()), string, ": ", str);
    }

    public final pe8 d(Throwable th) {
        return Objects.equals(this.c, th) ? this : new pe8(this.a, this.b, th);
    }

    public final pe8 e(String str) {
        return Objects.equals(this.b, str) ? this : new pe8(this.a, str, this.c);
    }

    public final boolean f() {
        return me8.W == this.a;
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.a.name(), "code");
        j30VarC.i(this.b, "description");
        Throwable th = this.c;
        Object string = th;
        if (th != null) {
            Object obj = pv8.a;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        }
        j30VarC.i(string, "cause");
        return j30VarC.toString();
    }
}
