package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ii0 {
    public final String a;

    public /* synthetic */ ii0(String str) {
        this.a = str;
    }

    public static void a(String str) {
        str.getClass();
        if (r27.G(str)) {
            ev2.o("CameraId cannot be null or blank!");
        }
    }

    public static String b(String str) {
        return hi0.k("CameraId-", str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ii0) {
            return oz3.d(this.a, ((ii0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return b(this.a);
    }
}
