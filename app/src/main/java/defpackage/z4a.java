package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import android.util.DisplayMetrics;
import java.util.Arrays;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z4a {
    public static final void a(boolean z, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-361453782);
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Object objA = ef4.a(ra3Var);
            if (objA == null) {
                ra3Var.a0(535274673);
                objA = ff4.a(ra3Var);
            } else {
                ra3Var.a0(535271790);
            }
            ra3Var.p(false);
            if (objA == null) {
                ev2.r("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zF = ra3Var.f(objA);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                h15 h15Var = objA instanceof h15 ? (h15) objA : null;
                gh5 gh5VarA = h15Var != null ? h15Var.a() : null;
                fb5 fb5Var = objA instanceof fb5 ? (fb5) objA : null;
                objO = new hy(gh5VarA, fb5Var != null ? fb5Var.b() : null);
                ra3Var.k0(objO);
            }
            Object obj2 = (hy) objO;
            long j = ra3Var.T;
            boolean zF2 = ra3Var.f(obj2) | ra3Var.e(j);
            Object objO2 = ra3Var.O();
            Object obj3 = objO2;
            if (zF2 || objO2 == obj) {
                zj1 zj1Var = new zj1(new iy(j, objA));
                zj1Var.c = new gg1(2);
                ra3Var.k0(zj1Var);
                obj3 = zj1Var;
            }
            Object obj4 = (zj1) obj3;
            ra3Var.a0(-585307852);
            boolean zH = ra3Var.h(obj4) | ((i2 & 112) == 32);
            Object objO3 = ra3Var.O();
            int i4 = 12;
            if (zH || objO3 == obj) {
                objO3 = new p3(i4, obj4, x83Var);
                ra3Var.k0(objO3);
            }
            f79.g((x83) objO3, ra3Var);
            int i5 = i2;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i6 = i5 & 14;
            boolean zH2 = ra3Var.h(obj4) | (i6 == 4);
            Object objO4 = ra3Var.O();
            if (zH2 || objO4 == obj) {
                objO4 = new jy(obj4, z, i3);
                ra3Var.k0(objO4);
            }
            aaa.b(boolValueOf, obj4, null, (z83) objO4, ra3Var, i6);
            boolean zH3 = ra3Var.h(obj2) | ra3Var.h(obj4);
            Object objO5 = ra3Var.O();
            if (zH3 || objO5 == obj) {
                objO5 = new n(i4, obj2, obj4);
                ra3Var.k0(objO5);
            }
            f79.b(obj2, obj4, (z83) objO5, ra3Var);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ky(z, x83Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x012f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0133  */
    /* JADX WARN: Code duplicated, block: B:66:0x013b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0144  */
    /* JADX WARN: Code duplicated, block: B:69:0x0147  */
    /* JADX WARN: Code duplicated, block: B:70:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0158  */
    /* JADX WARN: Code duplicated, block: B:76:0x0179  */
    /* JADX WARN: Code duplicated, block: B:79:0x0189  */
    /* JADX WARN: Code duplicated, block: B:83:0x019c  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b7  */
    public static ye b(int i, int i2, int i3) {
        ColorSpace rgb;
        String str;
        float[] fArrA;
        ColorSpace.Rgb.TransferParameters transferParameters;
        float[] fArr;
        final int i4;
        ColorSpace.Rgb rgb2;
        ColorSpace colorSpace;
        ColorSpace colorSpace2;
        ColorSpace colorSpace3;
        d76 d76Var = kg1.e;
        g2a.d(i3);
        Bitmap.Config configD = g2a.d(i3);
        if (oz3.d(d76Var, d76Var)) {
            rgb = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (oz3.d(d76Var, kg1.q)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (oz3.d(d76Var, kg1.r)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (oz3.d(d76Var, kg1.o)) {
            rgb = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (oz3.d(d76Var, kg1.j)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (oz3.d(d76Var, kg1.i)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (oz3.d(d76Var, kg1.t)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (oz3.d(d76Var, kg1.s)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (oz3.d(d76Var, kg1.k)) {
            rgb = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (oz3.d(d76Var, kg1.l)) {
            rgb = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (oz3.d(d76Var, kg1.g)) {
            rgb = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (oz3.d(d76Var, kg1.h)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (oz3.d(d76Var, kg1.f)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (oz3.d(d76Var, kg1.m)) {
            rgb = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (oz3.d(d76Var, kg1.p)) {
            rgb = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!oz3.d(d76Var, kg1.n)) {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 34) {
                    if (oz3.d(d76Var, kg1.v)) {
                        colorSpace3 = ColorSpace.get(ColorSpace.Named.BT2020_HLG);
                    } else {
                        colorSpace3 = oz3.d(d76Var, kg1.w) ? ColorSpace.get(ColorSpace.Named.BT2020_PQ) : null;
                    }
                    if (colorSpace3 != null) {
                        colorSpace = colorSpace3;
                    } else if (i5 < 36) {
                        if (oz3.d(d76Var, kg1.x)) {
                            colorSpace2 = ColorSpace.get(ColorSpace.Named.OK_LAB);
                        } else {
                            colorSpace2 = null;
                        }
                        if (colorSpace2 != null) {
                            colorSpace = colorSpace2;
                        } else if (d76Var != null) {
                            str = d76Var.a;
                            fArrA = d76Var.d.a();
                            nh7 nh7Var = d76Var.g;
                            if (nh7Var != null) {
                            }
                            fArr = d76Var.i;
                            i4 = 0;
                            if (transferParameters != null) {
                                rgb2 = new ColorSpace.Rgb(str, d76Var.h, fArrA, transferParameters);
                                if (!Float.isNaN(fArr[0])) {
                                    rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                                }
                            } else {
                                float[] fArr2 = d76Var.h;
                                final c76 c76Var = d76Var.l;
                                DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: jg1
                                    @Override // java.util.function.DoubleUnaryOperator
                                    public final double applyAsDouble(double d) {
                                        int i6 = i4;
                                        z83 z83Var = c76Var;
                                        switch (i6) {
                                            case 0:
                                                break;
                                        }
                                        return ((Number) z83Var.n(Double.valueOf(d))).doubleValue();
                                    }
                                };
                                final c76 c76Var2 = d76Var.o;
                                final int i6 = 1;
                                rgb2 = new ColorSpace.Rgb(str, fArr2, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: jg1
                                    @Override // java.util.function.DoubleUnaryOperator
                                    public final double applyAsDouble(double d) {
                                        int i7 = i6;
                                        z83 z83Var = c76Var2;
                                        switch (i7) {
                                            case 0:
                                                break;
                                        }
                                        return ((Number) z83Var.n(Double.valueOf(d))).doubleValue();
                                    }
                                }, d76Var.e, d76Var.f);
                            }
                            colorSpace = rgb2;
                        } else {
                            rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                        }
                    } else if (d76Var != null) {
                        str = d76Var.a;
                        fArrA = d76Var.d.a();
                        nh7 nh7Var2 = d76Var.g;
                        if (nh7Var2 != null) {
                        }
                        fArr = d76Var.i;
                        i4 = 0;
                        if (transferParameters != null) {
                            rgb2 = new ColorSpace.Rgb(str, d76Var.h, fArrA, transferParameters);
                            if (!Float.isNaN(fArr[0])) {
                                rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                            }
                        } else {
                            float[] fArr3 = d76Var.h;
                            final z83 c76Var3 = d76Var.l;
                            DoubleUnaryOperator doubleUnaryOperator2 = new DoubleUnaryOperator() { // from class: jg1
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    int i7 = i4;
                                    z83 z83Var = c76Var3;
                                    switch (i7) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) z83Var.n(Double.valueOf(d))).doubleValue();
                                }
                            };
                            final z83 c76Var4 = d76Var.o;
                            final int i7 = 1;
                            rgb2 = new ColorSpace.Rgb(str, fArr3, fArrA, doubleUnaryOperator2, new DoubleUnaryOperator() { // from class: jg1
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    int i8 = i7;
                                    z83 z83Var = c76Var4;
                                    switch (i8) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) z83Var.n(Double.valueOf(d))).doubleValue();
                                }
                            }, d76Var.e, d76Var.f);
                        }
                        colorSpace = rgb2;
                    } else {
                        rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                } else if (i5 < 36) {
                    if (oz3.d(d76Var, kg1.x)) {
                        colorSpace2 = ColorSpace.get(ColorSpace.Named.OK_LAB);
                    } else {
                        colorSpace2 = null;
                    }
                    if (colorSpace2 != null) {
                        colorSpace = colorSpace2;
                    } else if (d76Var != null) {
                        str = d76Var.a;
                        fArrA = d76Var.d.a();
                        nh7 nh7Var3 = d76Var.g;
                        if (nh7Var3 != null) {
                        }
                        fArr = d76Var.i;
                        i4 = 0;
                        if (transferParameters != null) {
                            rgb2 = new ColorSpace.Rgb(str, d76Var.h, fArrA, transferParameters);
                            if (!Float.isNaN(fArr[0])) {
                                rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                            }
                        } else {
                            float[] fArr4 = d76Var.h;
                            final z83 c76Var5 = d76Var.l;
                            DoubleUnaryOperator doubleUnaryOperator3 = new DoubleUnaryOperator() { // from class: jg1
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    int i8 = i4;
                                    z83 z83Var = c76Var5;
                                    switch (i8) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) z83Var.n(Double.valueOf(d))).doubleValue();
                                }
                            };
                            final z83 c76Var6 = d76Var.o;
                            final int i8 = 1;
                            rgb2 = new ColorSpace.Rgb(str, fArr4, fArrA, doubleUnaryOperator3, new DoubleUnaryOperator() { // from class: jg1
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    int i9 = i8;
                                    z83 z83Var = c76Var6;
                                    switch (i9) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) z83Var.n(Double.valueOf(d))).doubleValue();
                                }
                            }, d76Var.e, d76Var.f);
                        }
                        colorSpace = rgb2;
                    } else {
                        rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                } else if (d76Var != null) {
                    str = d76Var.a;
                    fArrA = d76Var.d.a();
                    nh7 nh7Var4 = d76Var.g;
                    transferParameters = nh7Var4 != null ? new ColorSpace.Rgb.TransferParameters(nh7Var4.b, nh7Var4.c, nh7Var4.d, nh7Var4.e, nh7Var4.f, nh7Var4.g, nh7Var4.a) : null;
                    fArr = d76Var.i;
                    i4 = 0;
                    if (transferParameters != null) {
                        rgb2 = new ColorSpace.Rgb(str, d76Var.h, fArrA, transferParameters);
                        if (!Float.isNaN(fArr[0]) && !Arrays.equals(rgb2.getTransform(), fArr)) {
                            rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                        }
                    } else {
                        float[] fArr5 = d76Var.h;
                        final z83 c76Var7 = d76Var.l;
                        DoubleUnaryOperator doubleUnaryOperator4 = new DoubleUnaryOperator() { // from class: jg1
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d) {
                                int i9 = i4;
                                z83 z83Var = c76Var7;
                                switch (i9) {
                                    case 0:
                                        break;
                                }
                                return ((Number) z83Var.n(Double.valueOf(d))).doubleValue();
                            }
                        };
                        final z83 c76Var8 = d76Var.o;
                        final int i9 = 1;
                        rgb2 = new ColorSpace.Rgb(str, fArr5, fArrA, doubleUnaryOperator4, new DoubleUnaryOperator() { // from class: jg1
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d) {
                                int i10 = i9;
                                z83 z83Var = c76Var8;
                                switch (i10) {
                                    case 0:
                                        break;
                                }
                                return ((Number) z83Var.n(Double.valueOf(d))).doubleValue();
                            }
                        }, d76Var.e, d76Var.f);
                    }
                    colorSpace = rgb2;
                } else {
                    rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                }
                return new ye(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configD, true, colorSpace));
            }
            rgb = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        colorSpace = rgb;
        return new ye(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configD, true, colorSpace));
    }

    public static final int c(long[] jArr, long j) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }
}
