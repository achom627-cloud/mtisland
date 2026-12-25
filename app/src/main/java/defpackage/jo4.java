package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jo4 extends sp1 {
    public /* synthetic */ Object X;
    public final /* synthetic */ pp4 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo4(pp4 pp4Var, sp1 sp1Var) {
        super(sp1Var);
        this.Y = pp4Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.e(null, null, this);
    }
}
