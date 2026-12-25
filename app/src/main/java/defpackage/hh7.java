package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hh7 extends sp1 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ih7 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh7(ih7 ih7Var, sp1 sp1Var) {
        super(sp1Var);
        this.Y = ih7Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return ih7.c(this.Y, null, null, this);
    }
}
