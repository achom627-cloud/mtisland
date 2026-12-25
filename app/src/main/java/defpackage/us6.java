package defpackage;

import android.app.PendingIntent;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class us6 {
    public final String a;
    public final String b;
    public final String c;
    public final PendingIntent d;
    public final long e;
    public final long f;
    public final long g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final Integer l;
    public final Integer m;
    public final ye n;
    public final ye o;
    public final qq p;
    public final List q;
    public final a75 r;
    public final x83 s;
    public final x83 t;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ us6(String str, String str2, String str3, List list, int i) {
        int i2 = 2;
        this("", "", (i & 4) != 0 ? "" : str, null, System.currentTimeMillis(), System.currentTimeMillis(), System.currentTimeMillis(), str2, "", str3, "", null, null, null, null, null, (i & ShadeBlockUserService.DISABLE_EXPAND) != 0 ? kr2.U : list, null, new gg1(i2), new gg1(i2));
    }

    public static us6 a(us6 us6Var, a75 a75Var) {
        String str = us6Var.a;
        String str2 = us6Var.b;
        String str3 = us6Var.c;
        PendingIntent pendingIntent = us6Var.d;
        long j = us6Var.e;
        long j2 = us6Var.f;
        long j3 = us6Var.g;
        String str4 = us6Var.h;
        String str5 = us6Var.i;
        String str6 = us6Var.j;
        String str7 = us6Var.k;
        Integer num = us6Var.l;
        Integer num2 = us6Var.m;
        ye yeVar = us6Var.n;
        ye yeVar2 = us6Var.o;
        qq qqVar = us6Var.p;
        List list = us6Var.q;
        x83 x83Var = us6Var.s;
        x83 x83Var2 = us6Var.t;
        us6Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        list.getClass();
        x83Var.getClass();
        x83Var2.getClass();
        return new us6(str, str2, str3, pendingIntent, j, j2, j3, str4, str5, str6, str7, num, num2, yeVar, yeVar2, qqVar, list, a75Var, x83Var, x83Var2);
    }

    public final String b() {
        String str = this.j;
        if (r27.G(str)) {
            str = this.k;
        }
        Pattern patternCompile = Pattern.compile("\\s+");
        patternCompile.getClass();
        str.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll(" ");
        strReplaceAll.getClass();
        return r27.Z(strReplaceAll).toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof us6)) {
            return false;
        }
        us6 us6Var = (us6) obj;
        return oz3.d(this.a, us6Var.a) && oz3.d(this.b, us6Var.b) && oz3.d(this.c, us6Var.c) && oz3.d(this.d, us6Var.d) && this.e == us6Var.e && this.f == us6Var.f && this.g == us6Var.g && oz3.d(this.h, us6Var.h) && oz3.d(this.i, us6Var.i) && oz3.d(this.j, us6Var.j) && oz3.d(this.k, us6Var.k) && oz3.d(this.l, us6Var.l) && oz3.d(this.m, us6Var.m) && oz3.d(this.n, us6Var.n) && oz3.d(this.o, us6Var.o) && oz3.d(this.p, us6Var.p) && oz3.d(this.q, us6Var.q) && oz3.d(this.r, us6Var.r) && oz3.d(this.s, us6Var.s) && oz3.d(this.t, us6Var.t);
    }

    public final int hashCode() {
        int iF = kq5.f(kq5.f(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        PendingIntent pendingIntent = this.d;
        int iF2 = kq5.f(kq5.f(kq5.f(kq5.f(uq1.c(uq1.c(uq1.c((iF + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k);
        Integer num = this.l;
        int iHashCode = (iF2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.m;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        ye yeVar = this.n;
        int iHashCode3 = (iHashCode2 + (yeVar == null ? 0 : yeVar.hashCode())) * 31;
        ye yeVar2 = this.o;
        int iHashCode4 = (iHashCode3 + (yeVar2 == null ? 0 : yeVar2.hashCode())) * 31;
        qq qqVar = this.p;
        int iD = uq1.d(this.q, (iHashCode4 + (qqVar == null ? 0 : qqVar.hashCode())) * 31, 31);
        a75 a75Var = this.r;
        return this.t.hashCode() + ((this.s.hashCode() + ((iD + (a75Var != null ? a75Var.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("SimplifiedNotificationItem(key=", this.a, ", packageName=", this.b, ", appName=");
        sbO.append(this.c);
        sbO.append(", clickIntent=");
        sbO.append(this.d);
        sbO.append(", messageTime=");
        sbO.append(this.e);
        kq5.A(sbO, ", whenTime=", this.f, ", postTime=");
        sbO.append(this.g);
        sbO.append(", title=");
        sbO.append(this.h);
        hi0.w(sbO, ", conversationTitle=", this.i, ", text=", this.j);
        sbO.append(", bigText=");
        sbO.append(this.k);
        sbO.append(", primaryColor=");
        sbO.append(this.l);
        sbO.append(", secondaryColor=");
        sbO.append(this.m);
        sbO.append(", contactIcon=");
        sbO.append(this.n);
        sbO.append(", image=");
        sbO.append(this.o);
        sbO.append(", appIcons=");
        sbO.append(this.p);
        sbO.append(", buttons=");
        sbO.append(this.q);
        sbO.append(", currentInputButton=");
        sbO.append(this.r);
        sbO.append(", onLaunchNotification=");
        sbO.append(this.s);
        sbO.append(", onRemoveNotification=");
        sbO.append(this.t);
        sbO.append(")");
        return sbO.toString();
    }

    public us6(String str, String str2, String str3, PendingIntent pendingIntent, long j, long j2, long j3, String str4, String str5, String str6, String str7, Integer num, Integer num2, ye yeVar, ye yeVar2, qq qqVar, List list, a75 a75Var, x83 x83Var, x83 x83Var2) {
        str3.getClass();
        str4.getClass();
        str6.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = pendingIntent;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = str7;
        this.l = num;
        this.m = num2;
        this.n = yeVar;
        this.o = yeVar2;
        this.p = qqVar;
        this.q = list;
        this.r = a75Var;
        this.s = x83Var;
        this.t = x83Var2;
    }
}
