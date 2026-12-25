package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g73 extends d1a implements ju7, fb5, k4, ab6, u73 {
    public final vn V;
    public final vn W;
    public final Handler X;
    public final r73 Y;
    public final /* synthetic */ vn Z;

    public g73(vn vnVar) {
        this.Z = vnVar;
        Handler handler = new Handler();
        this.Y = new r73();
        this.V = vnVar;
        this.W = vnVar;
        this.X = handler;
    }

    @Override // defpackage.fb5
    public final eb5 b() {
        return this.Z.b();
    }

    @Override // defpackage.ab6
    public final e26 c() {
        return (e26) this.Z.X.W;
    }

    @Override // defpackage.d1a
    public final View e(int i) {
        return this.Z.findViewById(i);
    }

    @Override // defpackage.d1a
    public final boolean f() {
        Window window = this.Z.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.k4
    public final ti1 g() {
        return this.Z.c0;
    }

    @Override // defpackage.ju7
    public final iu7 h() {
        return this.Z.h();
    }

    @Override // defpackage.fc4
    public final ic4 i() {
        return this.Z.q0;
    }

    @Override // defpackage.u73
    public final void a() {
    }
}
