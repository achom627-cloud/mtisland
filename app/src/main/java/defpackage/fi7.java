package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fi7 {
    public final p00 a;
    public final fi7 b;
    public final String c;
    public final ji5 d;
    public final ji5 f;
    public final ji5 i;
    public final tw6 j;
    public final tw6 k;
    public final ji5 l;
    public final mc2 m;
    public final ji5 e = a5a.k(null);
    public final hi5 g = new hi5(0);
    public final hi5 h = new hi5(Long.MIN_VALUE);

    public fi7(p00 p00Var, fi7 fi7Var, String str) {
        this.a = p00Var;
        this.b = fi7Var;
        this.c = str;
        this.d = a5a.k(p00Var.u());
        this.f = a5a.k(new ci7(p00Var.u(), p00Var.u()));
        Boolean bool = Boolean.FALSE;
        this.i = a5a.k(bool);
        this.j = new tw6();
        this.k = new tw6();
        this.l = a5a.k(bool);
        this.m = a5a.e(new yh7(this, 1));
        p00Var.D(this);
    }

    public final void a(Object obj, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(obj) : ra3Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(this) ? 32 : 16;
        }
        int i3 = 18;
        int i4 = 0;
        if (!ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.U();
        } else if (h()) {
            ra3Var.a0(467722849);
            ra3Var.p(false);
        } else {
            ra3Var.a0(466062241);
            r(obj);
            int i5 = i2 & 112;
            boolean z = i5 == 32;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = a5a.e(new yh7(this, i4));
                ra3Var.k0(objO);
            }
            if (((Boolean) ((qz6) objO).getValue()).booleanValue()) {
                ra3Var.a0(466470356);
                Object objO2 = ra3Var.O();
                if (objO2 == lo8Var) {
                    objO2 = f79.j(ra3Var);
                    ra3Var.k0(objO2);
                }
                gr1 gr1Var = (gr1) objO2;
                boolean zH = ra3Var.h(gr1Var) | (i5 == 32);
                Object objO3 = ra3Var.O();
                if (zH || objO3 == lo8Var) {
                    objO3 = new qp5(24, gr1Var, this);
                    ra3Var.k0(objO3);
                }
                f79.b(gr1Var, this, (z83) objO3, ra3Var);
                ra3Var.p(false);
            } else {
                ra3Var.a0(467712929);
                ra3Var.p(false);
            }
            ra3Var.p(false);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(i, this, obj, i3);
        }
    }

    public final long b() {
        tw6 tw6Var = this.j;
        int size = tw6Var.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((di7) tw6Var.get(i)).f0.i());
        }
        tw6 tw6Var2 = this.k;
        int size2 = tw6Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((fi7) tw6Var2.get(i2)).b());
        }
        return jMax;
    }

    public final void c() {
        tw6 tw6Var = this.j;
        int size = tw6Var.size();
        for (int i = 0; i < size; i++) {
            di7 di7Var = (di7) tw6Var.get(i);
            di7Var.Z = null;
            di7Var.Y = null;
            di7Var.c0 = false;
        }
        tw6 tw6Var2 = this.k;
        int size2 = tw6Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((fi7) tw6Var2.get(i2)).c();
        }
    }

    public final boolean d() {
        tw6 tw6Var = this.j;
        int size = tw6Var.size();
        for (int i = 0; i < size; i++) {
            if (((di7) tw6Var.get(i)).Y != null) {
                return true;
            }
        }
        tw6 tw6Var2 = this.k;
        int size2 = tw6Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((fi7) tw6Var2.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        fi7 fi7Var = this.b;
        return fi7Var != null ? fi7Var.e() : this.g.i();
    }

    public final bi7 f() {
        return (bi7) this.f.getValue();
    }

    public final boolean g() {
        return this.h.i() != Long.MIN_VALUE;
    }

    public final boolean h() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final void i(long j, boolean z) {
        hi5 hi5Var = this.h;
        long jI = hi5Var.i();
        p00 p00Var = this.a;
        if (jI == Long.MIN_VALUE) {
            hi5Var.j(j);
            ((ji5) p00Var.b).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((ji5) p00Var.b).getValue()).booleanValue()) {
            ((ji5) p00Var.b).setValue(Boolean.TRUE);
        }
        p(false);
        tw6 tw6Var = this.j;
        int size = tw6Var.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            di7 di7Var = (di7) tw6Var.get(i);
            ji5 ji5Var = di7Var.a0;
            ji5 ji5Var2 = di7Var.a0;
            if (!((Boolean) ji5Var.getValue()).booleanValue()) {
                long jC = z ? di7Var.b().c() : j;
                di7Var.e(di7Var.b().b(jC));
                di7Var.e0 = di7Var.b().f(jC);
                if (di7Var.b().g(jC)) {
                    ji5Var2.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) ji5Var2.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        tw6 tw6Var2 = this.k;
        int size2 = tw6Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            fi7 fi7Var = (fi7) tw6Var2.get(i2);
            ji5 ji5Var3 = fi7Var.d;
            p00 p00Var2 = fi7Var.a;
            if (!oz3.d(ji5Var3.getValue(), p00Var2.u())) {
                fi7Var.i(j, z);
            }
            if (!oz3.d(fi7Var.d.getValue(), p00Var2.u())) {
                z2 = false;
            }
        }
        if (z2) {
            j();
        }
    }

    public final void j() {
        this.h.j(Long.MIN_VALUE);
        p00 p00Var = this.a;
        if (p00Var instanceof sy4) {
            p00Var.C(this.d.getValue());
        }
        o(0L);
        ((ji5) p00Var.b).setValue(Boolean.FALSE);
        tw6 tw6Var = this.k;
        int size = tw6Var.size();
        for (int i = 0; i < size; i++) {
            ((fi7) tw6Var.get(i)).j();
        }
    }

    public final void k(float f) {
        tw6 tw6Var = this.j;
        int size = tw6Var.size();
        for (int i = 0; i < size; i++) {
            di7 di7Var = (di7) tw6Var.get(i);
            di7Var.getClass();
            if (f == -4.0f || f == -5.0f) {
                l87 l87Var = di7Var.Z;
                if (l87Var != null) {
                    di7Var.b().h(l87Var.c);
                    di7Var.Y = null;
                    di7Var.Z = null;
                }
                Object obj = f == -4.0f ? di7Var.b().d : di7Var.b().c;
                di7Var.b().h(obj);
                di7Var.b().i(obj);
                di7Var.e(obj);
                di7Var.f0.j(di7Var.b().c());
            } else {
                di7Var.b0.k(f);
            }
        }
        tw6 tw6Var2 = this.k;
        int size2 = tw6Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((fi7) tw6Var2.get(i2)).k(f);
        }
    }

    public final void l(Object obj, Object obj2) {
        this.h.j(Long.MIN_VALUE);
        p00 p00Var = this.a;
        ((ji5) p00Var.b).setValue(Boolean.FALSE);
        boolean zH = h();
        ji5 ji5Var = this.d;
        if (!zH || !oz3.d(p00Var.u(), obj) || !oz3.d(ji5Var.getValue(), obj2)) {
            if (!oz3.d(p00Var.u(), obj) && (p00Var instanceof sy4)) {
                p00Var.C(obj);
            }
            ji5Var.setValue(obj2);
            this.l.setValue(Boolean.TRUE);
            this.f.setValue(new ci7(obj, obj2));
        }
        tw6 tw6Var = this.k;
        int size = tw6Var.size();
        for (int i = 0; i < size; i++) {
            fi7 fi7Var = (fi7) tw6Var.get(i);
            fi7Var.getClass();
            if (fi7Var.h()) {
                fi7Var.l(fi7Var.a.u(), fi7Var.d.getValue());
            }
        }
        tw6 tw6Var2 = this.j;
        int size2 = tw6Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((di7) tw6Var2.get(i2)).c(0L);
        }
    }

    public final void m(long j) {
        hi5 hi5Var = this.h;
        if (hi5Var.i() == Long.MIN_VALUE) {
            hi5Var.j(j);
        }
        o(j);
        p(false);
        tw6 tw6Var = this.j;
        int size = tw6Var.size();
        for (int i = 0; i < size; i++) {
            ((di7) tw6Var.get(i)).c(j);
        }
        tw6 tw6Var2 = this.k;
        int size2 = tw6Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            fi7 fi7Var = (fi7) tw6Var2.get(i2);
            if (!oz3.d(fi7Var.d.getValue(), fi7Var.a.u())) {
                fi7Var.m(j);
            }
        }
    }

    public final void n(cg6 cg6Var) {
        tw6 tw6Var = this.j;
        int size = tw6Var.size();
        for (int i = 0; i < size; i++) {
            di7 di7Var = (di7) tw6Var.get(i);
            ji5 ji5Var = di7Var.d0;
            if (!oz3.d(di7Var.b().c, di7Var.b().d)) {
                di7Var.Z = di7Var.b();
                di7Var.Y = cg6Var;
            }
            di7Var.X.setValue(new l87(di7Var.h0, di7Var.U, ji5Var.getValue(), ji5Var.getValue(), di7Var.e0.c()));
            di7Var.f0.j(di7Var.b().c());
            di7Var.c0 = true;
        }
        tw6 tw6Var2 = this.k;
        int size2 = tw6Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((fi7) tw6Var2.get(i2)).n(cg6Var);
        }
    }

    public final void o(long j) {
        if (this.b == null) {
            this.g.j(j);
        }
    }

    public final void p(boolean z) {
        this.i.setValue(Boolean.valueOf(z));
    }

    public final void q() {
        l87 l87Var;
        tw6 tw6Var = this.j;
        int size = tw6Var.size();
        for (int i = 0; i < size; i++) {
            di7 di7Var = (di7) tw6Var.get(i);
            cg6 cg6Var = di7Var.Y;
            if (cg6Var != null && (l87Var = di7Var.Z) != null) {
                long j = ln4.j(cg6Var.g * ((double) cg6Var.d));
                Object objB = l87Var.b(j);
                if (di7Var.c0) {
                    di7Var.b().i(objB);
                }
                di7Var.b().h(objB);
                di7Var.f0.j(di7Var.b().c());
                if (di7Var.b0.i() == -2.0f || di7Var.c0) {
                    di7Var.e(objB);
                } else {
                    di7Var.c(di7Var.i0.e());
                }
                if (j >= cg6Var.g) {
                    di7Var.Y = null;
                    di7Var.Z = null;
                } else {
                    cg6Var.c = false;
                }
            }
        }
        tw6 tw6Var2 = this.k;
        int size2 = tw6Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((fi7) tw6Var2.get(i2)).q();
        }
    }

    public final void r(Object obj) {
        ji5 ji5Var = this.d;
        if (oz3.d(ji5Var.getValue(), obj)) {
            return;
        }
        this.f.setValue(new ci7(ji5Var.getValue(), obj));
        p00 p00Var = this.a;
        if (!oz3.d(p00Var.u(), ji5Var.getValue())) {
            p00Var.C(ji5Var.getValue());
        }
        ji5Var.setValue(obj);
        if (!g()) {
            p(true);
        }
        tw6 tw6Var = this.j;
        int size = tw6Var.size();
        for (int i = 0; i < size; i++) {
            ((di7) tw6Var.get(i)).b0.k(-2.0f);
        }
    }

    public final String toString() {
        tw6 tw6Var = this.j;
        int size = tw6Var.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((di7) tw6Var.get(i)) + ", ";
        }
        return str;
    }
}
