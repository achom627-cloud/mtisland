package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iz6 extends sp1 {
    public /* synthetic */ Object X;
    public final /* synthetic */ jz6 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz6(jz6 jz6Var, rp1 rp1Var) {
        super(rp1Var);
        this.Y = jz6Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(0, this);
    }
}
