package defpackage;

import android.view.View;
import android.view.WindowInsetsAnimation;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sw3 extends r51 implements Runnable, va5, View.OnAttachStateChangeListener {
    public final cz7 V;
    public boolean W;
    public boolean X;
    public az7 Y;

    public sw3(cz7 cz7Var) {
        super(!cz7Var.t ? 1 : 0);
        this.V = cz7Var;
    }

    @Override // defpackage.r51
    public final void a(hy7 hy7Var) {
        this.W = false;
        this.X = false;
        az7 az7Var = this.Y;
        if (((WindowInsetsAnimation) hy7Var.a.V).getDurationMillis() > 0 && az7Var != null) {
            xy7 xy7Var = az7Var.a;
            cz7 cz7Var = this.V;
            cz7Var.s.f(i59.c(xy7Var.i(8)));
            cz7Var.r.f(i59.c(xy7Var.i(8)));
            cz7.b(cz7Var, az7Var);
        }
        this.Y = null;
    }

    @Override // defpackage.r51
    public final void b(hy7 hy7Var) {
        this.W = true;
        this.X = true;
    }

    @Override // defpackage.r51
    public final az7 c(az7 az7Var, List list) {
        cz7 cz7Var = this.V;
        cz7.b(cz7Var, az7Var);
        return cz7Var.t ? az7.b : az7Var;
    }

    @Override // defpackage.r51
    public final e26 d(hy7 hy7Var, e26 e26Var) {
        this.W = false;
        return e26Var;
    }

    @Override // defpackage.va5
    public final az7 f(View view, az7 az7Var) {
        this.Y = az7Var;
        cz7 cz7Var = this.V;
        ir7 ir7Var = cz7Var.r;
        xy7 xy7Var = az7Var.a;
        ir7Var.f(i59.c(xy7Var.i(8)));
        if (!this.W && !this.X) {
            cz7Var.s.f(i59.c(xy7Var.i(8)));
            cz7.b(cz7Var, az7Var);
        }
        return cz7Var.t ? az7.b : az7Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.W) {
            this.W = false;
            this.X = false;
            az7 az7Var = this.Y;
            if (az7Var != null) {
                cz7 cz7Var = this.V;
                cz7Var.s.f(i59.c(az7Var.a.i(8)));
                cz7.b(cz7Var, az7Var);
                this.Y = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
