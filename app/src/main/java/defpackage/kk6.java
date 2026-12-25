package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kk6 {
    public static final em a = new em(Float.NaN, Float.NaN);
    public static final oj7 b = new oj7(new ri6(4), new ri6(5));
    public static final long c;
    public static final xy6 d;

    static {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        c = jFloatToRawIntBits;
        d = new xy6(3, new p95(jFloatToRawIntBits));
    }
}
