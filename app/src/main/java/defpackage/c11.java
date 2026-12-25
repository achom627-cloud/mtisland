package defpackage;

import androidx.camera.camera2.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c11 implements y01 {
    public static final boolean c;
    public final ix5 a;
    public final g77 b;

    static {
        c = xc2.a().b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    public c11(bj0 bj0Var, ix5 ix5Var, cq7 cq7Var, ch7 ch7Var) {
        bj0Var.getClass();
        ix5Var.getClass();
        cq7Var.getClass();
        ch7Var.getClass();
        this.a = ix5Var;
        new g77(new z01(bj0Var, 1));
        this.b = new g77(new o8(18, this));
    }

    @Override // defpackage.y01
    public final void a(int i) {
        ((b11) this.b.getValue()).getClass();
    }
}
