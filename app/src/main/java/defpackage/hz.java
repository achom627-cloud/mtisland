package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hz extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz(String str) {
        super("Bad Content-Type format: ".concat(str));
        str.getClass();
    }
}
