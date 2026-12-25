package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cu4 {
    public final boolean a;
    public final fb b;

    public cu4(du4 du4Var, dc2 dc2Var, z83 z83Var, yl ylVar, boolean z) {
        this.a = z;
        this.b = new fb(du4Var, new h84(11, dc2Var), new ea(dc2Var, 1), ylVar, z83Var);
        if (z && du4Var == du4.W) {
            ev2.o("The initial value must not be set to HalfExpanded if skipHalfExpanded is set to true.");
            throw null;
        }
    }

    public static Object a(cu4 cu4Var, du4 du4Var, sp1 sp1Var) {
        fb fbVar = cu4Var.b;
        Object objB = t1a.b(fbVar, du4Var, fbVar.k.i(), sp1Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    public final Object b(sp1 sp1Var) {
        Object objA = a(this, du4.U, sp1Var);
        return objA == hr1.U ? objA : mm7.a;
    }
}
