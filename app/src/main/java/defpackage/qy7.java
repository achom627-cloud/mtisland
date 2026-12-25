package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class qy7 extends py7 {
    public ow3 n;

    public qy7(az7 az7Var, qy7 qy7Var) {
        super(az7Var, qy7Var);
        this.n = null;
        this.n = qy7Var.n;
    }

    @Override // defpackage.xy7
    public az7 b() {
        return az7.c(null, this.c.consumeStableInsets());
    }

    @Override // defpackage.xy7
    public az7 c() {
        return az7.c(null, this.c.consumeSystemWindowInsets());
    }

    @Override // defpackage.xy7
    public final ow3 l() {
        if (this.n == null) {
            WindowInsets windowInsets = this.c;
            this.n = ow3.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.n;
    }

    @Override // defpackage.xy7
    public boolean s() {
        return this.c.isConsumed();
    }

    public qy7(az7 az7Var, WindowInsets windowInsets) {
        super(az7Var, windowInsets);
        this.n = null;
    }
}
