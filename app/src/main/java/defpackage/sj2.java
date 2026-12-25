package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sj2 extends zg5 implements c36 {
    public final Drawable Z;
    public final ji5 a0 = a5a.k(0);
    public final ji5 b0;
    public final g77 c0;

    public sj2(Drawable drawable) {
        this.Z = drawable;
        m74 m74Var = uj2.a;
        this.b0 = a5a.k(new ht6((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : e4a.b(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())));
        this.c0 = new g77(new o8(28, this));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c36
    public final void a() {
        Drawable.Callback callback = (Drawable.Callback) this.c0.getValue();
        Drawable drawable = this.Z;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // defpackage.c36
    public final void b() {
        c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c36
    public final void c() {
        Drawable drawable = this.Z;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    @Override // defpackage.zg5
    public final boolean d(float f) {
        this.Z.setAlpha(xu9.c(ln4.i(f * 255.0f), 0, 255));
        return true;
    }

    @Override // defpackage.zg5
    public final boolean e(o40 o40Var) {
        this.Z.setColorFilter(o40Var != null ? o40Var.a : null);
        return true;
    }

    @Override // defpackage.zg5
    public final void f(d64 d64Var) {
        int i;
        d64Var.getClass();
        int iOrdinal = d64Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                ev2.m();
                return;
            }
        } else {
            i = 0;
        }
        this.Z.setLayoutDirection(i);
    }

    @Override // defpackage.zg5
    public final long i() {
        return ((ht6) this.b0.getValue()).a;
    }

    @Override // defpackage.zg5
    public final void j(lj2 lj2Var) {
        Drawable drawable = this.Z;
        lj2Var.getClass();
        am0 am0VarQ = lj2Var.J().q();
        ((Number) this.a0.getValue()).intValue();
        try {
            am0VarQ.m();
            drawable.setBounds(0, 0, ln4.i(ht6.e(lj2Var.d())), ln4.i(ht6.b(lj2Var.d())));
            Canvas canvas = zb.a;
            drawable.draw(((yb) am0VarQ).a);
        } finally {
            am0VarQ.j();
        }
    }
}
