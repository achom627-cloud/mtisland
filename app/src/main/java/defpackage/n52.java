package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n52 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ q52 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n52(q52 q52Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = q52Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
