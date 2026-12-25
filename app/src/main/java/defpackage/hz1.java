package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hz1 extends sp1 {
    public boolean X;
    public mz6 Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ nz1 a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz1(nz1 nz1Var, rp1 rp1Var) {
        super(rp1Var);
        this.a0 = nz1Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.Z = obj;
        this.b0 |= Integer.MIN_VALUE;
        return nz1.e(this.a0, false, this);
    }
}
