package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h08 implements kc4, w93 {
    public final /* synthetic */ dl1 a;

    public h08(dl1 dl1Var) {
        this.a = dl1Var;
    }

    @Override // defpackage.w93
    public final j93 b() {
        return new y93(1, this.a, dl1.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0, 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof kc4) && (obj instanceof w93)) {
            return b().equals(((w93) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return b().hashCode();
    }
}
