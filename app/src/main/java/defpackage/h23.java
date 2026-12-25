package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h23 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ e23 Z;
    public u13 a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h23(e23 e23Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = e23Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
