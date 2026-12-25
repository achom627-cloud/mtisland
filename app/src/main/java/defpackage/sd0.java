package defpackage;

import android.app.PendingIntent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sd0 {
    public final String a;
    public final String b;
    public final String c;
    public final PendingIntent d;
    public final long e;
    public final Long f;
    public final List g;

    public sd0(String str, String str2, String str3, PendingIntent pendingIntent, long j, Long l, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = pendingIntent;
        this.e = j;
        this.f = l;
        this.g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd0)) {
            return false;
        }
        sd0 sd0Var = (sd0) obj;
        return this.a.equals(sd0Var.a) && this.b.equals(sd0Var.b) && this.c.equals(sd0Var.c) && oz3.d(this.d, sd0Var.d) && this.e == sd0Var.e && oz3.d(this.f, sd0Var.f) && this.g.equals(sd0Var.g);
    }

    public final int hashCode() {
        int iF = kq5.f(kq5.f(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        PendingIntent pendingIntent = this.d;
        int iC = uq1.c((iF + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31, 31, this.e);
        Long l = this.f;
        return this.g.hashCode() + ((iC + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("CallNotificationItem(key=", this.a, ", packageName=", this.b, ", title=");
        sbO.append(this.c);
        sbO.append(", clickIntent=");
        sbO.append(this.d);
        sbO.append(", whenTime=");
        sbO.append(this.e);
        sbO.append(", startedAt=");
        sbO.append(this.f);
        sbO.append(", buttons=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }
}
