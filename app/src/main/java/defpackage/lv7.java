package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lv7 {
    public final long a;
    public final List b;
    public final int c;

    public lv7(long j, List list, int i) {
        list.getClass();
        this.a = j;
        this.b = list;
        this.c = i;
    }

    public static long a(lv7 lv7Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - lv7Var.a;
        if (jElapsedRealtime < 0) {
            return 0L;
        }
        return jElapsedRealtime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv7)) {
            return false;
        }
        lv7 lv7Var = (lv7) obj;
        return this.a == lv7Var.a && oz3.d(this.b, lv7Var.b) && this.c == lv7Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + uq1.d(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "VoiceRecording(startedAt=" + this.a + ", levels=" + this.b + ", sampleCount=" + this.c + ")";
    }
}
