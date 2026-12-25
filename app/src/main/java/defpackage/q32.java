package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q32 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ l32 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q32(l32 l32Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = l32Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
