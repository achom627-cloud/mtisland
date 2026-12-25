package defpackage;

import android.app.PendingIntent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tc1 {
    public final td1 a;
    public final long b;
    public final String c;
    public final PendingIntent d;
    public final List e;
    public final boolean f;

    public tc1(td1 td1Var, long j, String str, PendingIntent pendingIntent, List list, boolean z) {
        str.getClass();
        list.getClass();
        this.a = td1Var;
        this.b = j;
        this.c = str;
        this.d = pendingIntent;
        this.e = list;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tc1)) {
            return false;
        }
        tc1 tc1Var = (tc1) obj;
        return this.a == tc1Var.a && this.b == tc1Var.b && oz3.d(this.c, tc1Var.c) && oz3.d(this.d, tc1Var.d) && oz3.d(this.e, tc1Var.e) && this.f == tc1Var.f;
    }

    public final int hashCode() {
        int iF = kq5.f(uq1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        PendingIntent pendingIntent = this.d;
        return Boolean.hashCode(this.f) + uq1.d(this.e, (iF + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "ClockCardData(type=" + this.a + ", time=" + this.b + ", packageName=" + this.c + ", clickIntent=" + this.d + ", buttons=" + this.e + ", running=" + this.f + ")";
    }
}
