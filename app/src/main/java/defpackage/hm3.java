package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hm3 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ km3 V;
    public final /* synthetic */ int W;

    public /* synthetic */ hm3(km3 km3Var, int i, List list, boolean z) {
        this.U = 2;
        this.V = km3Var;
        this.W = i;
    }

    @Override // defpackage.x83
    public final Object c() {
        switch (this.U) {
            case 0:
                km3 km3Var = this.V;
                int i = this.W;
                km3Var.e0.getClass();
                try {
                    km3Var.q0.z(i, pt2.b0);
                    synchronized (km3Var) {
                        km3Var.s0.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
                return mm7.a;
            case 1:
                km3 km3Var2 = this.V;
                int i2 = this.W;
                km3Var2.e0.getClass();
                synchronized (km3Var2) {
                    km3Var2.s0.remove(Integer.valueOf(i2));
                }
                return mm7.a;
            default:
                km3 km3Var3 = this.V;
                int i3 = this.W;
                km3Var3.e0.getClass();
                try {
                    km3Var3.q0.z(i3, pt2.b0);
                    synchronized (km3Var3) {
                        km3Var3.s0.remove(Integer.valueOf(i3));
                    }
                } catch (IOException unused2) {
                }
                return mm7.a;
        }
    }

    public /* synthetic */ hm3(km3 km3Var, int i, Object obj, int i2) {
        this.U = i2;
        this.V = km3Var;
        this.W = i;
    }
}
