package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h74 {
    public final /* synthetic */ int a;
    public final /* synthetic */ i74 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h74(i74 i74Var, Object obj, int i) {
        this.a = i;
        this.b = i74Var;
        this.c = obj;
    }

    public a74 b() {
        i74 i74Var = this.b;
        u64 u64Var = (u64) i74Var.d0.g(this.c);
        if (u64Var != null) {
            return (a74) i74Var.Z.g(u64Var);
        }
        return null;
    }

    public final boolean c() {
        fk5 fk5Var;
        switch (this.a) {
            case 0:
                return true;
            default:
                a74 a74VarB = b();
                if (a74VarB == null || (fk5Var = a74VarB.f) == null) {
                    return true;
                }
                return fk5Var.c();
        }
    }

    private final void a() {
    }
}
