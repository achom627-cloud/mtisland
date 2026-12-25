package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class as4 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ xv0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as4(xv0 xv0Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = xv0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
