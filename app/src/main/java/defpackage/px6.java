package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class px6 implements jm {
    public final cc7 a;
    public final long b;
    public final n63 c;
    public final j63 d;
    public final k63 e;
    public final n53 f;
    public final String g;
    public final long h;
    public final v10 i;
    public final dc7 j;
    public final kf4 k;
    public final long l;
    public final ga7 m;
    public final io6 n;
    public final jm5 o;
    public final mj2 p;

    public px6(long j, long j2, n63 n63Var, j63 j63Var, k63 k63Var, n53 n53Var, String str, long j3, v10 v10Var, dc7 dc7Var, kf4 kf4Var, long j4, ga7 ga7Var, io6 io6Var, int i) {
        this((i & 1) != 0 ? ef1.j : j, (i & 2) != 0 ? kd7.c : j2, (i & 4) != 0 ? null : n63Var, (i & 8) != 0 ? null : j63Var, (i & 16) != 0 ? null : k63Var, (i & 32) != 0 ? null : n53Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? kd7.c : j3, (i & 256) != 0 ? null : v10Var, (i & 512) != 0 ? null : dc7Var, (i & 1024) != 0 ? null : kf4Var, (i & 2048) != 0 ? ef1.j : j4, (i & 4096) != 0 ? null : ga7Var, (i & 8192) != 0 ? null : io6Var, (jm5) null);
    }

    public final boolean a(px6 px6Var) {
        if (this == px6Var) {
            return true;
        }
        return kd7.a(this.b, px6Var.b) && oz3.d(this.c, px6Var.c) && oz3.d(this.d, px6Var.d) && oz3.d(this.e, px6Var.e) && oz3.d(this.f, px6Var.f) && oz3.d(this.g, px6Var.g) && kd7.a(this.h, px6Var.h) && oz3.d(this.i, px6Var.i) && oz3.d(this.j, px6Var.j) && oz3.d(this.k, px6Var.k) && ef1.d(this.l, px6Var.l) && oz3.d(this.o, px6Var.o);
    }

    public final boolean b(px6 px6Var) {
        return oz3.d(this.a, px6Var.a) && oz3.d(this.m, px6Var.m) && oz3.d(this.n, px6Var.n) && oz3.d(this.p, px6Var.p);
    }

    public final px6 c(px6 px6Var) {
        if (px6Var == null) {
            return this;
        }
        cc7 cc7Var = px6Var.a;
        return qx6.a(this, cc7Var.a(), cc7Var.b(), cc7Var.c(), px6Var.b, px6Var.c, px6Var.d, px6Var.e, px6Var.f, px6Var.g, px6Var.h, px6Var.i, px6Var.j, px6Var.k, px6Var.l, px6Var.m, px6Var.n, px6Var.o, px6Var.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof px6)) {
            return false;
        }
        px6 px6Var = (px6) obj;
        return a(px6Var) && b(px6Var);
    }

    public final int hashCode() {
        cc7 cc7Var = this.a;
        long jA = cc7Var.a();
        int i = ef1.k;
        int iHashCode = Long.hashCode(jA) * 31;
        x80 x80VarB = cc7Var.b();
        int iHashCode2 = (Float.hashCode(cc7Var.c()) + ((iHashCode + (x80VarB != null ? x80VarB.hashCode() : 0)) * 31)) * 31;
        ld7[] ld7VarArr = kd7.b;
        int iC = uq1.c(iHashCode2, 31, this.b);
        n63 n63Var = this.c;
        int i2 = (iC + (n63Var != null ? n63Var.U : 0)) * 31;
        j63 j63Var = this.d;
        int iHashCode3 = (i2 + (j63Var != null ? Integer.hashCode(j63Var.a) : 0)) * 31;
        k63 k63Var = this.e;
        int iHashCode4 = (iHashCode3 + (k63Var != null ? Integer.hashCode(k63Var.a) : 0)) * 31;
        n53 n53Var = this.f;
        int iHashCode5 = (iHashCode4 + (n53Var != null ? n53Var.hashCode() : 0)) * 31;
        String str = this.g;
        int iC2 = uq1.c((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.h);
        v10 v10Var = this.i;
        int iHashCode6 = (iC2 + (v10Var != null ? Float.hashCode(v10Var.a) : 0)) * 31;
        dc7 dc7Var = this.j;
        int iHashCode7 = (iHashCode6 + (dc7Var != null ? dc7Var.hashCode() : 0)) * 31;
        kf4 kf4Var = this.k;
        int iC3 = uq1.c((iHashCode7 + (kf4Var != null ? kf4Var.U.hashCode() : 0)) * 31, 31, this.l);
        ga7 ga7Var = this.m;
        int i3 = (iC3 + (ga7Var != null ? ga7Var.a : 0)) * 31;
        io6 io6Var = this.n;
        int iHashCode8 = (i3 + (io6Var != null ? io6Var.hashCode() : 0)) * 31;
        jm5 jm5Var = this.o;
        int iHashCode9 = (iHashCode8 + (jm5Var != null ? jm5Var.hashCode() : 0)) * 31;
        mj2 mj2Var = this.p;
        return iHashCode9 + (mj2Var != null ? mj2Var.hashCode() : 0);
    }

    public final String toString() {
        cc7 cc7Var = this.a;
        String strJ = ef1.j(cc7Var.a());
        x80 x80VarB = cc7Var.b();
        float fC = cc7Var.c();
        String strF = kd7.f(this.b);
        String strF2 = kd7.f(this.h);
        String strJ2 = ef1.j(this.l);
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        sb.append(strJ);
        sb.append(", brush=");
        sb.append(x80VarB);
        sb.append(", alpha=");
        sb.append(fC);
        sb.append(", fontSize=");
        sb.append(strF);
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        hi0.w(sb, this.g, ", letterSpacing=", strF2, ", baselineShift=");
        sb.append(this.i);
        sb.append(", textGeometricTransform=");
        sb.append(this.j);
        sb.append(", localeList=");
        sb.append(this.k);
        sb.append(", background=");
        sb.append(strJ2);
        sb.append(", textDecoration=");
        sb.append(this.m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=");
        sb.append(this.o);
        sb.append(", drawStyle=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }

    public px6(cc7 cc7Var, long j, n63 n63Var, j63 j63Var, k63 k63Var, n53 n53Var, String str, long j2, v10 v10Var, dc7 dc7Var, kf4 kf4Var, long j3, ga7 ga7Var, io6 io6Var, jm5 jm5Var, mj2 mj2Var) {
        this.a = cc7Var;
        this.b = j;
        this.c = n63Var;
        this.d = j63Var;
        this.e = k63Var;
        this.f = n53Var;
        this.g = str;
        this.h = j2;
        this.i = v10Var;
        this.j = dc7Var;
        this.k = kf4Var;
        this.l = j3;
        this.m = ga7Var;
        this.n = io6Var;
        this.o = jm5Var;
        this.p = mj2Var;
    }

    public px6(long j, long j2, n63 n63Var, j63 j63Var, k63 k63Var, n53 n53Var, String str, long j3, v10 v10Var, dc7 dc7Var, kf4 kf4Var, long j4, ga7 ga7Var, io6 io6Var, jm5 jm5Var) {
        this(j != 16 ? new mg1(j) : bc7.a, j2, n63Var, j63Var, k63Var, n53Var, str, j3, v10Var, dc7Var, kf4Var, j4, ga7Var, io6Var, jm5Var, null);
    }
}
