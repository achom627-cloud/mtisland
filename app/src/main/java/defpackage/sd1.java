package defpackage;

import android.app.PendingIntent;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sd1 {
    public final String a;
    public final String b;
    public final PendingIntent c;
    public final long d;
    public final long e;
    public final long f;
    public final boolean g;
    public final boolean h;
    public final ArrayList i;
    public final List j;
    public final long k;

    public sd1(String str, String str2, PendingIntent pendingIntent, long j, long j2, long j3, boolean z, boolean z2, ArrayList arrayList, List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.a = str;
        this.b = str2;
        this.c = pendingIntent;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z;
        this.h = z2;
        this.i = arrayList;
        this.j = list;
        this.k = jElapsedRealtime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd1)) {
            return false;
        }
        sd1 sd1Var = (sd1) obj;
        return oz3.d(this.a, sd1Var.a) && oz3.d(this.b, sd1Var.b) && oz3.d(this.c, sd1Var.c) && this.d == sd1Var.d && this.e == sd1Var.e && this.f == sd1Var.f && this.g == sd1Var.g && this.h == sd1Var.h && oz3.d(this.i, sd1Var.i) && oz3.d(this.j, sd1Var.j) && this.k == sd1Var.k;
    }

    public final int hashCode() {
        return Long.hashCode(this.k) + uq1.d(this.j, (this.i.hashCode() + kq5.g(kq5.g(uq1.c(uq1.c(uq1.c((this.c.hashCode() + kq5.f(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("ClockNotificationItem(key=", this.a, ", packageName=", this.b, ", clickIntent=");
        sbO.append(this.c);
        sbO.append(", whenTime=");
        sbO.append(this.d);
        kq5.A(sbO, ", postTime=", this.e, ", clockTime=");
        sbO.append(this.f);
        sbO.append(", isRunning=");
        sbO.append(this.g);
        sbO.append(", countDown=");
        sbO.append(this.h);
        sbO.append(", texts=");
        sbO.append(this.i);
        sbO.append(", buttons=");
        sbO.append(this.j);
        sbO.append(", parsedAtElapsedRealtime=");
        return j33.p(sbO, this.k, ")");
    }
}
