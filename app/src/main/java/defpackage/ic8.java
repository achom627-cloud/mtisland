package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ic8 {
    public static final AtomicLong d = new AtomicLong();
    public final String a;
    public final String b;
    public final long c;

    public ic8(long j, String str, String str2) {
        c89.e("empty type", !str.isEmpty());
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public static ic8 a(Class cls, String str) {
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return new ic8(d.incrementAndGet(), simpleName, str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        int length = String.valueOf(str).length();
        long j = this.c;
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(j).length() + 1);
        sb2.append(str);
        sb2.append('<');
        sb2.append(j);
        sb2.append('>');
        sb.append(sb2.toString());
        String str2 = this.b;
        if (str2 != null) {
            sb.append(": (");
            sb.append(str2);
            sb.append(')');
        }
        return sb.toString();
    }
}
