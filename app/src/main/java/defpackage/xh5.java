package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xh5 {
    public String a;
    public hd7 b;
    public m53 c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public dc2 i;
    public uf j;
    public boolean k;
    public tr4 m;
    public wh5 n;
    public d64 o;
    public long s;
    public long h = zv3.a;
    public long l = 0;
    public long p = jn1.h(0, 0, 0, 0);
    public int q = -1;
    public int r = -1;

    public xh5(String str, hd7 hd7Var, m53 m53Var, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = hd7Var;
        this.c = m53Var;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
    }

    public static long f(xh5 xh5Var, long j, d64 d64Var) {
        hd7 hd7Var = xh5Var.b;
        tr4 tr4Var = xh5Var.m;
        dc2 dc2Var = xh5Var.i;
        dc2Var.getClass();
        tr4 tr4VarA = um8.a(tr4Var, d64Var, hd7Var, dc2Var, xh5Var.c);
        xh5Var.m = tr4VarA;
        return tr4VarA.a(xh5Var.g, j);
    }

    public final int a(int i, d64 d64Var) {
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jA = jn1.a(0, i, 0, Integer.MAX_VALUE);
        if (this.g > 1) {
            jA = f(this, jA, d64Var);
        }
        wh5 wh5VarE = e(d64Var);
        long jB = q8a.b(wh5VarE.i(), this.d, jA, this.e);
        boolean z = this.e;
        int i4 = this.d;
        int i5 = this.f;
        int iB = i9a.b(new uf((yf) wh5VarE, ((z || !(i4 == 2 || i4 == 4 || i4 == 5)) && i5 >= 1) ? i5 : 1, i4, jB).f);
        int i6 = in1.i(jA);
        if (iB < i6) {
            iB = i6;
        }
        this.q = i;
        this.r = iB;
        return iB;
    }

    public final boolean b(long j, d64 d64Var) {
        wh5 wh5Var;
        this.s = (this.s << 2) | 3;
        boolean z = true;
        long jF = this.g > 1 ? f(this, j, d64Var) : j;
        uf ufVar = this.j;
        boolean z2 = false;
        if (ufVar != null && (wh5Var = this.n) != null && !wh5Var.c() && d64Var == this.o && (in1.b(jF, this.p) || (in1.h(jF) == in1.h(this.p) && in1.j(jF) == in1.j(this.p) && in1.g(jF) >= ufVar.f && !ufVar.d.d))) {
            if (!in1.b(jF, this.p)) {
                uf ufVar2 = this.j;
                ufVar2.getClass();
                long jD = jn1.d(jF, (((long) i9a.b(Math.min(ufVar2.a.c0.c(), ufVar2.d()))) << 32) | (((long) i9a.b(ufVar2.f)) & 4294967295L));
                this.l = jD;
                if (this.d == 3 || (((int) (jD >> 32)) >= ufVar2.d() && ((int) (4294967295L & jD)) >= ufVar2.f)) {
                    z = false;
                }
                this.k = z;
                this.p = jF;
            }
            return false;
        }
        wh5 wh5VarE = e(d64Var);
        long jB = q8a.b(wh5VarE.i(), this.d, jF, this.e);
        boolean z3 = this.e;
        int i = this.d;
        int i2 = this.f;
        uf ufVar3 = new uf((yf) wh5VarE, ((z3 || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i, jB);
        this.p = jF;
        int iB = i9a.b(ufVar3.d());
        float f = ufVar3.f;
        long jD2 = jn1.d(jF, (((long) i9a.b(f)) & 4294967295L) | (((long) iB) << 32));
        this.l = jD2;
        if (this.d != 3 && (((int) (jD2 >> 32)) < ufVar3.d() || ((int) (jD2 & 4294967295L)) < f)) {
            z2 = true;
        }
        this.k = z2;
        this.j = ufVar3;
        return true;
    }

    public final void c() {
        this.j = null;
        this.n = null;
        this.o = null;
        this.q = -1;
        this.r = -1;
        this.p = jn1.h(0, 0, 0, 0);
        this.l = 0L;
        this.k = false;
    }

    public final void d(dc2 dc2Var) {
        long jA;
        dc2 dc2Var2 = this.i;
        if (dc2Var != null) {
            int i = zv3.b;
            jA = zv3.a(dc2Var.b(), dc2Var.o());
        } else {
            jA = zv3.a;
        }
        if (dc2Var2 == null) {
            this.i = dc2Var;
            this.h = jA;
        } else if (dc2Var == null || this.h != jA) {
            this.i = dc2Var;
            this.h = jA;
            this.s = (this.s << 2) | 1;
            c();
        }
    }

    public final wh5 e(d64 d64Var) {
        wh5 yfVar = this.n;
        if (yfVar == null || d64Var != this.o || yfVar.c()) {
            this.o = d64Var;
            String str = this.a;
            hd7 hd7VarC = haa.c(this.b, d64Var);
            dc2 dc2Var = this.i;
            dc2Var.getClass();
            m53 m53Var = this.c;
            boolean z = this.e;
            kr2 kr2Var = kr2.U;
            yfVar = new yf(str, hd7VarC, kr2Var, kr2Var, m53Var, dc2Var, z);
        }
        this.n = yfVar;
        return yfVar;
    }

    public final String toString() {
        return j33.p(uq1.o("ParagraphLayoutCache(paragraph=", this.j != null ? "<paragraph>" : "null", ", lastDensity=", zv3.b(this.h), ", history="), this.s, ", constraints=$)");
    }
}
