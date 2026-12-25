package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ty7 extends sy7 {
    public static final az7 r = az7.c(null, WindowInsets.CONSUMED);

    public ty7(az7 az7Var, WindowInsets windowInsets) {
        super(az7Var, windowInsets);
    }

    @Override // defpackage.py7, defpackage.xy7
    public ow3 i(int i) {
        return ow3.b(this.c.getInsets(yy7.a(i)));
    }

    @Override // defpackage.py7, defpackage.xy7
    public ow3 j(int i) {
        return ow3.b(this.c.getInsetsIgnoringVisibility(yy7.a(i)));
    }

    @Override // defpackage.py7, defpackage.xy7
    public boolean u(int i) {
        return this.c.isVisible(yy7.a(i));
    }

    public ty7(az7 az7Var, ty7 ty7Var) {
        super(az7Var, ty7Var);
    }

    @Override // defpackage.py7, defpackage.xy7
    public final void d(View view) {
    }
}
