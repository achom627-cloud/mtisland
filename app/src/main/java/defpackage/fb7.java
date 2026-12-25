package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fb7 {
    public final nm a;
    public final long b;
    public final sc7 c;
    public final s95 d;
    public final zc7 e;
    public long f;
    public final nm g;
    public final ac7 h;
    public final tc7 i;

    public fb7(ac7 ac7Var, s95 s95Var, tc7 tc7Var, zc7 zc7Var) {
        nm nmVar = ac7Var.a;
        long j = ac7Var.b;
        sc7 sc7Var = tc7Var != null ? tc7Var.a : null;
        this.a = nmVar;
        this.b = j;
        this.c = sc7Var;
        this.d = s95Var;
        this.e = zc7Var;
        this.f = j;
        this.g = nmVar;
        this.h = ac7Var;
        this.i = tc7Var;
    }

    public final List a(z83 z83Var) {
        if (!ad7.c(this.f)) {
            return qz8.l(new zh1("", 0), new vm6(ad7.f(this.f), ad7.f(this.f)));
        }
        fo2 fo2Var = (fo2) z83Var.n(this);
        if (fo2Var != null) {
            return qz8.k(fo2Var);
        }
        return null;
    }

    public final Integer b() {
        sc7 sc7Var = this.c;
        if (sc7Var == null) {
            return null;
        }
        vv4 vv4Var = sc7Var.b;
        int iE = ad7.e(this.f);
        s95 s95Var = this.d;
        return Integer.valueOf(s95Var.k(vv4Var.c(vv4Var.d(s95Var.l(iE)), true)));
    }

    public final Integer c() {
        sc7 sc7Var = this.c;
        if (sc7Var == null) {
            return null;
        }
        int iF = ad7.f(this.f);
        s95 s95Var = this.d;
        return Integer.valueOf(s95Var.k(sc7Var.g(sc7Var.b.d(s95Var.l(iF)))));
    }

    public final Integer d() {
        int length;
        sc7 sc7Var = this.c;
        if (sc7Var == null) {
            return null;
        }
        int iR = r();
        while (true) {
            nm nmVar = this.a;
            if (iR < nmVar.V.length()) {
                int length2 = this.g.V.length() - 1;
                if (iR <= length2) {
                    length2 = iR;
                }
                long j = sc7Var.j(length2);
                int i = ad7.c;
                int i2 = (int) (j & 4294967295L);
                if (i2 > iR) {
                    length = this.d.k(i2);
                    break;
                }
                iR++;
            } else {
                length = nmVar.V.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int iK;
        sc7 sc7Var = this.c;
        if (sc7Var == null) {
            return null;
        }
        for (int iR = r(); iR > 0; iR--) {
            int length = this.g.V.length() - 1;
            if (iR <= length) {
                length = iR;
            }
            long j = sc7Var.j(length);
            int i = ad7.c;
            int i2 = (int) (j >> 32);
            if (i2 < iR) {
                iK = this.d.k(i2);
                return Integer.valueOf(iK);
            }
        }
        iK = 0;
        return Integer.valueOf(iK);
    }

    public final boolean f() {
        sc7 sc7Var = this.c;
        return (sc7Var != null ? sc7Var.h(r()) : null) != k56.V;
    }

    public final int g(sc7 sc7Var, int i) {
        int iR = r();
        zc7 zc7Var = this.e;
        if (zc7Var.a == null) {
            zc7Var.a = Float.valueOf(sc7Var.c(iR).a);
        }
        vv4 vv4Var = sc7Var.b;
        int iD = vv4Var.d(iR) + i;
        if (iD < 0) {
            return 0;
        }
        if (iD >= vv4Var.f) {
            return this.g.V.length();
        }
        float fB = vv4Var.b(iD) - 1.0f;
        Float f = zc7Var.a;
        f.getClass();
        float fFloatValue = f.floatValue();
        if ((f() && fFloatValue >= sc7Var.f(iD)) || (!f() && fFloatValue <= sc7Var.e(iD))) {
            return vv4Var.c(iD, true);
        }
        return this.d.k(vv4Var.g((((long) Float.floatToRawIntBits(fB)) & 4294967295L) | (Float.floatToRawIntBits(f.floatValue()) << 32)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final int h(tc7 tc7Var, int i) {
        x16 x16VarQ;
        c64 c64Var = tc7Var.b;
        sc7 sc7Var = tc7Var.a;
        if (c64Var == null) {
            x16VarQ = x16.e;
        } else {
            c64 c64Var2 = tc7Var.c;
            x16VarQ = c64Var2 != null ? c64Var2.Q(c64Var, true) : null;
            if (x16VarQ == null) {
                x16VarQ = x16.e;
            }
        }
        long j = this.h.b;
        int i2 = ad7.c;
        s95 s95Var = this.d;
        x16 x16VarC = sc7Var.c(s95Var.l((int) (j & 4294967295L)));
        float f = x16VarC.a;
        return s95Var.k(sc7Var.b.g((((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (x16VarQ.d() & 4294967295L)) * i) + x16VarC.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)));
    }

    public final void i() {
        zc7 zc7Var = this.e;
        zc7Var.a = null;
        nm nmVar = this.g;
        if (nmVar.V.length() > 0) {
            if (f()) {
                k();
                return;
            }
            zc7Var.a = null;
            if (nmVar.V.length() > 0) {
                String str = nmVar.V;
                long j = this.f;
                int i = ad7.c;
                int iB = m6a.b(str, (int) (j & 4294967295L));
                if (iB != -1) {
                    q(iB, iB);
                }
            }
        }
    }

    public final void j() {
        this.e.a = null;
        nm nmVar = this.g;
        String str = nmVar.V;
        String str2 = nmVar.V;
        if (str.length() > 0) {
            int iA = j6a.a(str2, ad7.e(this.f));
            if (iA == ad7.e(this.f) && iA != str2.length()) {
                iA = j6a.a(str2, iA + 1);
            }
            q(iA, iA);
        }
    }

    public final void k() {
        this.e.a = null;
        nm nmVar = this.g;
        if (nmVar.V.length() > 0) {
            String str = nmVar.V;
            long j = this.f;
            int i = ad7.c;
            int iC = m6a.c(str, (int) (j & 4294967295L));
            if (iC != -1) {
                q(iC, iC);
            }
        }
    }

    public final void l() {
        this.e.a = null;
        nm nmVar = this.g;
        String str = nmVar.V;
        String str2 = nmVar.V;
        if (str.length() > 0) {
            int iB = j6a.b(str2, ad7.f(this.f));
            if (iB == ad7.f(this.f) && iB != 0) {
                iB = j6a.b(str2, iB - 1);
            }
            q(iB, iB);
        }
    }

    public final void m() {
        zc7 zc7Var = this.e;
        zc7Var.a = null;
        nm nmVar = this.g;
        if (nmVar.V.length() > 0) {
            if (!f()) {
                k();
                return;
            }
            zc7Var.a = null;
            if (nmVar.V.length() > 0) {
                String str = nmVar.V;
                long j = this.f;
                int i = ad7.c;
                int iB = m6a.b(str, (int) (j & 4294967295L));
                if (iB != -1) {
                    q(iB, iB);
                }
            }
        }
    }

    public final void n() {
        Integer numB;
        this.e.a = null;
        if (this.g.V.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        q(iIntValue, iIntValue);
    }

    public final void o() {
        Integer numC;
        this.e.a = null;
        if (this.g.V.length() <= 0 || (numC = c()) == null) {
            return;
        }
        int iIntValue = numC.intValue();
        q(iIntValue, iIntValue);
    }

    public final void p() {
        if (this.g.V.length() > 0) {
            int i = ad7.c;
            this.f = faa.a((int) (this.b >> 32), (int) (this.f & 4294967295L));
        }
    }

    public final void q(int i, int i2) {
        this.f = faa.a(i, i2);
    }

    public final int r() {
        long j = this.f;
        int i = ad7.c;
        return this.d.l((int) (j & 4294967295L));
    }
}
