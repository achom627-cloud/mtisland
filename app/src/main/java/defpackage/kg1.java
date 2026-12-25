package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kg1 {
    public static final float[] a;
    public static final float[] b;
    public static final nh7 c;
    public static final nh7 d;
    public static final d76 e;
    public static final d76 f;
    public static final d76 g;
    public static final d76 h;
    public static final d76 i;
    public static final d76 j;
    public static final d76 k;
    public static final d76 l;
    public static final d76 m;
    public static final d76 n;
    public static final d76 o;
    public static final d76 p;
    public static final d76 q;
    public static final d76 r;
    public static final p54 s;
    public static final p54 t;
    public static final d76 u;
    public static final d76 v;
    public static final d76 w;
    public static final ua5 x;
    public static final ig1[] y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        nh7 nh7Var = new nh7(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        nh7 nh7Var2 = new nh7(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        nh7 nh7Var3 = new nh7(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        c = nh7Var3;
        nh7 nh7Var4 = new nh7(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        d = nh7Var4;
        dx7 dx7Var = c99.d;
        d76 d76Var = new d76("sRGB IEC61966-2.1", fArr, dx7Var, nh7Var, 0);
        e = d76Var;
        d76 d76Var2 = new d76("sRGB IEC61966-2.1 (Linear)", fArr, dx7Var, 1.0d, 0.0f, 1.0f, 1);
        f = d76Var2;
        d76 d76Var3 = new d76("scRGB-nl IEC 61966-2-2:2003", fArr, dx7Var, null, new ev2(14), new ev2(15), -0.799f, 2.399f, nh7Var, 2);
        g = d76Var3;
        d76 d76Var4 = new d76("scRGB IEC 61966-2-2:2003", fArr, dx7Var, 1.0d, -0.5f, 7.499f, 3);
        h = d76Var4;
        d76 d76Var5 = new d76("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, dx7Var, new nh7(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        i = d76Var5;
        d76 d76Var6 = new d76("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, dx7Var, new nh7(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        j = d76Var6;
        d76 d76Var7 = new d76("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new dx7(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        k = d76Var7;
        d76 d76Var8 = new d76("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, dx7Var, nh7Var, 7);
        l = d76Var8;
        double d2 = 0.2222222222222222d;
        double d3 = 0.081d;
        double d4 = 2.2222222222222223d;
        double d5 = 0.9099181073703367d;
        double d6 = 0.09008189262966333d;
        d76 d76Var9 = new d76("NTSC (1953)", fArr2, c99.a, new nh7(d4, d5, d6, d2, d3), 8);
        m = d76Var9;
        d76 d76Var10 = new d76("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, dx7Var, new nh7(d4, d5, d6, d2, d3), 9);
        n = d76Var10;
        d76 d76Var11 = new d76("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, dx7Var, 2.2d, 0.0f, 1.0f, 10);
        o = d76Var11;
        d76 d76Var12 = new d76("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, c99.b, new nh7(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        p = d76Var12;
        dx7 dx7Var2 = c99.c;
        d76 d76Var13 = new d76("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, dx7Var2, 1.0d, -65504.0f, 65504.0f, 12);
        q = d76Var13;
        d76 d76Var14 = new d76("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, dx7Var2, 1.0d, -65504.0f, 65504.0f, 13);
        r = d76Var14;
        p54 p54Var = new p54(14, 1, 12884901889L, "Generic XYZ");
        s = p54Var;
        p54 p54Var2 = new p54(15, 0, 12884901890L, "Generic L*a*b*");
        t = p54Var2;
        d76 d76Var15 = new d76("None", fArr, dx7Var, nh7Var2, 16);
        u = d76Var15;
        d76 d76Var16 = new d76("Hybrid Log Gamma encoding", fArr3, dx7Var, null, new ev2(16), new ev2(17), 0.0f, 1.0f, nh7Var3, 17);
        v = d76Var16;
        d76 d76Var17 = new d76("Perceptual Quantizer encoding", fArr3, dx7Var, null, new ev2(18), new ev2(19), 0.0f, 1.0f, nh7Var4, 18);
        w = d76Var17;
        ua5 ua5Var = new ua5("Oklab", 12884901890L, 19);
        x = ua5Var;
        y = new ig1[]{d76Var, d76Var2, d76Var3, d76Var4, d76Var5, d76Var6, d76Var7, d76Var8, d76Var9, d76Var10, d76Var11, d76Var12, d76Var13, d76Var14, p54Var, p54Var2, d76Var15, d76Var16, d76Var17, ua5Var};
    }

    public static double a(nh7 nh7Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = nh7Var.b;
        double d6 = nh7Var.c;
        double d7 = nh7Var.d;
        double d8 = nh7Var.e;
        double d9 = nh7Var.f;
        double d10 = d5 * d4;
        return (nh7Var.g + 1.0d) * d3 * (d10 <= 1.0d ? Math.pow(d10, d6) : Math.exp((d4 - d9) * d7) + d8);
    }

    public static double b(nh7 nh7Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = 1.0d / nh7Var.b;
        double d5 = 1.0d / nh7Var.c;
        double d6 = 1.0d / nh7Var.d;
        double d7 = nh7Var.e;
        double d8 = nh7Var.f;
        double d9 = (d2 * d3) / (nh7Var.g + 1.0d);
        return d3 * (d9 <= 1.0d ? Math.pow(d9, d5) * d4 : (Math.log(d9 - d7) * d6) + d8);
    }

    public static double c(nh7 nh7Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = nh7Var.b;
        double d6 = nh7Var.d;
        double dPow = (Math.pow(d4, d6) * nh7Var.c) + d5;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d4, d6) * nh7Var.f) + nh7Var.e), nh7Var.g) * d3;
    }

    public static double d(nh7 nh7Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = -nh7Var.b;
        double d6 = nh7Var.e;
        double d7 = 1.0d / nh7Var.g;
        return Math.pow(Math.max((Math.pow(d4, d7) * d6) + d5, 0.0d) / ((Math.pow(d4, d7) * (-nh7Var.f)) + nh7Var.c), 1.0d / nh7Var.d) * d3;
    }
}
