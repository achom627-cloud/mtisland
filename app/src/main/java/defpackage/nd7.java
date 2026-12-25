package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nd7 extends cu5 {
    public TextureView e;
    public SurfaceTexture f;
    public le0 g;
    public t57 h;
    public boolean i;
    public SurfaceTexture j;
    public AtomicReference k;
    public ca2 l;

    @Override // defpackage.cu5
    public final View a() {
        return this.e;
    }

    @Override // defpackage.cu5
    public final Bitmap b() {
        TextureView textureView = this.e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.e.getBitmap();
    }

    @Override // defpackage.cu5
    public final void c() {
        if (!this.i || this.j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.j;
        if (surfaceTexture != surfaceTexture2) {
            this.e.setSurfaceTexture(surfaceTexture2);
            this.j = null;
            this.i = false;
        }
    }

    @Override // defpackage.cu5
    public final void d() {
        this.i = true;
    }

    @Override // defpackage.cu5
    public final void e(t57 t57Var, ca2 ca2Var) {
        ca2 ca2Var2;
        Size size = t57Var.b;
        this.a = size;
        size.getClass();
        FrameLayout frameLayout = this.b;
        TextureView textureView = new TextureView(frameLayout.getContext());
        this.e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.a.getWidth(), this.a.getHeight()));
        this.e.setSurfaceTextureListener(new md7(this));
        frameLayout.removeAllViews();
        frameLayout.addView(this.e);
        t57 t57Var2 = this.h;
        if (t57Var2 != null && t57Var2.c() && (ca2Var2 = this.l) != null) {
            ca2Var2.a();
            this.l = null;
        }
        this.h = t57Var;
        this.l = ca2Var;
        Executor mainExecutor = this.e.getContext().getMainExecutor();
        yc6 yc6Var = new yc6(4, this, t57Var);
        j56 j56Var = t57Var.j.c;
        if (j56Var != null) {
            j56Var.a(yc6Var, mainExecutor);
        }
        h();
    }

    @Override // defpackage.cu5
    public final le4 g() {
        ie0 ie0Var = new ie0();
        ie0Var.c = new j56();
        le0 le0Var = new le0(ie0Var);
        ie0Var.b = le0Var;
        ie0Var.a = uq1.class;
        try {
            this.k.set(ie0Var);
            ie0Var.a = "textureViewImpl_waitForNextFrame";
            return le0Var;
        } catch (Exception e) {
            le0Var.c(e);
            return le0Var;
        }
    }

    public final void h() {
        SurfaceTexture surfaceTexture;
        Size size = this.a;
        if (size == null || (surfaceTexture = this.f) == null || this.h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.a.getHeight());
        Surface surface = new Surface(this.f);
        t57 t57Var = this.h;
        le0 le0VarC = l9a.c(new d11(7, this, surface));
        this.g = le0VarC;
        le0VarC.V.a(new kg0(this, surface, le0VarC, t57Var, 2), this.e.getContext().getMainExecutor());
        this.d = true;
        f();
    }
}
