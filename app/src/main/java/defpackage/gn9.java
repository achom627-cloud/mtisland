package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gn9 extends sp1 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ky6 Y;
    public int Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn9(ky6 ky6Var, sp1 sp1Var) {
        super(sp1Var);
        this.Y = ky6Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return ky6.m(this.Y, 0, this);
    }
}
