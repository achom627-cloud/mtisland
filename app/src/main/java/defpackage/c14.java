package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c14 extends y93 implements o93 {
    public static final c14 b0 = new c14(3, f14.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        Object objS;
        f14 f14Var = (f14) obj;
        ch6 ch6Var = (ch6) obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14.U;
        do {
            objS = f14Var.S();
            if (!(objS instanceof hu3)) {
                if (!(objS instanceof hi1)) {
                    objS = l99.b(objS);
                }
                ((bh6) ch6Var).Y = objS;
            }
            return mm7.a;
        } while (f14Var.r0(objS) < 0);
        ((bh6) ch6Var).W = u6a.f(f14Var, true, new a14(f14Var, ch6Var));
        return mm7.a;
    }
}
