package defpackage;

import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s39 extends lt4 implements b00 {
    public final boolean Z;

    public s39(e00 e00Var, ih9 ih9Var, Executor executor, v6a v6aVar) {
        super(ih9Var, executor);
        boolean zC = qm8.c();
        this.Z = zC;
        kf1 kf1Var = new kf1(20, false);
        kf1Var.W = qm8.a(e00Var);
        ax9 ax9Var = new ax9(kf1Var);
        xo xoVar = new xo();
        xoVar.c = zC ? yv9.W : yv9.V;
        xoVar.d = ax9Var;
        u09.U.execute(new s51((Object) v6aVar, (Object) new cf(xoVar, 1), (Object) cw9.f0, (Serializable) v6aVar.c(), 6));
    }

    @Override // defpackage.lt4, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        super.close();
    }

    @Override // defpackage.od5
    public final my2[] g() {
        return this.Z ? pd5.a : new my2[]{pd5.b};
    }
}
