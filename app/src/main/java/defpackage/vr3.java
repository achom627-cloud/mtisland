package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vr3 implements qp7, os3, xd7 {
    public static final fw V = new fw("camerax.core.imageAnalysis.backpressureStrategy", or3.class, null);
    public static final fw W = new fw("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE, null);
    public static final fw X = new fw("camerax.core.imageAnalysis.imageReaderProxyProvider", ys3.class, null);
    public static final fw Y = new fw("camerax.core.imageAnalysis.outputImageFormat", qr3.class, null);
    public static final fw Z = new fw("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class, null);
    public static final fw a0 = new fw("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class, null);
    public final td5 U;

    public vr3(td5 td5Var) {
        this.U = td5Var;
    }

    @Override // defpackage.a06
    public final zl1 s() {
        return this.U;
    }

    @Override // defpackage.ks3
    public final int t() {
        return 35;
    }
}
