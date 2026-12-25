package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mg7 implements View.OnClickListener {
    public final d3 U;
    public final /* synthetic */ og7 V;

    public mg7(og7 og7Var) {
        this.V = og7Var;
        Context context = og7Var.a.getContext();
        CharSequence charSequence = og7Var.h;
        d3 d3Var = new d3();
        d3Var.e = 4096;
        d3Var.g = 4096;
        d3Var.l = null;
        d3Var.m = null;
        d3Var.n = false;
        d3Var.o = false;
        d3Var.p = 16;
        d3Var.i = context;
        d3Var.a = charSequence;
        this.U = d3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        og7 og7Var = this.V;
        Window.Callback callback = og7Var.k;
        if (callback == null || !og7Var.l) {
            return;
        }
        callback.onMenuItemSelected(0, this.U);
    }
}
