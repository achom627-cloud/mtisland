package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x14 extends xl6 {
    public final String U;

    public x14(String str, String str2) {
        this(str.concat((str2 == null || r27.G(str2)) ? "" : "\n".concat(str2)));
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.U;
    }

    public x14(String str) {
        super(str);
        this.U = str;
    }
}
