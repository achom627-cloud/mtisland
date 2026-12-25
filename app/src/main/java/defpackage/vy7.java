package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class vy7 extends uy7 {
    public static final az7 s = az7.c(null, WindowInsets.CONSUMED);

    public vy7(az7 az7Var, WindowInsets windowInsets) {
        super(az7Var, windowInsets);
    }

    @Override // defpackage.ty7, defpackage.py7, defpackage.xy7
    public ow3 i(int i) {
        return ow3.b(this.c.getInsets(zy7.a(i)));
    }

    @Override // defpackage.ty7, defpackage.py7, defpackage.xy7
    public ow3 j(int i) {
        return ow3.b(this.c.getInsetsIgnoringVisibility(zy7.a(i)));
    }

    @Override // defpackage.ty7, defpackage.py7, defpackage.xy7
    public boolean u(int i) {
        return this.c.isVisible(zy7.a(i));
    }

    public vy7(az7 az7Var, vy7 vy7Var) {
        super(az7Var, vy7Var);
    }

    @Override // defpackage.py7, defpackage.xy7
    public void p(View view) {
    }
}
