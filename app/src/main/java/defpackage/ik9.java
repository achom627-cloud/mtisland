package defpackage;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ik9 implements Closeable {
    public static final HashMap Z = new HashMap();
    public int U;
    public long V;
    public long W;
    public long X = 2147483647L;
    public long Y = -2147483648L;

    public ik9(String str) {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.V;
        if (j != 0) {
            m(j);
        } else {
            ev2.r("Did you forget to call start()?");
        }
    }

    public void g() {
        this.V = SystemClock.elapsedRealtimeNanos() / 1000;
    }

    public void h(long j) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j2 = this.W;
        if (j2 != 0 && jElapsedRealtimeNanos - j2 >= 1000000) {
            this.U = 0;
            this.V = 0L;
            this.X = 2147483647L;
            this.Y = -2147483648L;
        }
        this.W = jElapsedRealtimeNanos;
        this.U++;
        this.X = Math.min(this.X, j);
        this.Y = Math.max(this.Y, j);
        if (this.U % 50 == 0) {
            Locale locale = Locale.US;
            tm9.l();
        }
        if (this.U % 500 == 0) {
            this.U = 0;
            this.V = 0L;
            this.X = 2147483647L;
            this.Y = -2147483648L;
        }
    }

    public void m(long j) {
        h((SystemClock.elapsedRealtimeNanos() / 1000) - j);
    }
}
