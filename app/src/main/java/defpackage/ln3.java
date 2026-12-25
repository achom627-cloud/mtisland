package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ln3 implements jn3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater W = AtomicIntegerFieldUpdater.newUpdater(ln3.class, "closed");
    public static final /* synthetic */ AtomicIntegerFieldUpdater X = AtomicIntegerFieldUpdater.newUpdater(ln3.class, "clientRefCount$internal");
    public final g77 U;
    public final g77 V;
    private volatile /* synthetic */ int closed = 0;
    public volatile /* synthetic */ int clientRefCount$internal = 0;

    public ln3() {
        final int i = 0;
        this.U = new g77(new x83(this) { // from class: kn3
            public final /* synthetic */ ln3 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                ln3 ln3Var = this.V;
                switch (i2) {
                    case 0:
                        ((ea5) ln3Var).Y.getClass();
                        da2 da2Var = af2.a;
                        return o92.W;
                    default:
                        return e69.h(new y37(null), new lr1(g68.X, 0)).F((zq1) ln3Var.U.getValue()).F(new cr1("ktor-okhttp-context"));
                }
            }
        });
        final int i2 = 1;
        this.V = new g77(new x83(this) { // from class: kn3
            public final /* synthetic */ ln3 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                ln3 ln3Var = this.V;
                switch (i3) {
                    case 0:
                        ((ea5) ln3Var).Y.getClass();
                        da2 da2Var = af2.a;
                        return o92.W;
                    default:
                        return e69.h(new y37(null), new lr1(g68.X, 0)).F((zq1) ln3Var.U.getValue()).F(new cr1("ktor-okhttp-context"));
                }
            }
        });
    }

    public void close() {
        if (W.compareAndSet(this, 0, 1)) {
            vq1 vq1VarQ = g().Q(m7a.d0);
            v04 v04Var = vq1VarQ instanceof v04 ? (v04) vq1VarQ : null;
            if (v04Var == null) {
                return;
            }
            v04Var.y0();
        }
    }

    @Override // defpackage.gr1
    public xq1 g() {
        return (xq1) this.V.getValue();
    }
}
