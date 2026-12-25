package defpackage;

import android.app.PendingIntent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jd0 {
    public final String a;
    public final long b;
    public final String c;
    public final PendingIntent d;
    public final List e;
    public final boolean f;

    public jd0(String str, long j, String str2, PendingIntent pendingIntent, List list, boolean z) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = pendingIntent;
        this.e = list;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jd0)) {
            return false;
        }
        jd0 jd0Var = (jd0) obj;
        return oz3.d(this.a, jd0Var.a) && this.b == jd0Var.b && oz3.d(this.c, jd0Var.c) && oz3.d(this.d, jd0Var.d) && oz3.d(this.e, jd0Var.e) && this.f == jd0Var.f;
    }

    public final int hashCode() {
        int iF = kq5.f(uq1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        PendingIntent pendingIntent = this.d;
        return Boolean.hashCode(this.f) + uq1.d(this.e, (iF + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "CallCardData(title=" + this.a + ", time=" + this.b + ", packageName=" + this.c + ", clickIntent=" + this.d + ", buttons=" + this.e + ", hasTime=" + this.f + ")";
    }
}
