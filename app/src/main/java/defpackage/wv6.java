package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wv6 extends sp1 {
    public /* synthetic */ Object X;
    public final /* synthetic */ xv6 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv6(xv6 xv6Var, sp1 sp1Var) {
        super(sp1Var);
        this.Y = xv6Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return xv6.b(this.Y, null, 0.0f, 0.0f, null, this);
    }
}
