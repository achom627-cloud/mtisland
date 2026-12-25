package defpackage;

import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bz7 extends e26 {
    @Override // defpackage.e26
    public final void w(boolean z) {
        ((WindowInsetsController) this.V).setSystemBarsAppearance(z ? 16 : 0, 16);
    }

    @Override // defpackage.e26
    public final void x(boolean z) {
        ((WindowInsetsController) this.V).setSystemBarsAppearance(z ? 8 : 0, 8);
    }
}
