package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class it4 extends Exception {
    public final int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it4(String str, Exception exc) {
        super(str, exc);
        ni9.d(str, "Provided message must not be empty.");
        this.U = 13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it4(String str, int i) {
        super(str);
        ni9.d(str, "Provided message must not be empty.");
        this.U = i;
    }
}
