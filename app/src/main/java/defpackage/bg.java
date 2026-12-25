package defpackage;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bg {
    public static final zf a() {
        return new zf(new Path());
    }

    public static final Path.Direction b(zi5 zi5Var) {
        int iOrdinal = zi5Var.ordinal();
        if (iOrdinal == 0) {
            return Path.Direction.CCW;
        }
        if (iOrdinal == 1) {
            return Path.Direction.CW;
        }
        ev2.m();
        return null;
    }

    public static final void c(String str) {
        throw new IllegalStateException(str);
    }
}
