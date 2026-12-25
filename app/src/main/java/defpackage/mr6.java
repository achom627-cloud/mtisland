package defpackage;

import android.graphics.Bitmap;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mr6 {
    public long a;
    public long b;
    public String c;
    public nr6 d;
    public float e;
    public boolean f;
    public boolean g;
    public er3 h;
    public jr3 i;
    public long j;
    public boolean k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;
    public int t;
    public Bitmap u;
    public Bitmap v;
    public ye w;
    public ye x;

    public /* synthetic */ mr6(long j, long j2, nr6 nr6Var, String str, ye yeVar, ye yeVar2, int i) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, "", (i & 8) != 0 ? nr6.U : nr6Var, 1.2f, true, true, er3.W, jr3.V, 0L, true, null, null, null, (i & 16384) != 0 ? null : str, "", "", "", "", 0, null, null, (4194304 & i) != 0 ? null : yeVar, (i & 8388608) != 0 ? null : yeVar2);
    }

    public static mr6 a(mr6 mr6Var, long j, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2) {
        long j2 = mr6Var.a;
        long j3 = (i2 & 2) != 0 ? mr6Var.b : j;
        String str7 = mr6Var.c;
        long j4 = j3;
        nr6 nr6Var = mr6Var.d;
        float f = mr6Var.e;
        boolean z = mr6Var.f;
        boolean z2 = mr6Var.g;
        er3 er3Var = mr6Var.h;
        jr3 jr3Var = mr6Var.i;
        long j5 = mr6Var.j;
        boolean z3 = mr6Var.k;
        String str8 = (i2 & 2048) != 0 ? mr6Var.l : str;
        String str9 = (i2 & 4096) != 0 ? mr6Var.m : str2;
        String str10 = mr6Var.n;
        String str11 = mr6Var.o;
        String str12 = (i2 & 32768) != 0 ? mr6Var.p : str3;
        String str13 = (i2 & ShadeBlockUserService.DISABLE_EXPAND) != 0 ? mr6Var.q : str4;
        String str14 = (i2 & 131072) != 0 ? mr6Var.r : str5;
        String str15 = (i2 & 262144) != 0 ? mr6Var.s : str6;
        int i3 = (i2 & 524288) != 0 ? mr6Var.t : i;
        Bitmap bitmap = mr6Var.u;
        Bitmap bitmap2 = mr6Var.v;
        ye yeVar = mr6Var.w;
        ye yeVar2 = mr6Var.x;
        mr6Var.getClass();
        mr6Var.getClass();
        mr6Var.getClass();
        str7.getClass();
        nr6Var.getClass();
        er3Var.getClass();
        jr3Var.getClass();
        str12.getClass();
        str13.getClass();
        str14.getClass();
        str15.getClass();
        return new mr6(j2, j4, str7, nr6Var, f, z, z2, er3Var, jr3Var, j5, z3, str8, str9, str10, str11, str12, str13, str14, str15, i3, bitmap, bitmap2, yeVar, yeVar2);
    }

    public final tm0 b() {
        int iOrdinal = this.d.ordinal();
        if (iOrdinal == 0) {
            String str = this.o;
            if (str != null) {
                return new im0(str);
            }
            return null;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                return null;
            }
            return new rm0(this.r, this.p, this.q);
        }
        String str2 = this.m;
        if (str2 != null) {
            return new hm0(str2);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mr6)) {
            return false;
        }
        mr6 mr6Var = (mr6) obj;
        return this.a == mr6Var.a && this.b == mr6Var.b && oz3.d(this.c, mr6Var.c) && this.d == mr6Var.d && Float.compare(this.e, mr6Var.e) == 0 && this.f == mr6Var.f && this.g == mr6Var.g && this.h == mr6Var.h && this.i == mr6Var.i && this.j == mr6Var.j && this.k == mr6Var.k && oz3.d(this.l, mr6Var.l) && oz3.d(this.m, mr6Var.m) && oz3.d(this.n, mr6Var.n) && oz3.d(this.o, mr6Var.o) && oz3.d(this.p, mr6Var.p) && oz3.d(this.q, mr6Var.q) && oz3.d(this.r, mr6Var.r) && oz3.d(this.s, mr6Var.s) && this.t == mr6Var.t && oz3.d(this.u, mr6Var.u) && oz3.d(this.v, mr6Var.v) && oz3.d(this.w, mr6Var.w) && oz3.d(this.x, mr6Var.x);
    }

    public final int hashCode() {
        int iG = kq5.g(uq1.c((this.i.hashCode() + ((this.h.hashCode() + kq5.g(kq5.g(kq5.d(this.e, (this.d.hashCode() + kq5.f(uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31, 31), 31, this.f), 31, this.g)) * 31)) * 31, 31, this.j), 31, this.k);
        String str = this.l;
        int iHashCode = (iG + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.m;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.n;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.o;
        int iX = hi0.x(this.t, kq5.f(kq5.f(kq5.f(kq5.f((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31);
        Bitmap bitmap = this.u;
        int iHashCode4 = (iX + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.v;
        int iHashCode5 = (iHashCode4 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        ye yeVar = this.w;
        int iHashCode6 = (iHashCode5 + (yeVar == null ? 0 : yeVar.hashCode())) * 31;
        ye yeVar2 = this.x;
        return (iHashCode6 + (yeVar2 != null ? yeVar2.hashCode() : 0)) * 961;
    }

    public final String toString() {
        long j = this.a;
        long j2 = this.b;
        String str = this.c;
        nr6 nr6Var = this.d;
        float f = this.e;
        boolean z = this.f;
        boolean z2 = this.g;
        er3 er3Var = this.h;
        jr3 jr3Var = this.i;
        long j3 = this.j;
        boolean z3 = this.k;
        String str2 = this.l;
        String str3 = this.m;
        String str4 = this.n;
        String str5 = this.o;
        String str6 = this.p;
        String str7 = this.q;
        String str8 = this.r;
        String str9 = this.s;
        int i = this.t;
        Bitmap bitmap = this.u;
        Bitmap bitmap2 = this.v;
        ye yeVar = this.w;
        ye yeVar2 = this.x;
        StringBuilder sbS = kq5.s(j, "Shortcut(shortcutId=", ", cardId=");
        sbS.append(j2);
        sbS.append(", name=");
        sbS.append(str);
        sbS.append(", shortcutType=");
        sbS.append(nr6Var);
        sbS.append(", scale=");
        sbS.append(f);
        sbS.append(", collapseOnClick=");
        sbS.append(z);
        sbS.append(", vibration=");
        sbS.append(z2);
        sbS.append(", shapeType=");
        sbS.append(er3Var);
        sbS.append(", iconType=");
        sbS.append(jr3Var);
        kq5.A(sbS, ", colorCombinationId=", j3, ", colorCombinationIdDefault=");
        sbS.append(z3);
        sbS.append(", contactLabel=");
        sbS.append(str2);
        sbS.append(", phoneNumber=");
        hi0.w(sbS, str3, ", contactPhotoUri=", str4, ", intentString=");
        hi0.w(sbS, str5, ", intentDataExtrasKeyOne=", str6, ", intentDataExtrasValueOne=");
        hi0.w(sbS, str7, ", intentDataBroadcastAction=", str8, ", intentIconName=");
        sbS.append(str9);
        sbS.append(", intentIconType=");
        sbS.append(i);
        sbS.append(", foregroundBitmap=");
        sbS.append(bitmap);
        sbS.append(", monochromeForegroundBitmap=");
        sbS.append(bitmap2);
        sbS.append(", iconBitmapCard=");
        sbS.append(yeVar);
        sbS.append(", iconMonochromeBitmapCard=");
        sbS.append(yeVar2);
        sbS.append(", iconBitmapCardMonochromeDay=null, iconBitmapCardMonochromeNight=null)");
        return sbS.toString();
    }

    public mr6(long j, long j2, String str, nr6 nr6Var, float f, boolean z, boolean z2, er3 er3Var, jr3 jr3Var, long j3, boolean z3, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Bitmap bitmap, Bitmap bitmap2, ye yeVar, ye yeVar2) {
        nr6Var.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = nr6Var;
        this.e = f;
        this.f = z;
        this.g = z2;
        this.h = er3Var;
        this.i = jr3Var;
        this.j = j3;
        this.k = z3;
        this.l = str2;
        this.m = str3;
        this.n = str4;
        this.o = str5;
        this.p = str6;
        this.q = str7;
        this.r = str8;
        this.s = str9;
        this.t = i;
        this.u = bitmap;
        this.v = bitmap2;
        this.w = yeVar;
        this.x = yeVar2;
    }
}
