package defpackage;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fh5 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public fh5(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int iE = ng1.e(4.5f, -1, i);
        int iE2 = ng1.e(3.0f, -1, i);
        if (iE != -1 && iE2 != -1) {
            this.h = ng1.j(-1, iE);
            this.g = ng1.j(-1, iE2);
            this.f = true;
            return;
        }
        int iE3 = ng1.e(4.5f, -16777216, i);
        int iE4 = ng1.e(3.0f, -16777216, i);
        if (iE3 == -1 || iE4 == -1) {
            this.h = iE != -1 ? ng1.j(-1, iE) : ng1.j(-16777216, iE3);
            this.g = iE2 != -1 ? ng1.j(-1, iE2) : ng1.j(-16777216, iE4);
            this.f = true;
        } else {
            this.h = ng1.j(-16777216, iE3);
            this.g = ng1.j(-16777216, iE4);
            this.f = true;
        }
    }

    public final float[] b() {
        if (this.i == null) {
            this.i = new float[3];
        }
        ng1.a(this.a, this.b, this.c, this.i);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fh5.class == obj.getClass()) {
            fh5 fh5Var = (fh5) obj;
            if (this.e == fh5Var.e && this.d == fh5Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(fh5.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}
