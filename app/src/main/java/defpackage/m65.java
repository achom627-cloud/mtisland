package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m65 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public u13 Z;
    public final /* synthetic */ od3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m65(od3 od3Var, rp1 rp1Var) {
        super(rp1Var);
        this.a0 = od3Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.a0.b(null, this);
    }
}
