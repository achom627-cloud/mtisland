package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k40 {
    public static final ze3 c = new ze3(0, "StreamingFormatChecker", "");
    public final LinkedList a = new LinkedList();
    public long b = -1;

    public final void a(ew3 ew3Var) {
        if (ew3Var.f != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long lValueOf = Long.valueOf(jElapsedRealtime);
        LinkedList linkedList = this.a;
        linkedList.add(lValueOf);
        if (linkedList.size() > 5) {
            linkedList.removeFirst();
        }
        if (linkedList.size() == 5) {
            Long l = (Long) linkedList.peekFirst();
            ni9.e(l);
            if (jElapsedRealtime - l.longValue() < 5000) {
                long j = this.b;
                if (j == -1 || jElapsedRealtime - j >= 5000) {
                    this.b = jElapsedRealtime;
                    ze3 ze3Var = c;
                    if (Log.isLoggable(ze3Var.b, 5)) {
                        Log.w("StreamingFormatChecker", ze3Var.a("ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit."));
                    }
                }
            }
        }
    }
}
