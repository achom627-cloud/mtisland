package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vi6 extends sp1 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ wi6 Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi6(wi6 wi6Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = wi6Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return this.Z.a(false, this);
    }
}
