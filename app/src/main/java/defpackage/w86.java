package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w86 implements w00, wn1 {
    public final ti4 a;
    public final z00 b;
    public vo6 c;

    public w86(ti4 ti4Var, a10 a10Var, v86 v86Var) {
        this.a = ti4Var;
        z00 z00VarE = v86Var.a.e();
        this.b = z00VarE;
        a10Var.d(z00VarE);
        z00VarE.a(this);
    }

    public static int d(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i3 * i2 != i) {
            i3--;
        }
        return i - (i3 * i2);
    }

    @Override // defpackage.w00
    public final void b() {
        this.a.invalidateSelf();
    }

    @Override // defpackage.wn1
    public final void c(List list, List list2) {
    }
}
