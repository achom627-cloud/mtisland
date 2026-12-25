package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k76 {
    public static final ql1 a = new ql1(new ba5(18));
    public static final ql1 b = new ql1(new sn5(21));
    public static final v76 c;
    public static final v76 d;

    static {
        long j = ef1.j;
        c = new v76(true, Float.NaN, j, null, true);
        d = new v76(false, Float.NaN, j, null, true);
    }

    public static v76 a(long j, mo6 mo6Var, int i) {
        boolean z = (i & 1) != 0;
        float f = (i & 2) != 0 ? Float.NaN : 20.0f;
        if ((i & 4) != 0) {
            j = ef1.j;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            mo6Var = null;
        }
        mo6 mo6Var2 = mo6Var;
        if (ch2.b(f, Float.NaN) && ef1.d(j2, ef1.j) && mo6Var2 == null) {
            return z ? c : d;
        }
        return new v76(z, f, j2, mo6Var2, true);
    }
}
