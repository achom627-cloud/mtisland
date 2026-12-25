package defpackage;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c44 extends ku4 implements b44 {
    public z83 i0;
    public z83 j0;

    @Override // defpackage.b44
    public final boolean b0(KeyEvent keyEvent) {
        z83 z83Var = this.i0;
        if (z83Var != null) {
            return ((Boolean) z83Var.n(new x34(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // defpackage.b44
    public final boolean m(KeyEvent keyEvent) {
        z83 z83Var = this.j0;
        if (z83Var != null) {
            return ((Boolean) z83Var.n(new x34(keyEvent))).booleanValue();
        }
        return false;
    }
}
