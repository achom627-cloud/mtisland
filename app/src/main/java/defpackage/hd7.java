package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hd7 {
    public static final hd7 d = new hd7(0, 0, null, null, 0, 0, 0, null, 0, 16777215);
    public final px6 a;
    public final yh5 b;
    public final om5 c;

    /* JADX WARN: Illegal instructions before constructor call */
    public hd7(long j, long j2, n63 n63Var, n53 n53Var, long j3, int i, long j4, om5 om5Var, int i2, int i3) {
        long j5 = (i3 & 1) != 0 ? ef1.j : j;
        long j6 = (i3 & 2) != 0 ? kd7.c : j2;
        n63 n63Var2 = (i3 & 4) != 0 ? null : n63Var;
        n53 n53Var2 = (i3 & 32) != 0 ? null : n53Var;
        long j7 = (i3 & 128) != 0 ? kd7.c : j3;
        long j8 = ef1.j;
        int i4 = (32768 & i3) != 0 ? 0 : i;
        long j9 = (131072 & i3) != 0 ? kd7.c : j4;
        om5 om5Var2 = (524288 & i3) != 0 ? null : om5Var;
        om5 om5Var3 = om5Var2;
        this(new px6(j5, j6, n63Var2, (j63) null, (k63) null, n53Var2, (String) null, j7, (v10) null, (dc7) null, (kf4) null, j8, (ga7) null, (io6) null, om5Var2 != null ? om5Var2.a : null), new yh5(i4, 0, j9, null, om5Var3 != null ? om5Var3.b : null, null, (2097152 & i3) != 0 ? 0 : i2, (i3 & 4194304) == 0 ? 2 : 0, null), om5Var3);
    }

    public static hd7 a(hd7 hd7Var, long j, long j2, n63 n63Var, n53 n53Var, long j3, long j4, om5 om5Var, bd4 bd4Var, int i, int i2) {
        cc7 mg1Var;
        long jA = (i2 & 1) != 0 ? hd7Var.a.a.a() : j;
        long j5 = (i2 & 2) != 0 ? hd7Var.a.b : j2;
        n63 n63Var2 = (i2 & 4) != 0 ? hd7Var.a.c : n63Var;
        px6 px6Var = hd7Var.a;
        j63 j63Var = px6Var.d;
        k63 k63Var = px6Var.e;
        n53 n53Var2 = (i2 & 32) != 0 ? px6Var.f : n53Var;
        String str = (i2 & 64) != 0 ? px6Var.g : "tnum";
        long j6 = (i2 & 128) != 0 ? px6Var.h : j3;
        v10 v10Var = px6Var.i;
        dc7 dc7Var = px6Var.j;
        kf4 kf4Var = px6Var.k;
        long j7 = px6Var.l;
        ga7 ga7Var = px6Var.m;
        io6 io6Var = px6Var.n;
        mj2 mj2Var = px6Var.p;
        int i3 = (i2 & 32768) != 0 ? hd7Var.b.a : 3;
        int i4 = (i2 & ShadeBlockUserService.DISABLE_EXPAND) != 0 ? hd7Var.b.b : 1;
        long j8 = (i2 & 131072) != 0 ? hd7Var.b.c : j4;
        yh5 yh5Var = hd7Var.b;
        ec7 ec7Var = yh5Var.d;
        om5 om5Var2 = (i2 & 524288) != 0 ? hd7Var.c : om5Var;
        bd4 bd4Var2 = (i2 & 1048576) != 0 ? yh5Var.f : bd4Var;
        int i5 = (i2 & 2097152) != 0 ? yh5Var.g : i;
        int i6 = (i2 & 4194304) != 0 ? yh5Var.h : 1;
        yc7 yc7Var = yh5Var.i;
        if (ef1.d(jA, px6Var.a.a())) {
            mg1Var = px6Var.a;
        } else {
            mg1Var = jA != 16 ? new mg1(jA) : bc7.a;
        }
        return new hd7(new px6(mg1Var, j5, n63Var2, j63Var, k63Var, n53Var2, str, j6, v10Var, dc7Var, kf4Var, j7, ga7Var, io6Var, om5Var2 != null ? om5Var2.a : null, mj2Var), new yh5(i3, i4, j8, ec7Var, om5Var2 != null ? om5Var2.b : null, bd4Var2, i5, i6, yc7Var), om5Var2);
    }

    public static hd7 e(hd7 hd7Var, long j, long j2, n63 n63Var, n53 n53Var, long j3, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? kd7.c : j2;
        n63 n63Var2 = (i2 & 4) != 0 ? null : n63Var;
        n53 n53Var2 = (i2 & 32) != 0 ? null : n53Var;
        long j6 = (i2 & 128) != 0 ? kd7.c : j3;
        long j7 = ef1.j;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long j8 = (i2 & 131072) != 0 ? kd7.c : j4;
        px6 px6VarA = qx6.a(hd7Var.a, j, null, Float.NaN, j5, n63Var2, null, null, n53Var2, null, j6, null, null, null, j7, null, null, null, null);
        yh5 yh5VarA = zh5.a(hd7Var.b, i3, 0, j8, null, null, null, 0, 0, null);
        return (hd7Var.a == px6VarA && hd7Var.b == yh5VarA) ? hd7Var : new hd7(px6VarA, yh5VarA);
    }

    public final long b() {
        return this.a.a.a();
    }

    public final boolean c(hd7 hd7Var) {
        if (this != hd7Var) {
            return oz3.d(this.b, hd7Var.b) && this.a.a(hd7Var.a);
        }
        return true;
    }

    public final hd7 d(hd7 hd7Var) {
        return (hd7Var == null || hd7Var.equals(d)) ? this : new hd7(this.a.c(hd7Var.a), this.b.a(hd7Var.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hd7)) {
            return false;
        }
        hd7 hd7Var = (hd7) obj;
        return oz3.d(this.a, hd7Var.a) && oz3.d(this.b, hd7Var.b) && oz3.d(this.c, hd7Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        om5 om5Var = this.c;
        return iHashCode + (om5Var != null ? om5Var.hashCode() : 0);
    }

    public final String toString() {
        String strJ = ef1.j(b());
        px6 px6Var = this.a;
        x80 x80VarB = px6Var.a.b();
        float fC = px6Var.a.c();
        String strF = kd7.f(px6Var.b);
        n63 n63Var = px6Var.c;
        j63 j63Var = px6Var.d;
        k63 k63Var = px6Var.e;
        n53 n53Var = px6Var.f;
        String str = px6Var.g;
        String strF2 = kd7.f(px6Var.h);
        v10 v10Var = px6Var.i;
        dc7 dc7Var = px6Var.j;
        kf4 kf4Var = px6Var.k;
        String strJ2 = ef1.j(px6Var.l);
        ga7 ga7Var = px6Var.m;
        io6 io6Var = px6Var.n;
        mj2 mj2Var = px6Var.p;
        yh5 yh5Var = this.b;
        String strA = z87.a(yh5Var.a);
        String strA2 = ja7.a(yh5Var.b);
        String strF3 = kd7.f(yh5Var.c);
        ec7 ec7Var = yh5Var.d;
        bd4 bd4Var = yh5Var.f;
        String strA3 = vc4.a(yh5Var.g);
        String strA4 = qp3.a(yh5Var.h);
        yc7 yc7Var = yh5Var.i;
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append(strJ);
        sb.append(", brush=");
        sb.append(x80VarB);
        sb.append(", alpha=");
        sb.append(fC);
        sb.append(", fontSize=");
        sb.append(strF);
        sb.append(", fontWeight=");
        sb.append(n63Var);
        sb.append(", fontStyle=");
        sb.append(j63Var);
        sb.append(", fontSynthesis=");
        sb.append(k63Var);
        sb.append(", fontFamily=");
        sb.append(n53Var);
        sb.append(", fontFeatureSettings=");
        hi0.w(sb, str, ", letterSpacing=", strF2, ", baselineShift=");
        sb.append(v10Var);
        sb.append(", textGeometricTransform=");
        sb.append(dc7Var);
        sb.append(", localeList=");
        sb.append(kf4Var);
        sb.append(", background=");
        sb.append(strJ2);
        sb.append(", textDecoration=");
        sb.append(ga7Var);
        sb.append(", shadow=");
        sb.append(io6Var);
        sb.append(", drawStyle=");
        sb.append(mj2Var);
        sb.append(", textAlign=");
        sb.append(strA);
        sb.append(", textDirection=");
        hi0.w(sb, strA2, ", lineHeight=", strF3, ", textIndent=");
        sb.append(ec7Var);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(bd4Var);
        sb.append(", lineBreak=");
        sb.append(strA3);
        sb.append(", hyphens=");
        sb.append(strA4);
        sb.append(", textMotion=");
        sb.append(yc7Var);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public hd7(px6 px6Var, yh5 yh5Var) {
        jm5 jm5Var = px6Var.o;
        cm5 cm5Var = yh5Var.e;
        this(px6Var, yh5Var, (jm5Var == null && cm5Var == null) ? null : new om5(jm5Var, cm5Var));
    }

    public hd7(px6 px6Var, yh5 yh5Var, om5 om5Var) {
        this.a = px6Var;
        this.b = yh5Var;
        this.c = om5Var;
    }
}
