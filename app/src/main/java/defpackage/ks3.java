package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface ks3 extends a06 {
    public static final fw k;
    public static final fw l;
    public static final fw m;

    static {
        Class cls = Integer.TYPE;
        k = new fw("camerax.core.imageInput.inputFormat", cls, null);
        l = new fw("camerax.core.imageInput.secondaryInputFormat", cls, null);
        m = new fw("camerax.core.imageInput.inputDynamicRange", ul2.class, null);
    }

    default int t() {
        return ((Integer) h(k)).intValue();
    }
}
