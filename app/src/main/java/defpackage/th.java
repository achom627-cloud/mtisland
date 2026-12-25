package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class th implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;

    public /* synthetic */ th(int i, long j, Object obj) {
        this.U = i;
        this.W = obj;
        this.V = j;
    }

    @Override // defpackage.x83
    public final Object c() {
        switch (this.U) {
            case 0:
                return ((go6) ((x80) this.W)).b(this.V);
            default:
                qx0 qx0Var = (qx0) this.W;
                long j = this.V;
                if (qx0Var.z.U.getValue() == ks6.W) {
                    if (((Boolean) qx0Var.V.U.getValue()).booleanValue()) {
                        qx0Var.b(new sm0(et7.Y));
                    }
                    if (j == Long.MIN_VALUE) {
                        hr0 hr0Var = (hr0) qx0Var.y0.getValue();
                        if (hr0Var != null) {
                            qx0.q(qx0Var, hr0Var.b);
                        }
                    } else {
                        qx0Var.n(new gf(qx0Var, j21.U, Long.valueOf(j), null, 2));
                    }
                } else {
                    synchronized (qx0Var.d0) {
                        int iIndexOf = qx0Var.c0.indexOf(Long.valueOf(j));
                        if (iIndexOf > 0) {
                            ArrayList arrayListO0 = df1.o0(qx0Var.c0);
                            arrayListO0.set(iIndexOf, arrayListO0.get(0));
                            arrayListO0.set(0, Long.valueOf(j));
                            qx0Var.c0 = arrayListO0;
                            if (((Boolean) qx0Var.V.U.getValue()).booleanValue()) {
                                qx0Var.b(new sm0(et7.Y));
                            }
                            qx0Var.s();
                        }
                    }
                }
                return mm7.a;
        }
    }
}
