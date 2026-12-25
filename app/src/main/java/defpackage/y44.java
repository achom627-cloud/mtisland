package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y44 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public u13 Z;
    public int a0;
    public final /* synthetic */ z44 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y44(z44 z44Var, rp1 rp1Var) {
        super(rp1Var);
        this.b0 = z44Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.b0.b(null, this);
    }
}
