package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gs2 extends sp1 {
    public a16 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ hs2 Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs2(hs2 hs2Var, sp1 sp1Var) {
        super(sp1Var);
        this.Z = hs2Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return this.Z.d(null, this);
    }
}
