package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yv4 {
    public nm a;
    public m53 b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public List g;
    public vv h;
    public tr4 i;
    public dc2 k;
    public hd7 l;
    public kf1 m;
    public d64 n;
    public sc7 o;
    public xv4 r;
    public long s;
    public long j = zv3.a;
    public int p = -1;
    public int q = -1;

    public yv4(nm nmVar, hd7 hd7Var, m53 m53Var, int i, boolean z, int i2, int i3, kr2 kr2Var, vv vvVar) {
        this.a = nmVar;
        this.b = m53Var;
        this.c = i;
        this.d = z;
        this.e = i2;
        this.f = i3;
        this.g = kr2Var;
        this.h = vvVar;
        this.l = hd7Var;
    }

    public final int a(int i, d64 d64Var) {
        int i2 = this.p;
        int i3 = this.q;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jA = jn1.a(0, i, 0, Integer.MAX_VALUE);
        if (this.f > 1) {
            jA = h(jA, d64Var);
        }
        int iB = i9a.b(b(jA, d64Var).e);
        int i4 = in1.i(jA);
        if (iB < i4) {
            iB = i4;
        }
        this.p = i;
        this.q = iB;
        return iB;
    }

    public final vv4 b(long j, d64 d64Var) {
        kf1 kf1VarE = e(d64Var);
        long jB = q8a.b(kf1VarE.i(), this.c, j, this.d);
        boolean z = this.d;
        int i = this.c;
        int i2 = this.e;
        return new vv4(kf1VarE, jB, ((z || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i);
    }

    public final boolean c(long j, d64 d64Var) {
        this.s = (this.s << 2) | 3;
        long jH = this.f > 1 ? h(j, d64Var) : j;
        sc7 sc7Var = this.o;
        if (sc7Var != null) {
            vv4 vv4Var = sc7Var.b;
            rc7 rc7Var = sc7Var.a;
            if (!vv4Var.a.c()) {
                d64 d64Var2 = rc7Var.h;
                long j2 = rc7Var.j;
                if (d64Var == d64Var2 && (in1.b(jH, j2) || (in1.h(jH) == in1.h(j2) && in1.j(jH) == in1.j(j2) && in1.g(jH) >= vv4Var.e && !vv4Var.c))) {
                    sc7 sc7Var2 = this.o;
                    sc7Var2.getClass();
                    if (in1.b(jH, sc7Var2.a.j)) {
                        return false;
                    }
                    sc7 sc7Var3 = this.o;
                    sc7Var3.getClass();
                    this.o = g(d64Var, jH, sc7Var3.b);
                    return true;
                }
            }
        }
        vv vvVar = this.h;
        if (vvVar != null) {
            this.n = d64Var;
            long j3 = this.l.a.b;
            if (this.r == null) {
                this.r = new xv4(this);
            }
            xv4 xv4Var = this.r;
            xv4Var.getClass();
            float fK0 = xv4Var.k0(vvVar.c);
            float fK1 = xv4Var.k0(vvVar.a);
            float fK2 = xv4Var.k0(vvVar.b);
            float f = 2.0f;
            float f2 = (fK1 + fK2) / 2.0f;
            float f3 = fK2;
            float f4 = fK1;
            while (f3 - f4 >= fK0) {
                float f5 = f;
                float f6 = f3;
                if (vv.a(xv4Var.a(j, xv4Var.s0(f2)))) {
                    f3 = f2;
                } else {
                    f4 = f2;
                    f3 = f6;
                }
                f2 = (f4 + f3) / f5;
                f = f5;
            }
            float fFloor = (((float) Math.floor((f4 - fK1) / fK0)) * fK0) + fK1;
            float f7 = fK0 + fFloor;
            if (f7 <= fK2 && !vv.a(xv4Var.a(j, xv4Var.s0(f7)))) {
                fFloor = f7;
            }
            long jS0 = xv4Var.s0(fFloor);
            if (kd7.d(jS0)) {
                jS0 = zv4.a(j3, jS0);
            }
            long j4 = jS0;
            if (this.r == null) {
                this.r = new xv4(this);
            }
            xv4 xv4Var2 = this.r;
            xv4Var2.getClass();
            sc7 sc7Var4 = xv4Var2.U;
            if (sc7Var4 != null) {
                rc7 rc7Var2 = sc7Var4.a;
                if (kd7.a(j4, rc7Var2.b.a.b) && rc7Var2.f == this.c) {
                    this.o = sc7Var4;
                    return true;
                }
            }
            f(hd7.a(this.l, 0L, j4, null, null, 0L, 0L, null, null, 0, 16777213));
        }
        this.o = g(d64Var, jH, b(jH, d64Var));
        return true;
    }

    public final void d(dc2 dc2Var) {
        long jA;
        dc2 dc2Var2 = this.k;
        if (dc2Var != null) {
            int i = zv3.b;
            jA = zv3.a(dc2Var.b(), dc2Var.o());
        } else {
            jA = zv3.a;
        }
        if (dc2Var2 == null) {
            this.k = dc2Var;
            this.j = jA;
            return;
        }
        if (dc2Var == null || this.j != jA) {
            this.k = dc2Var;
            this.j = jA;
            this.s = (this.s << 2) | 1;
            this.m = null;
            this.o = null;
            this.q = -1;
            this.p = -1;
            this.r = null;
        }
    }

    public final kf1 e(d64 d64Var) {
        kf1 kf1Var = this.m;
        if (kf1Var == null || d64Var != this.n || kf1Var.c()) {
            this.n = d64Var;
            nm nmVar = this.a;
            hd7 hd7VarC = haa.c(this.l, d64Var);
            dc2 dc2Var = this.k;
            dc2Var.getClass();
            m53 m53Var = this.b;
            List list = this.g;
            if (list == null) {
                list = kr2.U;
            }
            kf1Var = new kf1(nmVar, hd7VarC, list, dc2Var, m53Var, this.d);
        }
        this.m = kf1Var;
        return kf1Var;
    }

    public final void f(hd7 hd7Var) {
        boolean zC = hd7Var.c(this.l);
        this.l = hd7Var;
        if (zC) {
            return;
        }
        this.s <<= 2;
        this.m = null;
        this.o = null;
        this.q = -1;
        this.p = -1;
    }

    public final sc7 g(d64 d64Var, long j, vv4 vv4Var) {
        float fMin = Math.min(vv4Var.a.i(), vv4Var.d);
        nm nmVar = this.a;
        hd7 hd7Var = this.l;
        List list = this.g;
        if (list == null) {
            list = kr2.U;
        }
        int i = this.e;
        boolean z = this.d;
        int i2 = this.c;
        dc2 dc2Var = this.k;
        dc2Var.getClass();
        return new sc7(new rc7(nmVar, hd7Var, list, i, z, i2, dc2Var, d64Var, this.b, j), vv4Var, jn1.d(j, (((long) i9a.b(fMin)) << 32) | (((long) i9a.b(vv4Var.e)) & 4294967295L)));
    }

    public final long h(long j, d64 d64Var) {
        tr4 tr4Var = this.i;
        hd7 hd7Var = this.l;
        dc2 dc2Var = this.k;
        dc2Var.getClass();
        tr4 tr4VarA = um8.a(tr4Var, d64Var, hd7Var, dc2Var, this.b);
        this.i = tr4VarA;
        return tr4VarA.a(this.f, j);
    }

    public final String toString() {
        rc7 rc7Var;
        Object in1Var = "null";
        String str = this.o != null ? "<TextLayoutResult>" : "null";
        String strB = zv3.b(this.j);
        long j = this.s;
        sc7 sc7Var = this.o;
        if (sc7Var != null && (rc7Var = sc7Var.a) != null) {
            in1Var = new in1(rc7Var.j);
        }
        StringBuilder sbO = uq1.o("MultiParagraphLayoutCache(textLayoutResult=", str, ", lastDensity=", strB, ", history=");
        sbO.append(j);
        sbO.append(", constraints=");
        sbO.append(in1Var);
        sbO.append(")");
        return sbO.toString();
    }
}
