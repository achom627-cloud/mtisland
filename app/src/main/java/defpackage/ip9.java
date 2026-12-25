package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ip9 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ ur9 Z;
    public ry6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip9(ur9 ur9Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = ur9Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
