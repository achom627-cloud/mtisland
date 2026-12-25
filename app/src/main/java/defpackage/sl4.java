package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sl4 {
    public static ql4 a(Object obj, Object obj2) {
        ql4 ql4VarC = (ql4) obj;
        ql4 ql4Var = (ql4) obj2;
        if (!ql4Var.isEmpty()) {
            if (!ql4VarC.U) {
                ql4VarC = ql4VarC.c();
            }
            ql4VarC.b();
            if (!ql4Var.isEmpty()) {
                ql4VarC.putAll(ql4Var);
            }
        }
        return ql4VarC;
    }
}
