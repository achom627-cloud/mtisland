package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oo8 extends j79 {
    public final /* synthetic */ int b;

    @Override // defpackage.j79
    public final long f() {
        switch (this.b) {
            case 0:
                return SystemClock.elapsedRealtimeNanos();
            default:
                return SystemClock.elapsedRealtime() * 1000000;
        }
    }
}
