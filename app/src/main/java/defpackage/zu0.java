package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zu0 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ cv0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu0(cv0 cv0Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = cv0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
