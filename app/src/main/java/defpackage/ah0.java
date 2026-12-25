package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface ah0 extends a06 {
    public static final fw a = new fw("camerax.core.camera.useCaseConfigFactory", tp7.class, null);
    public static final fw b = new fw("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class, null);
    public static final fw c = new fw("camerax.core.camera.SessionProcessor", om6.class, null);
    public static final fw d = new fw("camerax.core.camera.isPostviewSupported", Boolean.class, null);
    public static final fw e = new fw("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class, null);

    default void o() {
        if (c(c, null) == null) {
            return;
        }
        e83.s();
    }
}
