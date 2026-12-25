package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v72 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ x72 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v72(x72 x72Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = x72Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
