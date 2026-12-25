package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum pd9 {
    V("BROADCAST_ACTION_UNSPECIFIED"),
    W("PURCHASES_UPDATED_ACTION"),
    X("LOCAL_PURCHASES_UPDATED_ACTION"),
    Y("ALTERNATIVE_BILLING_ACTION"),
    Z("IN_APP_BILLING_RESULT_UPDATE_ACTION"),
    a0("PLAY_BILLING_ACTIVITY_CREATED_ACTION");

    public final int U;

    pd9(String str) {
        this.U = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.U);
    }
}
