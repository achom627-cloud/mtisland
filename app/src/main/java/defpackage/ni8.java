package defpackage;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ni8 {
    public final Random a = new Random();
    public final long b = 120000000000L;
    public long c = 1000000000;

    public final long a() {
        long j = this.c;
        double d = j;
        this.c = Math.min((long) (1.6d * d), this.b);
        double d2 = 0.2d * d;
        double d3 = d * (-0.2d);
        if (d2 >= d3) {
            return j + ((long) ((this.a.nextDouble() * (d2 - d3)) + d3));
        }
        b66.j();
        return 0L;
    }
}
