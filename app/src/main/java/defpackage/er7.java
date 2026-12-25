package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class er7 extends z00 {
    public final Object i;

    public er7(p00 p00Var, Object obj) {
        super(Collections.EMPTY_LIST);
        j(p00Var);
        this.i = obj;
    }

    @Override // defpackage.z00
    public final float b() {
        return 1.0f;
    }

    @Override // defpackage.z00
    public final Object e() {
        p00 p00Var = this.e;
        Object obj = this.i;
        float f = this.d;
        return p00Var.y(0.0f, 0.0f, obj, obj, f, f, f);
    }

    @Override // defpackage.z00
    public final Object f(l44 l44Var, float f) {
        return e();
    }

    @Override // defpackage.z00
    public final void h() {
        if (this.e != null) {
            super.h();
        }
    }

    @Override // defpackage.z00
    public final void i(float f) {
        this.d = f;
    }
}
