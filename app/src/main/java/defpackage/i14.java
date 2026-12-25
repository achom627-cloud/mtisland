package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i14 {
    public static final h14 d = new h14(new q14(false, false, false, false, true, "    ", "type", false, true, ob1.W, true), as9.a);
    public final q14 a;
    public final sv4 b;
    public final i36 c = new i36(19);

    public i14(q14 q14Var, sv4 sv4Var) {
        this.a = q14Var;
        this.b = sv4Var;
    }

    public final Object a(p34 p34Var, String str) {
        p34Var.getClass();
        str.getClass();
        j27 j27Var = new j27(str, this.a);
        Object objA = new d27(this, l08.OBJ, j27Var, p34Var.c()).a(p34Var);
        j27Var.p();
        return objA;
    }

    public final String b(p34 p34Var, Object obj) {
        char[] cArr;
        p34Var.getClass();
        ts8 ts8Var = new ts8((char) 0, 5);
        i91 i91Var = i91.c;
        synchronized (i91Var) {
            rs rsVar = i91Var.a;
            cArr = null;
            char[] cArr2 = (char[]) (rsVar.isEmpty() ? null : rsVar.removeLast());
            if (cArr2 != null) {
                i91Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        ts8Var.c = cArr;
        try {
            new e27(new kl0(ts8Var), this, l08.OBJ, new e27[l08.b0.b()]).s(p34Var, obj);
            return ts8Var.toString();
        } finally {
            ts8Var.j();
        }
    }
}
