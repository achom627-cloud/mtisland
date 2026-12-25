package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tl4 {
    public static rl4 a(Object obj, Object obj2) {
        rl4 rl4VarB = (rl4) obj;
        rl4 rl4Var = (rl4) obj2;
        if (!rl4Var.isEmpty()) {
            if (!rl4VarB.U) {
                rl4VarB = rl4VarB.b();
            }
            rl4VarB.a();
            if (!rl4Var.isEmpty()) {
                rl4VarB.putAll(rl4Var);
            }
        }
        return rl4VarB;
    }
}
