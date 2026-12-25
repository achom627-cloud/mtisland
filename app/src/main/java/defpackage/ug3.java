package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ug3 extends qu4 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final long h;
    public final mo6 i;
    public final boolean j;
    public final p00 k;
    public final long l;
    public final long m;
    public final int n;
    public final x54 o;

    public ug3(float f, float f2, float f3, float f4, float f5, float f6, long j, mo6 mo6Var, boolean z, p00 p00Var, long j2, long j3, int i, x54 x54Var) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = f6;
        this.h = j;
        this.i = mo6Var;
        this.j = z;
        this.k = p00Var;
        this.l = j2;
        this.m = j3;
        this.n = i;
        this.o = x54Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ss6 ss6Var = new ss6();
        ss6Var.i0 = this.b;
        ss6Var.j0 = this.c;
        ss6Var.k0 = this.d;
        ss6Var.l0 = this.e;
        ss6Var.m0 = this.f;
        ss6Var.n0 = this.g;
        ss6Var.o0 = 8.0f;
        ss6Var.p0 = this.h;
        ss6Var.q0 = this.i;
        ss6Var.r0 = this.j;
        ss6Var.s0 = this.k;
        ss6Var.t0 = this.l;
        ss6Var.u0 = this.m;
        ss6Var.v0 = this.n;
        ss6Var.w0 = 3;
        ss6Var.x0 = this.o;
        ss6Var.y0 = new wv5(26, ss6Var);
        return ss6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ug3)) {
            return false;
        }
        ug3 ug3Var = (ug3) obj;
        return Float.compare(this.b, ug3Var.b) == 0 && Float.compare(this.c, ug3Var.c) == 0 && Float.compare(this.d, ug3Var.d) == 0 && Float.compare(this.e, ug3Var.e) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f, ug3Var.f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.g, ug3Var.g) == 0 && Float.compare(8.0f, 8.0f) == 0 && qh7.a(this.h, ug3Var.h) && oz3.d(this.i, ug3Var.i) && this.j == ug3Var.j && oz3.d(this.k, ug3Var.k) && ef1.d(this.l, ug3Var.l) && ef1.d(this.m, ug3Var.m) && this.n == ug3Var.n && oz3.d(this.o, ug3Var.o);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ss6 ss6Var = (ss6) ku4Var;
        ss6Var.i0 = this.b;
        ss6Var.j0 = this.c;
        ss6Var.k0 = this.d;
        ss6Var.l0 = this.e;
        ss6Var.m0 = this.f;
        ss6Var.n0 = this.g;
        ss6Var.o0 = 8.0f;
        ss6Var.p0 = this.h;
        ss6Var.q0 = this.i;
        ss6Var.r0 = this.j;
        ss6Var.s0 = this.k;
        ss6Var.t0 = this.l;
        ss6Var.u0 = this.m;
        ss6Var.v0 = this.n;
        ss6Var.w0 = 3;
        ss6Var.x0 = this.o;
        k8a.d(ss6Var, ss6Var.y0);
    }

    public final int hashCode() {
        int iD = kq5.d(8.0f, kq5.d(this.g, kq5.d(0.0f, kq5.d(0.0f, kq5.d(this.f, kq5.d(0.0f, kq5.d(this.e, kq5.d(this.d, kq5.d(this.c, Float.hashCode(this.b) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i = qh7.c;
        int iG = kq5.g((this.i.hashCode() + uq1.c(iD, 31, this.h)) * 31, 31, this.j);
        p00 p00Var = this.k;
        int iHashCode = (iG + (p00Var == null ? 0 : p00Var.hashCode())) * 31;
        int i2 = ef1.k;
        return this.o.hashCode() + hi0.x(3, hi0.x(this.n, uq1.c(uq1.c(iHashCode, 31, this.l), 31, this.m), 31), 961);
    }

    public final String toString() {
        String strB = qh7.b(this.h);
        String strJ = ef1.j(this.l);
        String strJ2 = ef1.j(this.m);
        String strM = j33.m(this.n, "CompositingStrategy(value=", ")");
        String strC = d6a.c(3);
        StringBuilder sbP = hi0.p("GraphicsLayerElement(scaleX=", this.b, ", scaleY=", this.c, ", alpha=");
        hi0.v(sbP, this.d, ", translationX=", this.e, ", translationY=0.0, shadowElevation=");
        hi0.v(sbP, this.f, ", rotationX=0.0, rotationY=0.0, rotationZ=", this.g, ", cameraDistance=8.0, transformOrigin=");
        sbP.append(strB);
        sbP.append(", shape=");
        sbP.append(this.i);
        sbP.append(", clip=");
        sbP.append(this.j);
        sbP.append(", renderEffect=");
        sbP.append(this.k);
        sbP.append(", ambientShadowColor=");
        hi0.w(sbP, strJ, ", spotShadowColor=", strJ2, ", compositingStrategy=");
        hi0.w(sbP, strM, ", blendMode=", strC, ", colorFilter=null, outsets=");
        sbP.append(this.o);
        sbP.append(")");
        return sbP.toString();
    }
}
