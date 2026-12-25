package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tm7 extends pm7 {
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final z83 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm7(int i, int i2, boolean z, boolean z2, boolean z3, z83 z83Var) {
        super(i, i2);
        z83Var.getClass();
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z83Var;
    }

    @Override // defpackage.pm7
    public final boolean a() {
        return this.e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tm7(int i, int i2, z83 z83Var, boolean z, boolean z2) {
        this(i, i2, z, z2, true, z83Var);
        z83Var.getClass();
    }
}
