package defpackage;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ag7 extends ac1 {
    public boolean G0;
    public z83 H0;
    public final gc7 I0;

    public ag7(boolean z, nx4 nx4Var, boolean z2, y76 y76Var, z83 z83Var) {
        super(nx4Var, null, false, z2, null, y76Var, new ia1(7, z83Var, z));
        this.G0 = z;
        this.H0 = z83Var;
        this.I0 = new gc7(5, this);
    }

    @Override // defpackage.w
    public final void a1(zk6 zk6Var) {
        xk6.m(zk6Var, this.G0 ? bg7.U : bg7.V);
        xk6.d(zk6Var, ro3.m0);
        xk6.g(zk6Var, new ne(AutofillValue.forToggle(this.G0)));
        xk6.c(zk6Var, new sa1(zk6Var, 1));
    }
}
