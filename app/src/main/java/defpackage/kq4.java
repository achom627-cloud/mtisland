package defpackage;

import android.content.Context;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kq4 extends ie4 implements yp4 {
    public i86 u0;

    @Override // defpackage.yp4
    public final void e(wp4 wp4Var, MenuItem menuItem) {
        i86 i86Var = this.u0;
        if (i86Var != null) {
            i86Var.e(wp4Var, menuItem);
        }
    }

    @Override // defpackage.yp4
    public final void i(wp4 wp4Var, zp4 zp4Var) {
        i86 i86Var = this.u0;
        if (i86Var != null) {
            i86Var.i(wp4Var, zp4Var);
        }
    }

    @Override // defpackage.ie4
    public final dk2 q(Context context, boolean z) {
        jq4 jq4Var = new jq4(context, z);
        jq4Var.setHoverListener(this);
        return jq4Var;
    }
}
