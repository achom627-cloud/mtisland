package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class co1 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public u13 Z;
    public int a0;
    public final /* synthetic */ xq0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co1(xq0 xq0Var, rp1 rp1Var) {
        super(rp1Var);
        this.b0 = xq0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.b0.b(null, this);
    }
}
