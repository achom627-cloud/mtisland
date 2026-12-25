package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xm6 extends w63 {
    public final Object X;
    public final js3 Y;
    public final int Z;
    public final int a0;

    public xm6(us3 us3Var, Size size, js3 js3Var) {
        super(us3Var);
        this.X = new Object();
        if (size == null) {
            this.Z = this.V.c();
            this.a0 = this.V.b();
        } else {
            this.Z = size.getWidth();
            this.a0 = size.getHeight();
        }
        this.Y = js3Var;
    }

    @Override // defpackage.w63, defpackage.us3
    public final int b() {
        return this.a0;
    }

    @Override // defpackage.w63, defpackage.us3
    public final int c() {
        return this.Z;
    }

    @Override // defpackage.w63, defpackage.us3
    public final js3 w() {
        return this.Y;
    }
}
