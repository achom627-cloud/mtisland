package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d25 extends sp1 {
    public long X;
    public long Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ f25 a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d25(f25 f25Var, sp1 sp1Var) {
        super(sp1Var);
        this.a0 = f25Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.Z = obj;
        this.b0 |= Integer.MIN_VALUE;
        return this.a0.l0(0L, 0L, this);
    }
}
