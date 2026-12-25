package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p82 implements pl {
    public final dy2 a;
    public final oj7 b;
    public final Object c;
    public final hm d;
    public final hm e;
    public final hm f;
    public final Object g;
    public final long h;

    public p82(q82 q82Var, oj7 oj7Var, Object obj, hm hmVar) {
        e13 e13Var = q82Var.a;
        dy2 dy2Var = new dy2();
        dy2Var.b = e13Var;
        dy2Var.a = e13Var.h();
        e13 e13Var2 = (e13) dy2Var.b;
        this.a = dy2Var;
        this.b = oj7Var;
        this.c = obj;
        hm hmVar2 = (hm) oj7Var.a.n(obj);
        this.d = hmVar2;
        this.e = w2a.b(hmVar);
        z83 z83Var = oj7Var.b;
        if (((hm) dy2Var.e) == null) {
            dy2Var.e = hmVar2.c();
        }
        hm hmVar3 = (hm) dy2Var.e;
        if (hmVar3 == null) {
            oz3.i("targetVector");
            throw null;
        }
        int iB = hmVar3.b();
        int i = 0;
        while (true) {
            hm hmVar4 = (hm) dy2Var.e;
            if (i >= iB) {
                if (hmVar4 == null) {
                    oz3.i("targetVector");
                    throw null;
                }
                this.g = z83Var.n(hmVar4);
                if (((hm) dy2Var.d) == null) {
                    dy2Var.d = hmVar2.c();
                }
                hm hmVar5 = (hm) dy2Var.d;
                if (hmVar5 == null) {
                    oz3.i("velocityVector");
                    throw null;
                }
                int iB2 = hmVar5.b();
                long jMax = 0;
                for (int i2 = 0; i2 < iB2; i2++) {
                    hmVar2.getClass();
                    jMax = Math.max(jMax, e13Var2.g(hmVar.a(i2)));
                }
                this.h = jMax;
                hm hmVarB = w2a.b(this.a.b(jMax, this.d, hmVar));
                this.f = hmVarB;
                int iB3 = hmVarB.b();
                for (int i3 = 0; i3 < iB3; i3++) {
                    hm hmVar6 = this.f;
                    float fA = hmVar6.a(i3);
                    float f = this.a.a;
                    hmVar6.e(i3, xu9.b(fA, -f, f));
                }
                return;
            }
            if (hmVar4 == null) {
                oz3.i("targetVector");
                throw null;
            }
            hmVar4.e(i, e13Var2.i(hmVar2.a(i), hmVar.a(i)));
            i++;
        }
    }

    @Override // defpackage.pl
    public final boolean a() {
        return false;
    }

    @Override // defpackage.pl
    public final Object b(long j) {
        if (g(j)) {
            return this.g;
        }
        z83 z83Var = this.b.b;
        dy2 dy2Var = this.a;
        hm hmVar = (hm) dy2Var.c;
        hm hmVar2 = this.d;
        if (hmVar == null) {
            dy2Var.c = hmVar2.c();
        }
        hm hmVar3 = (hm) dy2Var.c;
        if (hmVar3 == null) {
            oz3.i("valueVector");
            throw null;
        }
        int iB = hmVar3.b();
        int i = 0;
        while (true) {
            hm hmVar4 = (hm) dy2Var.c;
            if (i >= iB) {
                if (hmVar4 != null) {
                    return z83Var.n(hmVar4);
                }
                oz3.i("valueVector");
                throw null;
            }
            if (hmVar4 == null) {
                oz3.i("valueVector");
                throw null;
            }
            hmVar4.e(i, ((e13) dy2Var.b).w(hmVar2.a(i), this.e.a(i), j));
            i++;
        }
    }

    @Override // defpackage.pl
    public final long c() {
        return this.h;
    }

    @Override // defpackage.pl
    public final oj7 d() {
        return this.b;
    }

    @Override // defpackage.pl
    public final Object e() {
        return this.g;
    }

    @Override // defpackage.pl
    public final hm f(long j) {
        if (g(j)) {
            return this.f;
        }
        return this.a.b(j, this.d, this.e);
    }
}
