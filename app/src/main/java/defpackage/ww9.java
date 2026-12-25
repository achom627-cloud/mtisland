package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum ww9 implements ky8 {
    V("TYPE_UNKNOWN"),
    W("TYPE_CONTACT_INFO"),
    X("TYPE_EMAIL"),
    Y("TYPE_ISBN"),
    Z("TYPE_PHONE"),
    a0("TYPE_PRODUCT"),
    b0("TYPE_SMS"),
    c0("TYPE_TEXT"),
    d0("TYPE_URL"),
    e0("TYPE_WIFI"),
    f0("TYPE_GEO"),
    g0("TYPE_CALENDAR_EVENT"),
    h0("TYPE_DRIVER_LICENSE");

    public final int U;

    ww9(String str) {
        this.U = i;
    }

    @Override // defpackage.ky8
    public final int zza() {
        return this.U;
    }
}
