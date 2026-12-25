package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n44 {
    public static hy6 b;
    public static final LinearInterpolator a = new LinearInterpolator();
    public static final ds1 c = ds1.R("t", "s", "e", "o", "i", "h", "to", "ti");
    public static final ds1 d = ds1.R("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        WeakReference weakReference;
        Interpolator pathInterpolator;
        pointF.x = et4.b(pointF.x, -1.0f, 1.0f);
        pointF.y = et4.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = et4.b(pointF2.x, -1.0f, 1.0f);
        float fB = et4.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fB;
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        Matrix matrix = pq7.a;
        int i = f != 0.0f ? (int) (527.0f * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        if (fB != 0.0f) {
            i = (int) (i * 31 * fB);
        }
        synchronized (n44.class) {
            if (b == null) {
                b = new hy6(0);
            }
            weakReference = (WeakReference) b.b(i);
        }
        Interpolator interpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
        if (weakReference != null && interpolator != null) {
            return interpolator;
        }
        try {
            pathInterpolator = new PathInterpolator(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            pathInterpolator = "The Path cannot loop back on itself.".equals(e.getMessage()) ? new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        try {
            WeakReference weakReference2 = new WeakReference(pathInterpolator);
            synchronized (n44.class) {
                b.d(i, weakReference2);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return pathInterpolator;
    }

    /* JADX WARN: Code duplicated, block: B:99:0x01f6  */
    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002d. Please report as an issue. */
    public static l44 b(u24 u24Var, ji4 ji4Var, float f, jr7 jr7Var, boolean z, boolean z2) {
        Object obj;
        Interpolator interpolatorA;
        Interpolator interpolatorA2;
        Interpolator interpolatorA3;
        Object obj2;
        l44 l44Var;
        ds1 ds1Var;
        ds1 ds1Var2;
        PointF pointF;
        ds1 ds1Var3 = c;
        LinearInterpolator linearInterpolator = a;
        if (!z || !z2) {
            ds1 ds1Var4 = ds1Var3;
            if (!z) {
                return new l44(jr7Var.n(u24Var, f));
            }
            u24Var.h();
            PointF pointFB = null;
            PointF pointFB2 = null;
            PointF pointFB3 = null;
            PointF pointFB4 = null;
            boolean z3 = false;
            Object objN = null;
            float fE = 0.0f;
            Object objN2 = null;
            while (u24Var.y()) {
                ds1Var4 = ds1Var4;
                switch (u24Var.R(ds1Var4)) {
                    case 0:
                        fE = (float) u24Var.E();
                        continue;
                    case 1:
                        objN = jr7Var.n(u24Var, f);
                        break;
                    case 2:
                        objN2 = jr7Var.n(u24Var, f);
                        break;
                    case 3:
                        pointFB4 = a34.b(u24Var, 1.0f);
                        break;
                    case 4:
                        pointFB = a34.b(u24Var, 1.0f);
                        break;
                    case 5:
                        z3 = u24Var.F() == 1;
                        break;
                    case 6:
                        pointFB2 = a34.b(u24Var, f);
                        break;
                    case 7:
                        pointFB3 = a34.b(u24Var, f);
                        break;
                    default:
                        u24Var.U();
                        break;
                }
            }
            u24Var.r();
            if (!z3) {
                if (pointFB4 == null || pointFB == null) {
                    obj = objN2;
                } else {
                    interpolatorA = a(pointFB4, pointFB);
                    obj = objN2;
                }
                l44 l44Var2 = new l44(ji4Var, objN, obj, interpolatorA, fE, (Float) null);
                l44Var2.o = pointFB2;
                l44Var2.p = pointFB3;
                return l44Var2;
            }
            obj = objN;
            interpolatorA = linearInterpolator;
            l44 l44Var3 = new l44(ji4Var, objN, obj, interpolatorA, fE, (Float) null);
            l44Var3.o = pointFB2;
            l44Var3.p = pointFB3;
            return l44Var3;
        }
        u24Var.h();
        PointF pointF2 = null;
        PointF pointFB5 = null;
        PointF pointFB6 = null;
        boolean z4 = false;
        PointF pointFB7 = null;
        PointF pointFB8 = null;
        PointF pointF3 = null;
        Object objN3 = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        float fE2 = 0.0f;
        Object objN4 = null;
        while (u24Var.y()) {
            int iR = u24Var.R(ds1Var3);
            ds1 ds1Var5 = d;
            linearInterpolator = linearInterpolator;
            switch (iR) {
                case 0:
                    ds1Var = ds1Var3;
                    fE2 = (float) u24Var.E();
                    ds1Var3 = ds1Var;
                    break;
                case 1:
                    ds1Var = ds1Var3;
                    objN3 = jr7Var.n(u24Var, f);
                    ds1Var3 = ds1Var;
                    break;
                case 2:
                    ds1Var = ds1Var3;
                    objN4 = jr7Var.n(u24Var, f);
                    ds1Var3 = ds1Var;
                    break;
                case 3:
                    ds1Var = ds1Var3;
                    boolean z5 = z4;
                    Object obj3 = objN3;
                    PointF pointF6 = pointF4;
                    if (u24Var.I() == 3) {
                        u24Var.h();
                        float fE3 = 0.0f;
                        float fE4 = 0.0f;
                        float fE5 = 0.0f;
                        float fE6 = 0.0f;
                        while (u24Var.y()) {
                            int iR2 = u24Var.R(ds1Var5);
                            if (iR2 != 0) {
                                if (iR2 != 1) {
                                    u24Var.U();
                                } else if (u24Var.I() == 7) {
                                    fE6 = (float) u24Var.E();
                                    fE4 = fE6;
                                } else {
                                    u24Var.g();
                                    fE4 = (float) u24Var.E();
                                    fE6 = u24Var.I() == 7 ? (float) u24Var.E() : fE4;
                                    u24Var.m();
                                }
                            } else if (u24Var.I() == 7) {
                                fE5 = (float) u24Var.E();
                                fE3 = fE5;
                            } else {
                                u24Var.g();
                                fE3 = (float) u24Var.E();
                                fE5 = u24Var.I() == 7 ? (float) u24Var.E() : fE3;
                                u24Var.m();
                            }
                        }
                        PointF pointF7 = new PointF(fE3, fE4);
                        pointF4 = new PointF(fE5, fE6);
                        u24Var.r();
                        pointF3 = pointF7;
                    } else {
                        pointFB7 = a34.b(u24Var, f);
                        pointF4 = pointF6;
                    }
                    z4 = z5;
                    objN3 = obj3;
                    ds1Var3 = ds1Var;
                    break;
                case 4:
                    boolean z6 = z4;
                    if (u24Var.I() == 3) {
                        u24Var.h();
                        float fE7 = 0.0f;
                        float fE8 = 0.0f;
                        float fE9 = 0.0f;
                        float fE10 = 0.0f;
                        while (u24Var.y()) {
                            Object obj4 = objN3;
                            int iR3 = u24Var.R(ds1Var5);
                            if (iR3 != 0) {
                                ds1Var2 = ds1Var3;
                                if (iR3 != 1) {
                                    u24Var.U();
                                } else if (u24Var.I() == 7) {
                                    fE10 = (float) u24Var.E();
                                    pointF4 = pointF4;
                                    fE8 = fE10;
                                } else {
                                    pointF = pointF4;
                                    u24Var.g();
                                    fE8 = (float) u24Var.E();
                                    fE10 = u24Var.I() == 7 ? (float) u24Var.E() : fE8;
                                    u24Var.m();
                                    pointF4 = pointF;
                                }
                            } else {
                                ds1Var2 = ds1Var3;
                                pointF = pointF4;
                                if (u24Var.I() == 7) {
                                    fE9 = (float) u24Var.E();
                                    pointF4 = pointF;
                                    fE7 = fE9;
                                } else {
                                    u24Var.g();
                                    fE7 = (float) u24Var.E();
                                    fE9 = u24Var.I() == 7 ? (float) u24Var.E() : fE7;
                                    u24Var.m();
                                    pointF4 = pointF;
                                }
                            }
                            objN3 = obj4;
                            ds1Var3 = ds1Var2;
                        }
                        ds1Var = ds1Var3;
                        PointF pointF8 = new PointF(fE7, fE8);
                        pointF2 = new PointF(fE9, fE10);
                        u24Var.r();
                        pointF5 = pointF8;
                    } else {
                        ds1Var = ds1Var3;
                        pointFB8 = a34.b(u24Var, f);
                    }
                    z4 = z6;
                    ds1Var3 = ds1Var;
                    break;
                case 5:
                    z4 = u24Var.F() == 1;
                    linearInterpolator = linearInterpolator;
                    break;
                case 6:
                    pointFB5 = a34.b(u24Var, f);
                    linearInterpolator = linearInterpolator;
                    break;
                case 7:
                    pointFB6 = a34.b(u24Var, f);
                    linearInterpolator = linearInterpolator;
                    break;
                default:
                    u24Var.U();
                    linearInterpolator = linearInterpolator;
                    break;
            }
        }
        Interpolator interpolatorA4 = linearInterpolator;
        boolean z7 = z4;
        Object obj5 = objN3;
        PointF pointF9 = pointF4;
        u24Var.r();
        if (z7) {
            obj2 = obj5;
        } else {
            if (pointFB7 == null || pointFB8 == null) {
                if (pointF3 != null && pointF9 != null && pointF5 != null && pointF2 != null) {
                    interpolatorA2 = a(pointF3, pointF5);
                    interpolatorA3 = a(pointF9, pointF2);
                    obj2 = objN4;
                    interpolatorA4 = null;
                }
                if (interpolatorA2 != null || interpolatorA3 == null) {
                    l44Var = new l44(ji4Var, obj5, obj2, interpolatorA4, fE2, (Float) null);
                } else {
                    l44Var = new l44(ji4Var, obj5, obj2, interpolatorA2, interpolatorA3, fE2);
                }
                l44Var.o = pointFB5;
                l44Var.p = pointFB6;
                return l44Var;
            }
            interpolatorA4 = a(pointFB7, pointFB8);
            obj2 = objN4;
        }
        interpolatorA2 = null;
        interpolatorA3 = null;
        if (interpolatorA2 != null) {
            l44Var = new l44(ji4Var, obj5, obj2, interpolatorA4, fE2, (Float) null);
        } else {
            l44Var = new l44(ji4Var, obj5, obj2, interpolatorA4, fE2, (Float) null);
        }
        l44Var.o = pointFB5;
        l44Var.p = pointFB6;
        return l44Var;
    }
}
