package defpackage;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mp8 {
    public final j79 a;
    public boolean b;
    public long c;
    public long d;

    public mp8(j79 j79Var) {
        if (j79Var != null) {
            this.a = j79Var;
        } else {
            b66.d("ticker");
            throw null;
        }
    }

    public final void a() {
        if (this.b) {
            ev2.r("This stopwatch is already running.");
        } else {
            this.b = true;
            this.d = this.a.f();
        }
    }

    public final String toString() {
        TimeUnit timeUnit;
        String str;
        long jF = this.b ? (this.a.f() - this.d) + this.c : this.c;
        long j = jF / 86400000000000L;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (j > 0) {
            timeUnit = TimeUnit.DAYS;
        } else if (jF / 3600000000000L > 0) {
            timeUnit = TimeUnit.HOURS;
        } else if (jF / 60000000000L > 0) {
            timeUnit = TimeUnit.MINUTES;
        } else if (jF / 1000000000 > 0) {
            timeUnit = TimeUnit.SECONDS;
        } else if (jF / 1000000 > 0) {
            timeUnit = TimeUnit.MILLISECONDS;
        } else {
            timeUnit = jF / 1000 > 0 ? TimeUnit.MICROSECONDS : timeUnit2;
        }
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jF / timeUnit2.convert(1L, timeUnit)));
        switch (jp8.a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        return hi0.l(str2, " ", str);
    }
}
