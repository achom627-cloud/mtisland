package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xj4 extends cu7 {
    public final v22 b;
    public final b52 c;
    public final fy3 d;
    public final x30 e;
    public final fh1 f;
    public final tz6 g;
    public final g06 h;
    public final g06 i;
    public final g06 j;
    public final g06 k;
    public final g06 l;
    public final AtomicBoolean m;

    public xj4(v22 v22Var, b52 b52Var, g32 g32Var, fy3 fy3Var, x30 x30Var, fh1 fh1Var) {
        v22Var.getClass();
        ov1 ov1Var = v22Var.a;
        b52Var.getClass();
        g32Var.getClass();
        fy3Var.getClass();
        x30Var.getClass();
        fh1Var.getClass();
        this.b = v22Var;
        this.c = b52Var;
        this.d = fy3Var;
        this.e = x30Var;
        this.f = fh1Var;
        tz6 tz6VarA = ws9.a(Boolean.FALSE);
        this.g = tz6VarA;
        this.h = pz9.b(tz6VarA);
        lz6 lz6Var = new lz6(10000L, Long.MAX_VALUE);
        ov1 ov1Var2 = g32Var.a;
        this.i = pz9.s(pz9.i(new c32(ov1Var2.v(), g32Var, 0)), lv9.b(this), lz6Var, null);
        this.j = pz9.s(pz9.i(new xv0(ov1Var2.v(), 8)), lv9.b(this), lz6Var, oy3.U);
        xv0 xv0Var = new xv0(pz9.i(new h12(ov1Var.v(), v22Var, 11)), 19);
        zd1 zd1VarB = lv9.b(this);
        lr2 lr2Var = lr2.U;
        k6a k6aVar = jq6.a;
        this.k = pz9.s(xv0Var, zd1VarB, k6aVar, lr2Var);
        this.l = pz9.s(new x72(pz9.i(new h12(ov1Var.v(), v22Var, 9)), pz9.i(new h12(ov1Var.v(), v22Var, 7)), new ds(this, null, 1), 2), lv9.b(this), k6aVar, new oq(false, qr2.U, new p(1, this, xj4.class, "hideHint", "hideHint(Lcom/pryshedko/mtisland/ui/composables/app/composables/quidemessage/AppHint;)V", 0, 0, 6)));
        this.m = new AtomicBoolean(false);
    }
}
