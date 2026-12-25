package defpackage;

import android.app.PendingIntent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ud1 {
    public final td1 a;
    public final String b;
    public final PendingIntent c;
    public final List d;
    public final boolean e;
    public final long f;
    public final long g;

    public ud1(td1 td1Var, String str, PendingIntent pendingIntent, List list, boolean z, long j, long j2) {
        str.getClass();
        pendingIntent.getClass();
        list.getClass();
        this.a = td1Var;
        this.b = str;
        this.c = pendingIntent;
        this.d = list;
        this.e = z;
        this.f = j;
        this.g = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ud1)) {
            return false;
        }
        ud1 ud1Var = (ud1) obj;
        return this.a == ud1Var.a && oz3.d(this.b, ud1Var.b) && oz3.d(this.c, ud1Var.c) && oz3.d(this.d, ud1Var.d) && this.e == ud1Var.e && this.f == ud1Var.f && this.g == ud1Var.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + uq1.c(kq5.g(uq1.d(this.d, (this.c.hashCode() + kq5.f(this.a.hashCode() * 31, 31, this.b)) * 31, 31), 31, this.e), 31, this.f);
    }

    public final String toString() {
        return "Base(type=" + this.a + ", packageName=" + this.b + ", clickIntent=" + this.c + ", buttons=" + this.d + ", running=" + this.e + ", startElapsedRealtime=" + this.f + ", startValueMs=" + this.g + ")";
    }
}
