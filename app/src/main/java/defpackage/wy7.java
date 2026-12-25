package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wy7 extends vy7 {
    public wy7(az7 az7Var, WindowInsets windowInsets) {
        super(az7Var, windowInsets);
    }

    @Override // defpackage.py7, defpackage.xy7
    public List<Rect> f(int i) {
        return this.c.getBoundingRects(zy7.a(i));
    }

    @Override // defpackage.py7, defpackage.xy7
    public List<Rect> g(int i) {
        return this.c.getBoundingRectsIgnoringVisibility(zy7.a(i));
    }

    public wy7(az7 az7Var, wy7 wy7Var) {
        super(az7Var, wy7Var);
    }

    @Override // defpackage.py7, defpackage.xy7
    public void q() {
    }
}
