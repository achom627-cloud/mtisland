package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zt0 extends sp1 {
    public boolean X;
    public i26 Y;
    public g26 Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ au0 b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt0(au0 au0Var, rp1 rp1Var) {
        super(rp1Var);
        this.b0 = au0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        this.a0 = obj;
        this.c0 |= Integer.MIN_VALUE;
        return this.b0.a(false, this);
    }
}
