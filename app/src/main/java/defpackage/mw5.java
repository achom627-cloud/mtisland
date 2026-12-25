package defpackage;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mw5 {
    public final String a;
    public final String b;
    public final int c;
    public String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final Long i;
    public final ye j;
    public final Bitmap k;
    public final float l;
    public final boolean m;
    public final long n;
    public final PendingIntent o;
    public qq p;
    public final List q;
    public final a75 r;

    public /* synthetic */ mw5(String str, String str2, int i, String str3, String str4, String str5, String str6, Long l, ye yeVar, Bitmap bitmap, float f, boolean z, long j, PendingIntent pendingIntent, List list, int i2) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? -1 : i, null, str3, str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? null : l, (i2 & 512) != 0 ? null : yeVar, (i2 & 1024) != 0 ? null : bitmap, f, (i2 & 4096) != 0 ? false : z, (i2 & 8192) != 0 ? System.currentTimeMillis() : j, (i2 & 16384) != 0 ? null : pendingIntent, null, list, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mw5)) {
            return false;
        }
        mw5 mw5Var = (mw5) obj;
        return oz3.d(this.a, mw5Var.a) && oz3.d(this.b, mw5Var.b) && this.c == mw5Var.c && oz3.d(this.d, mw5Var.d) && oz3.d(this.e, mw5Var.e) && oz3.d(this.f, mw5Var.f) && oz3.d(this.g, mw5Var.g) && oz3.d(this.h, mw5Var.h) && oz3.d(this.i, mw5Var.i) && oz3.d(this.j, mw5Var.j) && oz3.d(this.k, mw5Var.k) && Float.compare(this.l, mw5Var.l) == 0 && this.m == mw5Var.m && this.n == mw5Var.n && oz3.d(this.o, mw5Var.o) && oz3.d(this.p, mw5Var.p) && oz3.d(this.q, mw5Var.q) && oz3.d(this.r, mw5Var.r);
    }

    public final int hashCode() {
        int iX = hi0.x(this.c, kq5.f(this.a.hashCode() * 31, 31, this.b), 31);
        String str = this.d;
        int iF = kq5.f(kq5.f(kq5.f(kq5.f((iX + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        Long l = this.i;
        int iHashCode = (iF + (l == null ? 0 : l.hashCode())) * 31;
        ye yeVar = this.j;
        int iHashCode2 = (iHashCode + (yeVar == null ? 0 : yeVar.hashCode())) * 31;
        Bitmap bitmap = this.k;
        int iC = uq1.c(kq5.g(kq5.d(this.l, (iHashCode2 + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31), 31, this.m), 31, this.n);
        PendingIntent pendingIntent = this.o;
        int iHashCode3 = (iC + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        qq qqVar = this.p;
        int iD = uq1.d(this.q, (iHashCode3 + (qqVar == null ? 0 : qqVar.hashCode())) * 31, 31);
        a75 a75Var = this.r;
        return iD + (a75Var != null ? a75Var.hashCode() : 0);
    }

    public final String toString() {
        String str = this.d;
        qq qqVar = this.p;
        StringBuilder sbO = uq1.o("ProgressNotificationItem(key=", this.a, ", packageName=", this.b, ", id=");
        sbO.append(this.c);
        sbO.append(", appName=");
        sbO.append(str);
        sbO.append(", title=");
        hi0.w(sbO, this.e, ", text=", this.f, ", subText=");
        hi0.w(sbO, this.g, ", chipText=", this.h, ", chipTime=");
        sbO.append(this.i);
        sbO.append(", chipIcon=");
        sbO.append(this.j);
        sbO.append(", picture=");
        sbO.append(this.k);
        sbO.append(", progress=");
        sbO.append(this.l);
        sbO.append(", interminate=");
        sbO.append(this.m);
        sbO.append(", whenTime=");
        sbO.append(this.n);
        sbO.append(", clickIntent=");
        sbO.append(this.o);
        sbO.append(", appIcons=");
        sbO.append(qqVar);
        sbO.append(", buttons=");
        sbO.append(this.q);
        sbO.append(", currentInputButton=");
        sbO.append(this.r);
        sbO.append(")");
        return sbO.toString();
    }

    public mw5(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, Long l, ye yeVar, Bitmap bitmap, float f, boolean z, long j, PendingIntent pendingIntent, qq qqVar, List list, a75 a75Var) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = l;
        this.j = yeVar;
        this.k = bitmap;
        this.l = f;
        this.m = z;
        this.n = j;
        this.o = pendingIntent;
        this.p = qqVar;
        this.q = list;
        this.r = a75Var;
    }
}
