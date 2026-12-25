package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lj {
    public final oj7 a;
    public final Object b;
    public final bm c;
    public final ji5 d;
    public final ji5 e;
    public final bz4 f;
    public final xy6 g;
    public final hm h;
    public final hm i;
    public hm j;
    public hm k;

    public lj(Object obj, oj7 oj7Var, Object obj2) {
        this.a = oj7Var;
        this.b = obj2;
        bm bmVar = new bm(oj7Var, obj, null, 60);
        this.c = bmVar;
        this.d = a5a.k(Boolean.FALSE);
        this.e = a5a.k(obj);
        this.f = new bz4();
        this.g = new xy6(3, obj2);
        hm hmVar = bmVar.W;
        boolean z = hmVar instanceof dm;
        hm hmVar2 = z ? pk4.f : hmVar instanceof em ? pk4.g : hmVar instanceof fm ? pk4.h : pk4.i;
        this.h = hmVar2;
        hm hmVar3 = z ? pk4.b : hmVar instanceof em ? pk4.c : hmVar instanceof fm ? pk4.d : pk4.e;
        this.i = hmVar3;
        this.j = hmVar2;
        this.k = hmVar3;
    }

    public static final void a(lj ljVar) {
        bm bmVar = ljVar.c;
        bmVar.W.d();
        bmVar.X = Long.MIN_VALUE;
        ljVar.d.setValue(Boolean.FALSE);
    }

    public static /* synthetic */ Object c(lj ljVar, Object obj, yl ylVar, Float f, z83 z83Var, rp1 rp1Var, int i) {
        if ((i & 2) != 0) {
            ylVar = ljVar.g;
        }
        yl ylVar2 = ylVar;
        Object objF = f;
        if ((i & 4) != 0) {
            objF = ljVar.f();
        }
        Object obj2 = objF;
        if ((i & 8) != 0) {
            z83Var = null;
        }
        return ljVar.b(obj, ylVar2, obj2, z83Var, rp1Var);
    }

    public final Object b(Object obj, yl ylVar, Object obj2, z83 z83Var, rp1 rp1Var) {
        Object objE = e();
        oj7 oj7Var = this.a;
        return bz4.a(this.f, new hj(this, obj2, new l87(ylVar, oj7Var, objE, obj, (hm) oj7Var.a.n(obj2)), this.c.X, z83Var, null), rp1Var);
    }

    public final Object d(Object obj) {
        if (!oz3.d(this.j, this.h) || !oz3.d(this.k, this.i)) {
            oj7 oj7Var = this.a;
            hm hmVar = (hm) oj7Var.a.n(obj);
            int iB = hmVar.b();
            boolean z = false;
            for (int i = 0; i < iB; i++) {
                if (hmVar.a(i) < this.j.a(i) || hmVar.a(i) > this.k.a(i)) {
                    hmVar.e(i, xu9.b(hmVar.a(i), this.j.a(i), this.k.a(i)));
                    z = true;
                }
            }
            if (z) {
                return oj7Var.b.n(hmVar);
            }
        }
        return obj;
    }

    public final Object e() {
        return this.c.V.getValue();
    }

    public final Object f() {
        return this.a.b.n(this.c.W);
    }

    public final boolean g() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    public final Object h(rp1 rp1Var, Object obj) {
        Object objA = bz4.a(this.f, new ij(this, obj, null, 0), rp1Var);
        return objA == hr1.U ? objA : mm7.a;
    }

    public final Object i(e67 e67Var) {
        Object objA = bz4.a(this.f, new jj(this, null, 0), e67Var);
        return objA == hr1.U ? objA : mm7.a;
    }

    public final void j(Float f, Float f2) {
        oj7 oj7Var = this.a;
        hm hmVar = (hm) oj7Var.a.n(f);
        if (hmVar == null) {
            hmVar = this.h;
        }
        hm hmVar2 = (hm) oj7Var.a.n(f2);
        if (hmVar2 == null) {
            hmVar2 = this.i;
        }
        int iB = hmVar.b();
        for (int i = 0; i < iB; i++) {
            if (hmVar.a(i) > hmVar2.a(i)) {
                yr5.b("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: " + hmVar + " is greater than upper bound " + hmVar2 + " on index " + i);
            }
        }
        this.j = hmVar;
        this.k = hmVar2;
        if (g()) {
            return;
        }
        Object objD = d(e());
        if (oz3.d(objD, e())) {
            return;
        }
        this.c.V.setValue(objD);
    }

    public /* synthetic */ lj(Object obj, oj7 oj7Var, Object obj2, int i) {
        this(obj, oj7Var, (i & 4) != 0 ? null : obj2);
    }
}
