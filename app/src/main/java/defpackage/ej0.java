package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ej0 {
    public static final lu a = f4a.b(0);

    public static final cj0 a(yi0 yi0Var) {
        try {
            Trace.beginSection("CameraPipe");
            return new cj0(new gv1(new i86(13, yi0Var), new op2(yi0Var.b)));
        } finally {
            Trace.endSection();
        }
    }
}
