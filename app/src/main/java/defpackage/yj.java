package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yj extends t54 implements z83 {
    public static final yj W;
    public static final yj X;
    public static final yj Y;
    public static final yj Z;
    public static final yj a0;
    public static final yj b0;
    public static final yj c0;
    public static final yj d0;
    public static final yj e0;
    public static final yj f0;
    public static final yj g0;
    public static final yj h0;
    public static final yj i0;
    public static final yj j0;
    public static final yj k0;
    public static final yj l0;
    public final /* synthetic */ int V;

    static {
        int i = 1;
        W = new yj(i, 0);
        X = new yj(i, 1);
        Y = new yj(i, 2);
        Z = new yj(i, 3);
        a0 = new yj(i, 4);
        b0 = new yj(i, 5);
        c0 = new yj(i, 6);
        d0 = new yj(i, 7);
        e0 = new yj(i, 8);
        f0 = new yj(i, 9);
        g0 = new yj(i, 10);
        h0 = new yj(i, 11);
        i0 = new yj(i, 12);
        j0 = new yj(i, 13);
        k0 = new yj(i, 14);
        l0 = new yj(i, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yj(int i, int i2) {
        super(i);
        this.V = i2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        switch (this.V) {
            case 0:
                return new bp1(ts2.e(u2a.f(220, 90, null, 4), 2).a(ts2.h(u2a.f(220, 90, null, 4), 0.92f, 4)), ts2.g(u2a.f(90, 0, null, 6), 2));
            case 1:
                return obj;
            case 2:
                return null;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 4:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case 5:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return bool3;
            case 6:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                return bool4;
            case 7:
                long jA = ef1.a(((ef1) obj).a, kg1.x);
                return new gm(ef1.e(jA), ef1.i(jA), ef1.h(jA), ef1.f(jA));
            case 8:
                long j = ((qh7) obj).a;
                return new em(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            case 9:
                em emVar = (em) obj;
                return new qh7(hz4.b(emVar.a, emVar.b));
            case 10:
                return u2a.e(0.0f, 0.0f, null, 7);
            case 11:
                ((tx3) obj).getClass();
                return new lx3(0L);
            case 12:
                return new tx3(((tx3) obj).a);
            case 13:
                return ts2.d;
            case 14:
                return mm7.a;
            case 15:
                ((a46) obj).getClass();
                return Boolean.TRUE;
            case 16:
                return new tx3((((long) ((int) (((tx3) obj).a & 4294967295L))) & 4294967295L) | (((long) 0) << 32));
            case 17:
                return new tx3((((long) ((int) (((tx3) obj).a >> 32))) << 32) | (((long) 0) & 4294967295L));
            case 18:
                return new tx3((((long) ((int) (((tx3) obj).a & 4294967295L))) & 4294967295L) | (((long) 0) << 32));
            default:
                return new tx3((((long) ((int) (((tx3) obj).a >> 32))) << 32) | (((long) 0) & 4294967295L));
        }
    }
}
