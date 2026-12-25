package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qw0 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ rv0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw0(rv0 rv0Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = rv0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
