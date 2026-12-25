package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class az7 {
    public static final az7 b;
    public final xy7 a;

    static {
        if (Build.VERSION.SDK_INT >= 34) {
            b = vy7.s;
        } else {
            b = ty7.r;
        }
    }

    public az7(az7 az7Var) {
        if (az7Var == null) {
            this.a = new xy7(this);
            return;
        }
        xy7 xy7Var = az7Var.a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && (xy7Var instanceof wy7)) {
            this.a = new wy7(this, (wy7) xy7Var);
        } else if (i >= 34 && (xy7Var instanceof vy7)) {
            this.a = new vy7(this, (vy7) xy7Var);
        } else if (xy7Var instanceof uy7) {
            this.a = new uy7(this, (uy7) xy7Var);
        } else if (xy7Var instanceof ty7) {
            this.a = new ty7(this, (ty7) xy7Var);
        } else if (xy7Var instanceof sy7) {
            this.a = new sy7(this, (sy7) xy7Var);
        } else if (xy7Var instanceof ry7) {
            this.a = new ry7(this, (ry7) xy7Var);
        } else if (xy7Var instanceof qy7) {
            this.a = new qy7(this, (qy7) xy7Var);
        } else if (xy7Var instanceof py7) {
            this.a = new py7(this, (py7) xy7Var);
        } else {
            this.a = new xy7(this);
        }
        xy7Var.e(this);
    }

    public static ow3 a(ow3 ow3Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, ow3Var.a - i);
        int iMax2 = Math.max(0, ow3Var.b - i2);
        int iMax3 = Math.max(0, ow3Var.c - i3);
        int iMax4 = Math.max(0, ow3Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? ow3Var : ow3.a(iMax, iMax2, iMax3, iMax4);
    }

    public static az7 c(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        az7 az7Var = new az7(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = vt7.a;
            az7 az7VarA = rt7.a(view);
            xy7 xy7Var = az7Var.a;
            xy7Var.y(az7VarA);
            View rootView = view.getRootView();
            xy7Var.d(rootView);
            xy7Var.p(rootView);
            xy7Var.q();
            xy7Var.z(view.getWindowSystemUiVisibility());
        }
        return az7Var;
    }

    public final WindowInsets b() {
        xy7 xy7Var = this.a;
        if (xy7Var instanceof py7) {
            return ((py7) xy7Var).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof az7) {
            return Objects.equals(this.a, ((az7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        xy7 xy7Var = this.a;
        if (xy7Var == null) {
            return 0;
        }
        return xy7Var.hashCode();
    }

    public az7(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new wy7(this, windowInsets);
        } else if (i >= 34) {
            this.a = new vy7(this, windowInsets);
        } else {
            this.a = new uy7(this, windowInsets);
        }
    }
}
