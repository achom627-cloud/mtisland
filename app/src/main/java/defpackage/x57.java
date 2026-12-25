package defpackage;

import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x57 implements SurfaceHolder.Callback {
    public Size a;
    public t57 b;
    public t57 c;
    public ca2 d;
    public Size e;
    public boolean f = false;
    public boolean g = false;
    public final /* synthetic */ y57 h;

    public x57(y57 y57Var) {
        this.h = y57Var;
    }

    public final void a() {
        ca2 ca2Var;
        if (this.b != null) {
            cba.b("SurfaceViewImpl", "Request canceled: " + this.b);
            if (!this.b.c() || (ca2Var = this.d) == null) {
                return;
            }
            ca2Var.a();
        }
    }

    public final boolean b() {
        y57 y57Var = this.h;
        Surface surface = y57Var.e.getHolder().getSurface();
        if (this.f || this.b == null || !Objects.equals(this.a, this.e)) {
            return false;
        }
        cba.b("SurfaceViewImpl", "Surface set on Preview.");
        ca2 ca2Var = this.d;
        t57 t57Var = this.b;
        Objects.requireNonNull(t57Var);
        t57Var.a(surface, y57Var.e.getContext().getMainExecutor(), new o57(1, ca2Var));
        this.f = true;
        y57Var.d = true;
        y57Var.f();
        return true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        cba.b("SurfaceViewImpl", "Surface changed. Size: " + i2 + "x" + i3);
        this.e = new Size(i2, i3);
        b();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        t57 t57Var;
        cba.b("SurfaceViewImpl", "Surface created.");
        if (!this.g || (t57Var = this.c) == null) {
            return;
        }
        t57Var.c();
        t57Var.i.a(null);
        this.c = null;
        this.g = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        cba.b("SurfaceViewImpl", "Surface destroyed.");
        if (!this.f) {
            a();
        } else if (this.b != null) {
            cba.b("SurfaceViewImpl", "Surface closed " + this.b);
            this.b.k.a();
        }
        this.g = true;
        t57 t57Var = this.b;
        if (t57Var != null) {
            this.c = t57Var;
        }
        this.f = false;
        this.b = null;
        this.d = null;
        this.e = null;
        this.a = null;
    }
}
