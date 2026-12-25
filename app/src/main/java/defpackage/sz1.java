package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sz1 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ vz1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz1(vz1 vz1Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = vz1Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
