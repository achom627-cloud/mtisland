package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class sy7 extends ry7 {
    public ow3 o;
    public ow3 p;
    public ow3 q;

    public sy7(az7 az7Var, WindowInsets windowInsets) {
        super(az7Var, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // defpackage.xy7
    public ow3 k() {
        if (this.p == null) {
            this.p = ow3.b(this.c.getMandatorySystemGestureInsets());
        }
        return this.p;
    }

    @Override // defpackage.xy7
    public ow3 m() {
        if (this.o == null) {
            this.o = ow3.b(this.c.getSystemGestureInsets());
        }
        return this.o;
    }

    @Override // defpackage.xy7
    public ow3 o() {
        if (this.q == null) {
            this.q = ow3.b(this.c.getTappableElementInsets());
        }
        return this.q;
    }

    @Override // defpackage.py7, defpackage.xy7
    public az7 r(int i, int i2, int i3, int i4) {
        return az7.c(null, this.c.inset(i, i2, i3, i4));
    }

    public sy7(az7 az7Var, sy7 sy7Var) {
        super(az7Var, sy7Var);
        this.o = null;
        this.p = null;
        this.q = null;
    }
}
