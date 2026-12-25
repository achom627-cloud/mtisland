package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e54 extends sp1 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ f54 Z;
    public Object a0;
    public int b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e54(f54 f54Var, rp1 rp1Var) {
        super(rp1Var);
        this.Z = f54Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
