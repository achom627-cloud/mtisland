package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ms2 extends t54 implements n93 {
    public final /* synthetic */ fi7 V;
    public final /* synthetic */ x83 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms2(fi7 fi7Var, x83 x83Var, int i) {
        super(2);
        this.V = fi7Var;
        this.W = x83Var;
        this.X = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iJ = hv9.j(this.X | 1);
        ts2.a(this.V, this.W, (ra3) obj, iJ);
        return mm7.a;
    }
}
