package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xc3 {
    public final boolean a;
    public final j21 b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final rc3 h;
    public final int i;
    public final int j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final int n;
    public final String o;
    public final int p;
    public final k1 q;
    public final int r;
    public final int s;
    public final int t;
    public final String u;
    public final pv4 v;
    public final rr w;
    public final long x;
    public final a55 y;
    public final long z;

    public /* synthetic */ xc3(boolean z, j21 j21Var, int i, String str, String str2, String str3, String str4, int i2) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? j21.X : j21Var, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4, rc3.U, 0, 2, 2, false, true, 0, "", 2, k1.U, 0, 0, 0, "", pv4.Z, rr.W, 0L, a55.WRITE, 0L);
    }

    public static xc3 a(xc3 xc3Var, int i, String str, String str2, String str3, rc3 rc3Var, int i2, int i3, int i4, boolean z, boolean z2, int i5, String str4, int i6, k1 k1Var, int i7, int i8, int i9, String str5, pv4 pv4Var, rr rrVar, long j, a55 a55Var, long j2, int i10) {
        boolean z3 = (i10 & 1) != 0 ? xc3Var.a : true;
        j21 j21Var = xc3Var.b;
        int i11 = (i10 & 4) != 0 ? xc3Var.c : i;
        String str6 = xc3Var.d;
        String str7 = (i10 & 16) != 0 ? xc3Var.e : str;
        String str8 = (i10 & 32) != 0 ? xc3Var.f : str2;
        String str9 = (i10 & 64) != 0 ? xc3Var.g : str3;
        rc3 rc3Var2 = (i10 & 128) != 0 ? xc3Var.h : rc3Var;
        int i12 = (i10 & 256) != 0 ? xc3Var.i : i2;
        int i13 = (i10 & 512) != 0 ? xc3Var.j : i3;
        int i14 = (i10 & 1024) != 0 ? xc3Var.k : i4;
        boolean z4 = (i10 & 2048) != 0 ? xc3Var.l : z;
        boolean z5 = (i10 & 4096) != 0 ? xc3Var.m : z2;
        int i15 = (i10 & 8192) != 0 ? xc3Var.n : i5;
        String str10 = (i10 & 16384) != 0 ? xc3Var.o : str4;
        int i16 = (32768 & i10) != 0 ? xc3Var.p : i6;
        k1 k1Var2 = (65536 & i10) != 0 ? xc3Var.q : k1Var;
        int i17 = (131072 & i10) != 0 ? xc3Var.r : i7;
        int i18 = (262144 & i10) != 0 ? xc3Var.s : i8;
        int i19 = (524288 & i10) != 0 ? xc3Var.t : i9;
        String str11 = (1048576 & i10) != 0 ? xc3Var.u : str5;
        pv4 pv4Var2 = (2097152 & i10) != 0 ? xc3Var.v : pv4Var;
        rr rrVar2 = (4194304 & i10) != 0 ? xc3Var.w : rrVar;
        long j3 = (8388608 & i10) != 0 ? xc3Var.x : j;
        a55 a55Var2 = (16777216 & i10) != 0 ? xc3Var.y : a55Var;
        long j4 = (i10 & 33554432) != 0 ? xc3Var.z : j2;
        xc3Var.getClass();
        j21Var.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        rc3Var2.getClass();
        str10.getClass();
        k1Var2.getClass();
        str11.getClass();
        pv4Var2.getClass();
        rrVar2.getClass();
        a55Var2.getClass();
        return new xc3(z3, j21Var, i11, str6, str7, str8, str9, rc3Var2, i12, i13, i14, z4, z5, i15, str10, i16, k1Var2, i17, i18, i19, str11, pv4Var2, rrVar2, j3, a55Var2, j4);
    }

    public final boolean b() {
        return this.c == 16 && this.i != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc3)) {
            return false;
        }
        xc3 xc3Var = (xc3) obj;
        return this.a == xc3Var.a && this.b == xc3Var.b && this.c == xc3Var.c && oz3.d(this.d, xc3Var.d) && oz3.d(this.e, xc3Var.e) && oz3.d(this.f, xc3Var.f) && oz3.d(this.g, xc3Var.g) && this.h == xc3Var.h && this.i == xc3Var.i && this.j == xc3Var.j && this.k == xc3Var.k && this.l == xc3Var.l && this.m == xc3Var.m && this.n == xc3Var.n && oz3.d(this.o, xc3Var.o) && this.p == xc3Var.p && this.q == xc3Var.q && this.r == xc3Var.r && this.s == xc3Var.s && this.t == xc3Var.t && oz3.d(this.u, xc3Var.u) && this.v == xc3Var.v && this.w == xc3Var.w && this.x == xc3Var.x && this.y == xc3Var.y && this.z == xc3Var.z;
    }

    public final int hashCode() {
        return Long.hashCode(this.z) + ((this.y.hashCode() + uq1.c((this.w.hashCode() + ((this.v.hashCode() + kq5.f(hi0.x(this.t, hi0.x(this.s, hi0.x(this.r, (this.q.hashCode() + hi0.x(this.p, kq5.f(hi0.x(this.n, kq5.g(kq5.g(hi0.x(this.k, hi0.x(this.j, hi0.x(this.i, (this.h.hashCode() + kq5.f(kq5.f(kq5.f(kq5.f(hi0.x(this.c, (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g)) * 31, 31), 31), 31), 31, this.l), 31, this.m), 31), 31, this.o), 31)) * 31, 31), 31), 31), 31, this.u)) * 31)) * 31, 31, this.x)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GestureSettings(isEnabled=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", actionId=");
        sb.append(this.c);
        sb.append(", packageName=");
        sb.append(this.d);
        sb.append(", broadcastAction=");
        hi0.w(sb, this.e, ", broadcastKeyOne=", this.f, ", broadcastValueOne=");
        sb.append(this.g);
        sb.append(", mediaAction=");
        sb.append(this.h);
        sb.append(", widgetId=");
        sb.append(this.i);
        sb.append(", widgetSizeWidth=");
        sb.append(this.j);
        sb.append(", widgetSizeHeight=");
        sb.append(this.k);
        sb.append(", widgetAutoClose=");
        sb.append(this.l);
        sb.append(", swipeUpClose=");
        sb.append(this.m);
        sb.append(", widgetTheme=");
        sb.append(this.n);
        sb.append(", qrText=");
        sb.append(this.o);
        sb.append(", qrSize=");
        sb.append(this.p);
        sb.append(", accessibilityAction=");
        sb.append(this.q);
        sb.append(", settingsScreenTypeId=");
        sb.append(this.r);
        sb.append(", swipeGestureDirectionId=");
        sb.append(this.s);
        sb.append(", swipeGestureIntensity=");
        sb.append(this.t);
        sb.append(", phoneNumber=");
        sb.append(this.u);
        sb.append(", multiCardsAction=");
        sb.append(this.v);
        sb.append(", appSearchStyle=");
        sb.append(this.w);
        sb.append(", appSearchColorCombinationId=");
        sb.append(this.x);
        sb.append(", notesAction=");
        sb.append(this.y);
        sb.append(", notesColorCombinationId=");
        return j33.p(sb, this.z, ")");
    }

    public xc3(boolean z, j21 j21Var, int i, String str, String str2, String str3, String str4, rc3 rc3Var, int i2, int i3, int i4, boolean z2, boolean z3, int i5, String str5, int i6, k1 k1Var, int i7, int i8, int i9, String str6, pv4 pv4Var, rr rrVar, long j, a55 a55Var, long j2) {
        j21Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = z;
        this.b = j21Var;
        this.c = i;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = rc3Var;
        this.i = i2;
        this.j = i3;
        this.k = i4;
        this.l = z2;
        this.m = z3;
        this.n = i5;
        this.o = str5;
        this.p = i6;
        this.q = k1Var;
        this.r = i7;
        this.s = i8;
        this.t = i9;
        this.u = str6;
        this.v = pv4Var;
        this.w = rrVar;
        this.x = j;
        this.y = a55Var;
        this.z = j2;
    }
}
