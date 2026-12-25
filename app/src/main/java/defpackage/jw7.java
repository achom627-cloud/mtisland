package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jw7 {
    public final long a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final rq1 h;
    public final float i;
    public final float j;
    public final long k;
    public final float l;
    public final float m;
    public final long n;
    public final float o;
    public final long p;
    public final float q;
    public final long r;
    public final float s;
    public final int t;
    public final float u;

    public jw7(long j, long j2, float f, float f2, float f3, float f4, float f5, rq1 rq1Var, float f6, float f7, long j3, float f8, float f9, long j4, float f10, long j5, float f11, long j6, float f12, int i, float f13) {
        this.a = j;
        this.b = j2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = rq1Var;
        this.i = f6;
        this.j = f7;
        this.k = j3;
        this.l = f8;
        this.m = f9;
        this.n = j4;
        this.o = f10;
        this.p = j5;
        this.q = f11;
        this.r = j6;
        this.s = f12;
        this.t = i;
        this.u = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jw7) {
            jw7 jw7Var = (jw7) obj;
            if (ef1.d(this.a, jw7Var.a) && ef1.d(this.b, jw7Var.b) && Float.compare(this.c, jw7Var.c) == 0 && Float.compare(this.d, jw7Var.d) == 0 && Float.compare(this.e, jw7Var.e) == 0 && Float.compare(this.f, jw7Var.f) == 0 && Float.compare(this.g, jw7Var.g) == 0 && this.h == jw7Var.h && Float.compare(this.i, jw7Var.i) == 0 && Float.compare(this.j, jw7Var.j) == 0 && ef1.d(this.k, jw7Var.k) && Float.compare(this.l, jw7Var.l) == 0 && Float.compare(this.m, jw7Var.m) == 0 && ef1.d(this.n, jw7Var.n) && Float.compare(this.o, jw7Var.o) == 0 && ef1.d(this.p, jw7Var.p) && Float.compare(this.q, jw7Var.q) == 0 && ef1.d(this.r, jw7Var.r) && Float.compare(this.s, jw7Var.s) == 0 && this.t == jw7Var.t && Float.compare(this.u, jw7Var.u) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = ef1.k;
        return Float.hashCode(this.u) + hi0.x(this.t, kq5.d(this.s, uq1.c(kq5.d(this.q, uq1.c(kq5.d(this.o, uq1.c(kq5.d(this.m, kq5.d(this.l, uq1.c(kq5.d(this.j, kq5.d(this.i, (this.h.hashCode() + kq5.d(this.g, kq5.d(this.f, kq5.d(this.e, kq5.d(this.d, kq5.d(this.c, uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31), 31), 31), 31), 31)) * 31, 31), 31), 31, this.k), 31), 31), 31, this.n), 31), 31, this.p), 31), 31, this.r), 31), 31);
    }

    public final String toString() {
        String strJ = ef1.j(this.a);
        String strJ2 = ef1.j(this.b);
        String strJ3 = ef1.j(this.k);
        String strJ4 = ef1.j(this.n);
        String strJ5 = ef1.j(this.p);
        String strJ6 = ef1.j(this.r);
        StringBuilder sbO = uq1.o("WaveLook(waveColor=", strJ, ", sparkleColor=", strJ2, ", sparklePx=");
        hi0.v(sbO, this.c, ", radiusScale=", this.d, ", drift=");
        hi0.v(sbO, this.e, ", reflection=", this.f, ", frontGlow=");
        sbO.append(this.g);
        sbO.append(", corner=");
        sbO.append(this.h);
        sbO.append(", edgeGlow=");
        hi0.v(sbO, this.i, ", edgeWidthPx=", this.j, ", edgeColor=");
        sbO.append(strJ3);
        sbO.append(", ringWidth=");
        sbO.append(this.l);
        sbO.append(", softness=");
        sbO.append(this.m);
        sbO.append(", holdGlowColor=");
        sbO.append(strJ4);
        sbO.append(", holdGlowRadiusPx=");
        sbO.append(this.o);
        sbO.append(", holdEdgeColor=");
        sbO.append(strJ5);
        sbO.append(", holdEdgeReachPx=");
        sbO.append(this.q);
        sbO.append(", holdSparkleColor=");
        sbO.append(strJ6);
        sbO.append(", holdSparkleRadiusPx=");
        sbO.append(this.s);
        sbO.append(", trailMs=");
        sbO.append(this.t);
        sbO.append(", tapWaveBand=");
        sbO.append(this.u);
        sbO.append(")");
        return sbO.toString();
    }
}
