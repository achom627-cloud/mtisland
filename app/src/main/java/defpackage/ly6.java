package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ly6 extends ry6 {
    public final int a;

    public ly6(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ly6) && this.a == ((ly6) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 31);
        sb.append("AudioLevelResponse(audioLevel=");
        sb.append(i);
        sb.append(')');
        return sb.toString();
    }
}
