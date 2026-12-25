package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w23 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ x23 Z;
    public Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w23(x23 x23Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = x23Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
