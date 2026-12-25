package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ea9 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ gr Z;
    public u13 a0;
    public zl8 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea9(gr grVar, rp1 rp1Var) {
        super(rp1Var);
        this.Z = grVar;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
