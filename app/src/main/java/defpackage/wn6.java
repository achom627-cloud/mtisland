package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wn6 extends t00 {
    public final Context g;
    public final v22 h;
    public final bn6 i;
    public final tz6 j;
    public final tz6 k;
    public final g06 l;
    public final g06 m;
    public final g06 n;
    public final t13 o;
    public final t13 p;
    public final g06 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn6(Context context, v22 v22Var, g32 g32Var, be6 be6Var, bn6 bn6Var) {
        super(g32Var);
        v22Var.getClass();
        g32Var.getClass();
        be6Var.getClass();
        bn6Var.getClass();
        this.g = context;
        this.h = v22Var;
        this.i = bn6Var;
        tz6 tz6VarA = ws9.a(null);
        this.j = tz6VarA;
        this.k = tz6VarA;
        ov1 ov1Var = v22Var.a;
        t13 t13VarI = pz9.i(new h12(ov1Var.v(), v22Var, 10));
        Boolean bool = Boolean.TRUE;
        this.l = pz9.s(t13VarI, lv9.b(this), this.b, bool);
        xv0 xv0VarC = be6Var.d.c();
        zd1 zd1VarB = lv9.b(this);
        kr2 kr2Var = kr2.U;
        k6a k6aVar = jq6.a;
        this.m = pz9.s(xv0VarC, zd1VarB, k6aVar, kr2Var);
        this.n = pz9.s(pz9.i(new h12(ov1Var.v(), v22Var, 6)), lv9.b(this), this.b, bool);
        this.o = v22Var.b();
        this.p = v22Var.a();
        this.q = pz9.s(new h12(ov1Var.v(), v22Var, 2), lv9.b(this), k6aVar, 255);
    }

    public static final Object e(wn6 wn6Var, String str, e67 e67Var) throws Throwable {
        da2 da2Var = af2.a;
        Object objG = t7a.g(yj4.a, new un6(wn6Var, str, (rp1) null, 1), e67Var);
        return objG == hr1.U ? objG : mm7.a;
    }
}
