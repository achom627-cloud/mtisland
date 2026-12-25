package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f23 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ g23 Z;
    public u13 a0;
    public u96 b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f23(g23 g23Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = g23Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
