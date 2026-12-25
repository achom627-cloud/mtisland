package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class md7 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ nd7 a;

    public md7(nd7 nd7Var) {
        this.a = nd7Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        cba.b("TextureViewImpl", "SurfaceTexture available. Size: " + i + "x" + i2);
        nd7 nd7Var = this.a;
        nd7Var.f = surfaceTexture;
        if (nd7Var.g == null) {
            nd7Var.h();
            return;
        }
        nd7Var.h.getClass();
        cba.b("TextureViewImpl", "Surface invalidated " + nd7Var.h);
        nd7Var.h.k.a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        nd7 nd7Var = this.a;
        nd7Var.f = null;
        le0 le0Var = nd7Var.g;
        if (le0Var == null) {
            cba.b("TextureViewImpl", "SurfaceTexture about to be destroyed");
            return true;
        }
        e26 e26Var = new e26(this, surfaceTexture, false, 14);
        le0Var.a(new ca3(0, le0Var, e26Var), nd7Var.e.getContext().getMainExecutor());
        nd7Var.j = surfaceTexture;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        cba.b("TextureViewImpl", "SurfaceTexture size changed: " + i + "x" + i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ie0 ie0Var = (ie0) this.a.k.getAndSet(null);
        if (ie0Var != null) {
            ie0Var.a(null);
        }
    }
}
