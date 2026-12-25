package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ry7 extends qy7 {
    public ry7(az7 az7Var, WindowInsets windowInsets) {
        super(az7Var, windowInsets);
    }

    @Override // defpackage.xy7
    public az7 a() {
        return az7.c(null, this.c.consumeDisplayCutout());
    }

    @Override // defpackage.py7, defpackage.xy7
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ry7)) {
            return false;
        }
        ry7 ry7Var = (ry7) obj;
        return Objects.equals(this.c, ry7Var.c) && Objects.equals(this.g, ry7Var.g) && py7.K(this.h, ry7Var.h);
    }

    @Override // defpackage.xy7
    public bf2 h() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new bf2(displayCutout);
    }

    @Override // defpackage.xy7
    public int hashCode() {
        return this.c.hashCode();
    }

    public ry7(az7 az7Var, ry7 ry7Var) {
        super(az7Var, ry7Var);
    }
}
