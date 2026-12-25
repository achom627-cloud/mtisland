package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fs3 implements qp7, os3, i04 {
    public static final fw V;
    public static final fw W;
    public static final fw X;
    public static final fw Y;
    public static final fw Z;
    public static final fw a0;
    public static final fw b0;
    public static final fw c0;
    public static final fw d0;
    public final td5 U;

    static {
        Class cls = Integer.TYPE;
        V = new fw("camerax.core.imageCapture.captureMode", cls, null);
        W = new fw("camerax.core.imageCapture.flashMode", cls, null);
        X = new fw("camerax.core.imageCapture.bufferFormat", Integer.class, null);
        Y = new fw("camerax.core.imageCapture.outputFormat", Integer.class, null);
        Z = new fw("camerax.core.imageCapture.imageReaderProxyProvider", ys3.class, null);
        a0 = new fw("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE, null);
        b0 = new fw("camerax.core.imageCapture.flashType", cls, null);
        c0 = new fw("camerax.core.imageCapture.screenFlash", cs3.class, null);
        d0 = new fw("camerax.core.useCase.isPostviewEnabled", Boolean.class, null);
    }

    public fs3(td5 td5Var) {
        this.U = td5Var;
    }

    @Override // defpackage.a06
    public final zl1 s() {
        return this.U;
    }

    @Override // defpackage.ks3
    public final int t() {
        return ((Integer) h(ks3.k)).intValue();
    }
}
