package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s52 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ p52 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s52(p52 p52Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = p52Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
