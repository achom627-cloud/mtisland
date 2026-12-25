package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zw1 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ uv1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw1(uv1 uv1Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = uv1Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
