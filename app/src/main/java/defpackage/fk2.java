package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fk2 implements ll6, kk2 {
    public final ll6 a;
    public final int b;

    public fk2(ll6 ll6Var, int i) {
        ll6Var.getClass();
        this.a = ll6Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        ev2.e(i, 46, "count must be non-negative, but was ");
        throw null;
    }

    @Override // defpackage.kk2
    public final ll6 a(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new fk2(this, i) : new fk2(this.a, i2);
    }

    @Override // defpackage.ll6
    public final Iterator iterator() {
        return new ek2(this);
    }
}
