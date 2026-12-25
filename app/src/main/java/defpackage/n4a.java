package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n4a {
    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof n4a);
    }

    public final int hashCode() {
        return -228219804;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(String.valueOf(true).length() + 73 + String.valueOf(1).length() + 1);
        sb.append("MLKitLoggingOptions{libraryName=common, enableFirelog=true, firelogEventType=1}");
        return sb.toString();
    }
}
