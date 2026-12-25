package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iy7 extends oy7 {
    public final WindowInsets.Builder c;

    public iy7(az7 az7Var) {
        super(az7Var);
        WindowInsets windowInsetsB = az7Var.b();
        this.c = windowInsetsB != null ? new WindowInsets.Builder(windowInsetsB) : new WindowInsets.Builder();
    }

    @Override // defpackage.oy7
    public az7 b() {
        a();
        az7 az7VarC = az7.c(null, this.c.build());
        xy7 xy7Var = az7VarC.a;
        xy7Var.w(null);
        xy7Var.v(null);
        xy7Var.A(this.a);
        xy7Var.B(this.b);
        return az7VarC;
    }

    @Override // defpackage.oy7
    public void d(ow3 ow3Var) {
        this.c.setStableInsets(ow3Var.c());
    }

    @Override // defpackage.oy7
    public void e(ow3 ow3Var) {
        this.c.setSystemWindowInsets(ow3Var.c());
    }

    public iy7() {
        this.c = new WindowInsets.Builder();
    }
}
