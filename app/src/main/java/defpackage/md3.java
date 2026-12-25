package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class md3 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ pd3 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md3(pd3 pd3Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = pd3Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
