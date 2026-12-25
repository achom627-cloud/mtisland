package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ff extends y93 implements z83 {
    public final /* synthetic */ cb4 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(cb4 cb4Var) {
        super(1, nz3.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.b0 = cb4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        float[] fArr = ((mn4) obj).a;
        c64 c64Var = (c64) this.b0.l0.getValue();
        if (c64Var != null) {
            if (!c64Var.F()) {
                c64Var = null;
            }
            if (c64Var != null) {
                c64Var.I(fArr);
            }
        }
        return mm7.a;
    }
}
