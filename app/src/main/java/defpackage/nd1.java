package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nd1 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ gr Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd1(gr grVar, rp1 rp1Var) {
        super(rp1Var);
        this.Z = grVar;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
