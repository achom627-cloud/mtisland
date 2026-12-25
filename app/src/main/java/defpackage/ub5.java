package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ub5 extends y93 implements o93 {
    public static final ub5 b0 = new ub5(3, vb5.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        vb5 vb5Var = (vb5) obj;
        ch6 ch6Var = (ch6) obj2;
        long j = vb5Var.a;
        mm7 mm7Var = mm7.a;
        if (j <= 0) {
            ((bh6) ch6Var).Y = mm7Var;
            return mm7Var;
        }
        kd kdVar = new kd(26, ch6Var, vb5Var);
        ch6Var.getClass();
        bh6 bh6Var = (bh6) ch6Var;
        xq1 xq1Var = bh6Var.U;
        bh6Var.W = u99.d(xq1Var).y(j, kdVar, xq1Var);
        return mm7Var;
    }
}
