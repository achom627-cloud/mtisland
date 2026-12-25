package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class du1 {
    public static final Path A;
    public static final Path B;
    public static final Path C;
    public static final Path D;
    public static final Path E;
    public static final Path F;
    public static final Path G;
    public static final Path H;
    public static final Path I;
    public static final Path J;
    public static final Path K;
    public static final Path L;
    public static final Path M;
    public static final Path N;
    public static final Path O;
    public static final Path P;
    public static final Path Q;
    public static final Path R;
    public static final Path S;
    public static final Path T;
    public static final Path U;
    public static final Path a;
    public static final Path b;
    public static final Path c;
    public static final Path d;
    public static final Path e;
    public static final Path f;
    public static final Path g;
    public static final Path h;
    public static final Path i;
    public static final Path j;
    public static final Path k;
    public static final Path l;
    public static final Path m;
    public static final Path n;
    public static final Path o;
    public static final Path p;
    public static final Path q;
    public static final Path r;
    public static final Path s;
    public static final Path t;
    public static final Path u;
    public static final Path v;
    public static final Path w;
    public static final Path x;
    public static final Path y;
    public static final Path z;

    static {
        char c2;
        z09 z09Var;
        Path path = new Path();
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(63.0f, 63.0f, 63.0f, direction);
        a = path;
        Path path2 = new Path();
        path2.addRect(new RectF(0.0f, 0.0f, 126.0f, 126.0f), direction);
        b = path2;
        c = h3a.c(ry9.b(6, 66.0f, 63.0f, 63.0f, new oq1(2, 20.0f), null, 32));
        d = h3a.c(ry9.b(3, 99.0f, 58.0f, 63.0f, new oq1(31.5f, 0.5f), null, 32));
        Path pathC = h3a.c(ry9.b(3, 99.0f, 58.0f, 63.0f, new oq1(31.5f, 0.5f), null, 32));
        Matrix matrix = new Matrix();
        matrix.setRotate(-90.0f, 63.0f, 63.0f);
        pathC.transform(matrix);
        e = pathC;
        f = h3a.c(f3a.d(10, 69.0f, 55.0f, new oq1(2, 20.0f), null, 48));
        g = h3a.c(ry9.b(4, 79.0f, 63.0f, 63.0f, new oq1(2, 38.0f), null, 32));
        Path pathC2 = h3a.c(f3a.d(4, 137.0f, 54.0f, new oq1(35.0f, 0.7f), null, 48));
        Matrix matrix2 = new Matrix();
        matrix2.setRotate(45.0f, 63.0f, 63.0f);
        pathC2.transform(matrix2);
        h = pathC2;
        Path pathC3 = h3a.c(ry9.b(4, 81.0f, 58.0f, 63.0f, new oq1(33.157894f, 0.8f), null, 32));
        Matrix matrix3 = new Matrix();
        matrix3.setRotate(45.0f, 58.0f, 63.0f);
        matrix3.postTranslate(5.12f, 0.0f);
        pathC3.transform(matrix3);
        c(pathC3, 1.1f);
        i = pathC3;
        z09 z09Var2 = en4.a;
        y86 y86VarB = en4.l;
        if (y86VarB == null) {
            c2 = ' ';
            y86VarB = z09.i(z09Var2, qz8.l(new dn4((((long) Float.floatToRawIntBits(0.892f)) & 4294967295L) | (Float.floatToRawIntBits(0.5f) << 32), new oq1(2, 0.313f)), new dn4((((long) Float.floatToRawIntBits(1.05f)) & 4294967295L) | (Float.floatToRawIntBits(-0.216f) << 32), new oq1(2, 0.207f)), new dn4((((long) Float.floatToRawIntBits(0.499f)) << 32) | (((long) Float.floatToRawIntBits(-0.16f)) & 4294967295L), new oq1(0.215f, 1.0f)), new dn4((((long) Float.floatToRawIntBits(1.06f)) & 4294967295L) | (Float.floatToRawIntBits(1.225f) << 32), new oq1(2, 0.211f))), 1, 12).b();
            en4.l = y86VarB;
        } else {
            c2 = ' ';
        }
        Path pathD = d(y86VarB);
        c(pathD, 1.4f);
        j = pathD;
        Path pathD2 = d(z09.r());
        c(pathD2, 1.27f);
        k = pathD2;
        y86 y86VarB2 = en4.s;
        if (y86VarB2 == null) {
            y86VarB2 = z09.i(z09Var2, qz8.l(new dn4((((long) Float.floatToRawIntBits(0.5f)) << c2) | (((long) Float.floatToRawIntBits(1.08f)) & 4294967295L), new oq1(2, 0.085f)), new dn4((((long) Float.floatToRawIntBits(0.358f)) << c2) | (((long) Float.floatToRawIntBits(0.843f)) & 4294967295L), new oq1(2, 0.085f))), 8, 12).b();
            en4.s = y86VarB2;
        }
        Path pathD3 = d(y86VarB2);
        c(pathD3, 1.3f);
        l = pathD3;
        Path pathC4 = h3a.c(ry9.c(new float[]{63.0f, 2.0f, 112.0f, 63.0f, 63.0f, 124.0f, 14.0f, 63.0f}, qz8.l(new oq1(18.0f, 0.6f), new oq1(24.0f, 0.6f), new oq1(18.0f, 0.6f), new oq1(24.0f, 0.6f)), 0.0f, 0.0f, 26));
        c(pathC4, 1.27f);
        m = pathC4;
        y86 y86VarB3 = en4.w;
        if (y86VarB3 == null) {
            y86VarB3 = z09.i(z09Var2, qz8.l(new dn4((((long) Float.floatToRawIntBits(r15)) << c2) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), new oq1(2, 1.0f)), new dn4((((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(1.0f) << c2), new oq1(2, 1.0f)), new dn4((((long) Float.floatToRawIntBits(1.0f)) << c2) | (((long) Float.floatToRawIntBits(1.14f)) & 4294967295L), new oq1(0.254f, 0.106f)), new dn4((((long) Float.floatToRawIntBits(0.575f)) << c2) | (((long) Float.floatToRawIntBits(0.906f)) & 4294967295L), new oq1(2, 0.253f))), 1, 4).b();
            en4.w = y86VarB3;
        }
        Path pathD4 = d(y86VarB3);
        c(pathD4, 1.3f);
        n = pathD4;
        Path pathD5 = d(z09Var2.p());
        c(pathD5, 1.245f);
        o = pathD5;
        y86 y86VarB4 = en4.y;
        if (y86VarB4 == null) {
            y86VarB4 = z09.i(z09Var2, qz8.l(new dn4((((long) Float.floatToRawIntBits(r15)) << c2) | (((long) Float.floatToRawIntBits(0.036f)) & 4294967295L)), new dn4((((long) Float.floatToRawIntBits(0.758f)) << c2) | (((long) Float.floatToRawIntBits(-0.101f)) & 4294967295L), new oq1(2, 0.209f))), 8, 12).b();
            en4.y = y86VarB4;
        }
        Path pathD6 = d(y86VarB4);
        c(pathD6, 1.32f);
        p = pathD6;
        Path pathD7 = d(z09Var2.j());
        c(pathD7, 1.32f);
        q = pathD7;
        y86 y86VarB5 = en4.q;
        if (y86VarB5 == null) {
            z09Var = z09Var2;
            y86VarB5 = z09.i(z09Var, qz8.l(new dn4((((long) Float.floatToRawIntBits(0.171f)) << c2) | (((long) Float.floatToRawIntBits(0.841f)) & 4294967295L), new oq1(2, 0.159f)), new dn4((((long) Float.floatToRawIntBits(-0.02f)) << c2) | (((long) Float.floatToRawIntBits(r15)) & 4294967295L), new oq1(2, 0.14f)), new dn4((((long) Float.floatToRawIntBits(0.159f)) & 4294967295L) | (Float.floatToRawIntBits(0.17f) << c2), new oq1(2, 0.159f))), 2, 12).b();
            en4.q = y86VarB5;
        } else {
            z09Var = z09Var2;
        }
        Path pathD8 = d(y86VarB5);
        c(pathD8, 1.27f);
        r = pathD8;
        Path pathD9 = d(z09Var.k());
        c(pathD9, 1.395f);
        s = pathD9;
        y86 y86VarB6 = en4.k;
        if (y86VarB6 == null) {
            y86VarB6 = z09.i(z09Var, qz8.l(new dn4((((long) Float.floatToRawIntBits(1.004f)) << c2) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L), new oq1(0.148f, 0.417f)), new dn4((((long) Float.floatToRawIntBits(0.0f)) << c2) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L), new oq1(2, 0.151f)), new dn4((((long) Float.floatToRawIntBits(0.0f)) << c2) | (((long) Float.floatToRawIntBits(-0.003f)) & 4294967295L), new oq1(2, 0.148f)), new dn4((((long) Float.floatToRawIntBits(0.02f)) & 4294967295L) | (Float.floatToRawIntBits(0.978f) << c2), new oq1(2, 0.803f))), 1, 12).b();
            en4.k = y86VarB6;
        }
        Path pathD10 = d(y86VarB6);
        c(pathD10, 1.24f);
        t = pathD10;
        y86 y86VarB7 = en4.D;
        if (y86VarB7 == null) {
            y86VarB7 = z09.i(z09Var, qz8.l(new dn4((((long) Float.floatToRawIntBits(0.796f)) << c2) | (((long) Float.floatToRawIntBits(r15)) & 4294967295L)), new dn4((((long) Float.floatToRawIntBits(0.853f)) << c2) | (((long) Float.floatToRawIntBits(0.518f)) & 4294967295L), new oq1(2, 1.0f)), new dn4((((long) Float.floatToRawIntBits(0.992f)) << c2) | (((long) Float.floatToRawIntBits(0.631f)) & 4294967295L), new oq1(2, 1.0f)), new dn4((((long) Float.floatToRawIntBits(1.0f)) & 4294967295L) | (Float.floatToRawIntBits(0.968f) << c2), new oq1(2, 1.0f))), 2, 4).b();
            en4.D = y86VarB7;
        }
        Path pathD11 = d(y86VarB7);
        c(pathD11, 1.25f);
        u = pathD11;
        y86 y86VarB8 = en4.j;
        if (y86VarB8 == null) {
            oq1 oq1Var = en4.e;
            oq1 oq1Var2 = en4.c;
            y86VarB8 = c3a.g(ry9.b(4, 0.0f, 0.0f, 0.0f, null, qz8.l(oq1Var, oq1Var, oq1Var2, oq1Var2), 30), en4.h).b();
            en4.j = y86VarB8;
        }
        Path pathD12 = d(y86VarB8);
        c(pathD12, 1.24f);
        v = pathD12;
        y86 y86VarB9 = en4.p;
        if (y86VarB9 == null) {
            y86VarB9 = c3a.g(ry9.b(3, 0.0f, 0.0f, 0.0f, en4.c, null, 46), en4.g).b();
            en4.p = y86VarB9;
        }
        c(d(y86VarB9), 1.15f);
        Path pathD13 = d(z09Var.m());
        c(pathD13, 1.28f);
        w = pathD13;
        y86 y86VarB10 = en4.m;
        if (y86VarB10 == null) {
            oq1 oq1Var3 = en4.c;
            oq1 oq1Var4 = en4.e;
            y86VarB10 = ry9.a(new float[]{0.8f, 0.5f, -0.8f, 0.5f, -0.8f, -0.5f, 0.8f, -0.5f}, oq1.c, qz8.l(oq1Var3, oq1Var3, oq1Var4, oq1Var4), 0.0f, 0.0f).b();
            en4.m = y86VarB10;
        }
        Path pathD14 = d(y86VarB10);
        c(pathD14, 1.25f);
        x = pathD14;
        y86 y86VarB11 = en4.z;
        if (y86VarB11 == null) {
            y86VarB11 = z09.i(z09Var, qz8.l(new dn4((((long) Float.floatToRawIntBits(r15)) << c2) | (((long) Float.floatToRawIntBits(-0.006f)) & 4294967295L), new oq1(2, 0.006f)), new dn4((((long) Float.floatToRawIntBits(0.158f)) & 4294967295L) | (Float.floatToRawIntBits(0.592f) << c2), new oq1(2, 0.006f))), 12, 12).b();
            en4.z = y86VarB11;
        }
        Path pathD15 = d(y86VarB11);
        c(pathD15, 1.25f);
        y = pathD15;
        Path pathD16 = d(z09Var.q());
        c(pathD16, 1.27f);
        z = pathD16;
        y86 y86VarB12 = en4.B;
        if (y86VarB12 == null) {
            y86VarB12 = z09.i(z09Var, qz8.l(new dn4((((long) Float.floatToRawIntBits(0.37f)) << c2) | (((long) Float.floatToRawIntBits(0.187f)) & 4294967295L)), new dn4((((long) Float.floatToRawIntBits(0.416f)) << c2) | (((long) Float.floatToRawIntBits(0.049f)) & 4294967295L), new oq1(2, 0.381f)), new dn4((((long) Float.floatToRawIntBits(0.479f)) << c2) | (((long) Float.floatToRawIntBits(0.001f)) & 4294967295L), new oq1(2, 0.095f))), 8, 4).b();
            en4.B = y86VarB12;
        }
        Path pathD17 = d(y86VarB12);
        c(pathD17, 1.26f);
        A = pathD17;
        y86 y86VarB13 = en4.C;
        if (y86VarB13 == null) {
            y86VarB13 = z09.i(z09Var, qz8.l(new dn4((((long) Float.floatToRawIntBits(r15)) << c2) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), new dn4((((long) Float.floatToRawIntBits(0.704f)) << c2) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), new dn4((((long) Float.floatToRawIntBits(0.704f)) << c2) | (((long) Float.floatToRawIntBits(0.065f)) & 4294967295L)), new dn4((((long) Float.floatToRawIntBits(0.065f)) & 4294967295L) | (Float.floatToRawIntBits(r6) << c2)), new dn4((((long) Float.floatToRawIntBits(r7)) & 4294967295L) | (Float.floatToRawIntBits(0.843f) << c2)), new dn4((((long) Float.floatToRawIntBits(0.926f)) << c2) | (((long) Float.floatToRawIntBits(0.148f)) & 4294967295L)), new dn4((((long) Float.floatToRawIntBits(0.296f)) & 4294967295L) | (Float.floatToRawIntBits(0.926f) << c2)), new dn4((((long) Float.floatToRawIntBits(0.296f)) & 4294967295L) | (Float.floatToRawIntBits(1.0f) << c2))), 2, 4).b();
            en4.C = y86VarB13;
        }
        Path pathD18 = d(y86VarB13);
        c(pathD18, 1.24f);
        B = pathD18;
        y86 y86VarB14 = en4.E;
        if (y86VarB14 == null) {
            y86VarB14 = z09.i(z09Var, qz8.l(new dn4((((long) Float.floatToRawIntBits(r15)) << c2) | (((long) Float.floatToRawIntBits(0.268f)) & 4294967295L), new oq1(2, 0.016f)), new dn4((((long) Float.floatToRawIntBits(0.792f)) << c2) | (((long) Float.floatToRawIntBits(-0.066f)) & 4294967295L), new oq1(2, 0.958f)), new dn4((((long) Float.floatToRawIntBits(1.064f)) << c2) | (((long) Float.floatToRawIntBits(0.276f)) & 4294967295L), new oq1(2, 1.0f)), new dn4((((long) Float.floatToRawIntBits(0.501f)) << c2) | (((long) Float.floatToRawIntBits(0.946f)) & 4294967295L), new oq1(2, 0.129f))), 1, 4).b();
            en4.E = y86VarB14;
        }
        Path pathD19 = d(y86VarB14);
        c(pathD19, 1.28f);
        C = pathD19;
        Path path3 = new Path();
        try {
            ak5.b(f99.b("M6.5,20Q4.22,20 2.61,18.43 1,16.85 1,14.58q0,-1.95 1.17,-3.48 1.18,-1.53 3.08,-1.95 .63,-2.3 2.5,-3.72Q9.63,4 12,4q2.93,0 4.96,2.04Q19,8.07 19,11q1.73,0.2 2.86,1.5Q23,13.78 23,15.5q0,1.88 -1.31,3.19T18.5,20Z"), path3);
            Matrix matrix4 = new Matrix();
            matrix4.setTranslate(-1.0f, -4.0f);
            matrix4.postScale(5.7272725f, 5.7272725f);
            matrix4.postTranslate(0.0f, 17.18182f);
            path3.transform(matrix4);
            D = path3;
            Path path4 = new Path();
            path4.addRoundRect(new RectF(0.0f, 0.0f, 126.0f, 126.0f), new float[]{18.0f, 18.0f, 72.0f, 72.0f, 18.0f, 18.0f, 72.0f, 72.0f}, direction);
            E = path4;
            Path path5 = new Path();
            path5.addRoundRect(new RectF(0.0f, 0.0f, 126.0f, 126.0f), new float[]{72.0f, 72.0f, 18.0f, 18.0f, 72.0f, 72.0f, 18.0f, 18.0f}, direction);
            F = path5;
            Path path6 = new Path();
            path6.addRoundRect(new RectF(0.0f, 0.0f, 126.0f, 126.0f), new float[]{63.0f, 63.0f, 18.0f, 18.0f, 63.0f, 63.0f, 63.0f, 63.0f}, direction);
            G = path6;
            H = a(true, false, false);
            I = a(false, true, false);
            J = a(false, false, true);
            K = e(pathD12, 90.0f);
            L = e(pathD12, 180.0f);
            M = e(pathD12, 270.0f);
            N = e(pathD4, 90.0f);
            O = e(pathD4, 180.0f);
            P = e(pathD4, 270.0f);
            Path path7 = new Path(pathD5);
            Matrix matrix5 = new Matrix();
            matrix5.setScale(-1.0f, 1.0f, 63.0f, 63.0f);
            path7.transform(matrix5);
            Q = path7;
            Path path8 = new Path();
            path8.addRoundRect(new RectF(0.0f, 0.0f, 126.0f, 126.0f), 22.0f, 22.0f, direction);
            Path path9 = new Path();
            path9.addCircle(0.0f, 63.0f, 20.0f, direction);
            path9.addCircle(126.0f, 63.0f, 20.0f, direction);
            path8.op(path9, Path.Op.DIFFERENCE);
            R = path8;
            Path path10 = new Path();
            try {
                ak5.b(f99.b("M50.4,0H75.6C106.85,0 126,19.15 126,50.4V75.6C126,106.85 106.85,126 75.6,126H50.4C19.15,126 0,106.85 0,75.6V50.4C0,19.15 19.15,0 50.4,0Z"), path10);
                S = path10;
                Path path11 = new Path();
                path11.moveTo(0.0f, 26.0f);
                path11.quadTo(0.0f, 0.0f, 26.0f, 0.0f);
                path11.lineTo(100.0f, 0.0f);
                path11.quadTo(126.0f, 0.0f, 126.0f, 26.0f);
                path11.lineTo(126.0f, 108.0f);
                path11.quadTo(126.0f, 126.0f, 109.75f, 118.26f);
                path11.lineTo(82.86f, 105.46f);
                path11.quadTo(63.0f, 96.0f, 43.14f, 105.46f);
                path11.lineTo(16.25f, 118.26f);
                path11.quadTo(0.0f, 126.0f, 0.0f, 108.0f);
                path11.close();
                T = path11;
                Path path12 = new Path();
                float fSqrt = 36.9f / ((float) Math.sqrt(2.0d));
                float f2 = -fSqrt;
                float fSqrt2 = f2 - ((float) Math.sqrt(2016.0101f - (fSqrt * fSqrt)));
                float degrees = (float) Math.toDegrees((float) Math.atan2(f2 - fSqrt2, fSqrt));
                float f3 = 2.0f * fSqrt;
                float fSqrt3 = f3 - (((float) Math.sqrt(2.0d)) * 20.0f);
                float f4 = fSqrt2 - 8.0f;
                float f5 = fSqrt2 + 8.0f;
                RectF rectF = new RectF(-8.0f, f4, 8.0f, f5);
                path12.moveTo(0.0f, f5);
                float f6 = degrees - 90.0f;
                path12.arcTo(rectF, 90.0f, f6);
                float f7 = f2 - 36.9f;
                float f8 = f2 + 36.9f;
                float f9 = 225.0f - degrees;
                path12.arcTo(new RectF(fSqrt - 36.9f, f7, fSqrt + 36.9f, f8), degrees + 180.0f, f9);
                path12.lineTo(20.0f / ((float) Math.sqrt(2.0d)), f3 - (20.0f / ((float) Math.sqrt(2.0d))));
                float f10 = fSqrt3 - 20.0f;
                float f11 = fSqrt3 + 20.0f;
                path12.arcTo(new RectF(-20.0f, f10, 20.0f, f11), 45.0f, 90.0f);
                path12.lineTo((-2.0f) * fSqrt, 0.0f);
                path12.arcTo(new RectF(f7, f7, f8, f8), 135.0f, f9);
                path12.arcTo(rectF, 180.0f - degrees, f6);
                path12.close();
                Matrix matrix6 = new Matrix();
                matrix6.setTranslate(63.0f, 63.0f - ((f7 + f11) / 2.0f));
                path12.transform(matrix6);
                U = path12;
            } catch (RuntimeException e2) {
                e83.p("Error in parsing ".concat("M50.4,0H75.6C106.85,0 126,19.15 126,50.4V75.6C126,106.85 106.85,126 75.6,126H50.4C19.15,126 0,106.85 0,75.6V50.4C0,19.15 19.15,0 50.4,0Z"), e2);
            }
        } catch (RuntimeException e3) {
            e83.p(r1.concat("M6.5,20Q4.22,20 2.61,18.43 1,16.85 1,14.58q0,-1.95 1.17,-3.48 1.18,-1.53 3.08,-1.95 .63,-2.3 2.5,-3.72Q9.63,4 12,4q2.93,0 4.96,2.04Q19,8.07 19,11q1.73,0.2 2.86,1.5Q23,13.78 23,15.5q0,1.88 -1.31,3.19T18.5,20Z"), e3);
        }
    }

    public static Path a(boolean z2, boolean z3, boolean z4) {
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, 0.0f, 126.0f, 126.0f), new float[]{b(z2), b(z2), 63.0f, 63.0f, b(z3), b(z3), b(z4), b(z4)}, Path.Direction.CW);
        return path;
    }

    public static final float b(boolean z2) {
        return z2 ? 18.0f : 63.0f;
    }

    public static void c(Path path, float f2) {
        Matrix matrix = new Matrix();
        matrix.setScale(f2, f2, 63.0f, 63.0f);
        path.transform(matrix);
    }

    public static Path d(y86 y86Var) {
        Path pathC = h3a.c(y86Var);
        Matrix matrix = new Matrix();
        long j2 = y86Var.b;
        matrix.setScale(100.0f, 100.0f, xf9.e(j2) + 0.01f, xf9.f(j2));
        matrix.postTranslate(63.0f, 63.0f);
        pathC.transform(matrix);
        return pathC;
    }

    public static Path e(Path path, float f2) {
        Path path2 = new Path(path);
        Matrix matrix = new Matrix();
        matrix.setRotate(f2, 63.0f, 63.0f);
        path2.transform(matrix);
        return path2;
    }
}
