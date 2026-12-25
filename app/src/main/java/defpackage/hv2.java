package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hv2 extends jv2 {
    public final wl0 W;
    public final /* synthetic */ lv2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv2(lv2 lv2Var, long j, wl0 wl0Var) {
        super(j);
        this.X = lv2Var;
        this.W = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.W.I(this.X, mm7.a);
    }

    @Override // defpackage.jv2
    public final String toString() {
        return super.toString() + this.W;
    }
}
