package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yk4 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ g51 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk4(g51 g51Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = g51Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
