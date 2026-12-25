package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n90 extends sp1 {
    public /* synthetic */ Object X;
    public final /* synthetic */ o90 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n90(o90 o90Var, sp1 sp1Var) {
        super(sp1Var);
        this.Y = o90Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        Object objN = this.Y.N(null, 0, 0L, this);
        return objN == hr1.U ? objN : new c91(objN);
    }
}
