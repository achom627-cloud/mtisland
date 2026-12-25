package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kg6 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;

    public /* synthetic */ kg6(km3 km3Var, int i, int i2) {
        this.U = 2;
        this.X = km3Var;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.W;
        int i3 = this.V;
        Object obj = this.X;
        switch (i) {
            case 0:
                z83 z83Var = (z83) obj;
                int i4 = i3 - 1;
                if (i4 >= i2) {
                    i2 = i4;
                }
                z83Var.n(Float.valueOf(i2));
                break;
            case 1:
                z83 z83Var2 = (z83) obj;
                int i5 = i3 + 1;
                if (i5 <= i2) {
                    i2 = i5;
                }
                z83Var2.n(Float.valueOf(i2));
                break;
            default:
                km3 km3Var = (km3) obj;
                try {
                    km3Var.q0.y(i3, i2, true);
                } catch (IOException e) {
                    pt2 pt2Var = pt2.X;
                    km3Var.g(pt2Var, pt2Var, e);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ kg6(int i, int i2, int i3, z83 z83Var) {
        this.U = i3;
        this.V = i;
        this.W = i2;
        this.X = z83Var;
    }
}
