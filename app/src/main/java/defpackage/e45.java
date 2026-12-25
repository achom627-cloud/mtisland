package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class e45 {
    public final ty4 a = new ty4(new u35[16]);
    public final yx4 b = new yx4(10);

    public boolean a(wg4 wg4Var, c64 c64Var, x8a x8aVar, boolean z) {
        ty4 ty4Var = this.a;
        Object[] objArr = ty4Var.U;
        int i = ty4Var.W;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z2 = ((u35) objArr[i2]).a(wg4Var, c64Var, x8aVar, z) || z2;
        }
        return z2;
    }

    public void b(x8a x8aVar) {
        ty4 ty4Var = this.a;
        int i = ty4Var.W;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((u35) ty4Var.U[i]).d.b == 0) {
                ty4Var.n(i);
            }
        }
    }
}
