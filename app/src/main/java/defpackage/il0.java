package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class il0 extends Exception {
    public final int U;

    public il0(int i, RuntimeException runtimeException) {
        super("Expected camera missing from device.", runtimeException);
        this.U = i;
    }
}
