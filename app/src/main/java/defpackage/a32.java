package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a32 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ b32 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a32(b32 b32Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = b32Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
