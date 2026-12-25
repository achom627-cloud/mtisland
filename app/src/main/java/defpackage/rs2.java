package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rs2 extends t54 implements z83 {
    public final /* synthetic */ boolean V;
    public final /* synthetic */ x83 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs2(x83 x83Var, boolean z) {
        super(1);
        this.V = z;
        this.W = x83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        ((v66) obj).i(!this.V && ((Boolean) this.W.c()).booleanValue());
        return mm7.a;
    }
}
