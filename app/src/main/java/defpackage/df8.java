package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class df8 {
    public static final df8 b = new df8(1);
    public final int a;

    public /* synthetic */ df8(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && df8.class == obj.getClass() && this.a == ((df8) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        String hexString = Integer.toHexString(this.a);
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 18);
        sb.append("BindServiceFlags{");
        sb.append(hexString);
        sb.append('}');
        return sb.toString();
    }
}
