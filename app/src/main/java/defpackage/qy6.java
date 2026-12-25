package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qy6 {
    public final String a;
    public final long b;

    public qy6(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qy6)) {
            return false;
        }
        qy6 qy6Var = (qy6) obj;
        return this.a.equals(qy6Var.a) && this.b == qy6Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str = this.a;
        int length = str.length();
        long j = this.b;
        StringBuilder sb = new StringBuilder(length + 30 + String.valueOf(j).length() + 1);
        sb.append("WordTiming(text=");
        sb.append(str);
        sb.append(", timestampMs=");
        sb.append(j);
        sb.append(')');
        return sb.toString();
    }
}
