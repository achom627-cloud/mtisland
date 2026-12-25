package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nt7 implements wo7 {
    public final lu a = f4a.b(0);

    @Override // defpackage.wo7
    public final void reset() {
        this.a.a = 0;
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "reset: videoUsage = 0");
        }
    }

    @Override // defpackage.wo7
    public final void b(bp7 bp7Var) {
    }
}
