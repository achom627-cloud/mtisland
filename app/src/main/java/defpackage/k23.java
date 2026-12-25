package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k23 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ su0 Z;
    public u13 a0;
    public Throwable b0;
    public int c0;
    public int d0;
    public long e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k23(su0 su0Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = su0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
