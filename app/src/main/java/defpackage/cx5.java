package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum cx5 {
    W("http/1.0"),
    X("http/1.1"),
    Y("spdy/3.1"),
    Z("h2"),
    a0("h2_prior_knowledge"),
    b0("quic"),
    c0("h3");

    public static final lo8 V = new lo8(21);
    public final String U;

    cx5(String str) {
        this.U = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.U;
    }
}
