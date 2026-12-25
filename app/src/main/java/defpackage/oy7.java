package defpackage;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oy7 {
    public final Rect[][] a;
    public final Rect[][] b;

    public oy7(az7 az7Var) {
        this.a = new Rect[10][];
        this.b = new Rect[10][];
        c(az7Var);
    }

    public abstract az7 b();

    public void c(az7 az7Var) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> listF = az7Var.a.f(i);
            int iC = d59.c(i);
            this.a[iC] = (Rect[]) listF.toArray(new Rect[listF.size()]);
            if (i != 8) {
                List<Rect> listG = az7Var.a.g(i);
                this.b[iC] = (Rect[]) listG.toArray(new Rect[listG.size()]);
            }
        }
    }

    public abstract void d(ow3 ow3Var);

    public abstract void e(ow3 ow3Var);

    public oy7() {
        this(new az7((az7) null));
    }

    public final void a() {
    }
}
