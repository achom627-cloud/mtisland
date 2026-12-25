package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ht1 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    public /* synthetic */ ht1(int i, x83 x83Var) {
        this.U = 2;
        this.V = i;
        this.W = x83Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        boolean z = true;
        z = true;
        int i2 = this.V;
        Object obj = this.W;
        switch (i) {
            case 0:
                v92 v92Var = (v92) obj;
                return Float.valueOf(xu9.b(Math.abs(((fi5) v92Var.d.Y).i() + (v92Var.k() - i2)), 0.0f, 1.0f));
            case 1:
                q6 q6Var = (q6) obj;
                q6Var.getClass();
                rp1 rp1Var = null;
                xq7.I(q6Var, new o5(q6Var, z, rp1Var, 2));
                x25 x25Var = x25.V;
                xq7.I(q6Var, new p5(q6Var, x25Var, rp1Var, 4));
                int iE = m58.e(i2, x25Var);
                if (iE != i2) {
                    xq7.I(q6Var, new r3(q6Var, iE, rp1Var, z ? 1 : 0));
                }
                return mm7.a;
            case 2:
                return new v92(i2, 0.0f, (x83) obj);
            case 3:
                ug5 ug5Var = (ug5) obj;
                if (ug5Var.m() <= i2) {
                    z = false;
                } else if (Math.abs(i2 - ug5Var.k()) <= 1) {
                    List list = ug5Var.l().a;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((wn4) it.next()).a == i2) {
                            }
                        }
                        z = false;
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            default:
                return Integer.valueOf(((sc7) ((vz) obj).e).b.d(i2));
        }
    }

    public /* synthetic */ ht1(Object obj, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = i;
    }
}
