package defpackage;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ph implements z97 {
    public final View a;
    public final z83 b;
    public final x83 c;
    public final az4 d = new az4();
    public final xw6 e = new xw6(new kh(this, 0));
    public final kh f = new kh(this, 1);
    public final kh g = new kh(this, 2);
    public ActionMode h;
    public k i;
    public Runnable j;

    public ph(View view, z83 z83Var, x83 x83Var) {
        this.a = view;
        this.b = z83Var;
        this.c = x83Var;
    }

    @Override // defpackage.z97
    public final Object a(q97 q97Var, e67 e67Var) {
        Object objB = az4.b(this.d, new xa(this, q97Var, null, 2), e67Var);
        return objB == hr1.U ? objB : mm7.a;
    }
}
