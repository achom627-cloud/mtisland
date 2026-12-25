package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rd4 {
    public static vy3 a(long j, Object obj) {
        vy3 vy3Var = (vy3) tn7.c.i(j, obj);
        if (((u0) vy3Var).U) {
            return vy3Var;
        }
        int size = vy3Var.size();
        vy3 vy3VarD = vy3Var.d(size == 0 ? 10 : size * 2);
        tn7.p(j, obj, vy3VarD);
        return vy3VarD;
    }
}
