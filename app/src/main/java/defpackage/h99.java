package defpackage;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h99 {
    public static final int[] a = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    public static final int[] b = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
    public static final int[] c = {3, 6};
    public static final int[] d = {1, 2, 4, 5, 7, 8};

    public static final long a(int i, int i2, gt6 gt6Var, kb6 kb6Var, gt6 gt6Var2) {
        int i3;
        int i4;
        if (!oz3.d(gt6Var, gt6.c)) {
            i = i(gt6Var.a, kb6Var);
            i2 = i(gt6Var.b, kb6Var);
        }
        he2 he2Var = gt6Var2.a;
        he2 he2Var2 = gt6Var2.b;
        if ((he2Var instanceof fe2) && i != Integer.MIN_VALUE && i != Integer.MAX_VALUE && i > (i4 = ((fe2) he2Var).a)) {
            i = i4;
        }
        if ((he2Var2 instanceof fe2) && i2 != Integer.MIN_VALUE && i2 != Integer.MAX_VALUE && i2 > (i3 = ((fe2) he2Var2).a)) {
            i2 = i3;
        }
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    public static final double b(int i, int i2, int i3, int i4, kb6 kb6Var, gt6 gt6Var) {
        double dMax;
        double d2 = i;
        double d3 = ((double) i3) / d2;
        double d4 = i2;
        double d5 = ((double) i4) / d4;
        int iOrdinal = kb6Var.ordinal();
        if (iOrdinal == 0) {
            dMax = Math.max(d3, d5);
        } else {
            if (iOrdinal != 1) {
                ev2.m();
                return 0.0d;
            }
            dMax = Math.min(d3, d5);
        }
        he2 he2Var = gt6Var.a;
        if (he2Var instanceof fe2) {
            double d6 = ((double) ((fe2) he2Var).a) / d2;
            if (dMax > d6) {
                dMax = d6;
            }
        }
        he2 he2Var2 = gt6Var.b;
        if (he2Var2 instanceof fe2) {
            double d7 = ((double) ((fe2) he2Var2).a) / d4;
            if (dMax > d7) {
                return d7;
            }
        }
        return dMax;
    }

    public static final void c(zf zfVar, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean z, boolean z2) {
        double d9;
        double d10;
        double d11 = d6;
        double d12 = (d8 / 180.0d) * 3.141592653589793d;
        double dCos = Math.cos(d12);
        double dSin = Math.sin(d12);
        double d13 = ((d3 * dSin) + (d2 * dCos)) / d11;
        double d14 = ((d3 * dCos) + ((-d2) * dSin)) / d7;
        double d15 = ((d5 * dSin) + (d4 * dCos)) / d11;
        double d16 = ((d5 * dCos) + ((-d4) * dSin)) / d7;
        double d17 = d13 - d15;
        double d18 = d14 - d16;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d14 + d16) / 2.0d;
        double d21 = (d18 * d18) + (d17 * d17);
        if (d21 == 0.0d) {
            return;
        }
        double d22 = (1.0d / d21) - 0.25d;
        if (d22 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d21) / 1.99999d);
            c(zfVar, d2, d3, d4, d5, d11 * dSqrt, d7 * dSqrt, d8, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d22);
        double d23 = d17 * dSqrt2;
        double d24 = dSqrt2 * d18;
        if (z == z2) {
            d9 = d19 - d24;
            d10 = d20 + d23;
        } else {
            d9 = d19 + d24;
            d10 = d20 - d23;
        }
        double dAtan2 = Math.atan2(d14 - d10, d13 - d9);
        double dAtan3 = Math.atan2(d16 - d10, d15 - d9) - dAtan2;
        if (z2 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d25 = d9 * d11;
        double d26 = d10 * d7;
        double d27 = (d25 * dCos) - (d26 * dSin);
        double d28 = (d26 * dCos) + (d25 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(d12);
        double dSin2 = Math.sin(d12);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d29 = -d11;
        double d30 = d29 * dCos2;
        double d31 = d7 * dSin2;
        double d32 = (d30 * dSin3) - (d31 * dCos3);
        double d33 = d29 * dSin2;
        double d34 = d7 * dCos2;
        double d35 = (dCos3 * d34) + (dSin3 * d33);
        double d36 = dAtan3 / ((double) iCeil);
        double d37 = dAtan2;
        double d38 = d32;
        int i = 0;
        double d39 = d35;
        double d40 = d3;
        while (i < iCeil) {
            double d41 = d37 + d36;
            double dSin4 = Math.sin(d41);
            double dCos4 = Math.cos(d41);
            int i2 = iCeil;
            double d42 = (((d11 * dCos2) * dCos4) + d27) - (d31 * dSin4);
            double d43 = (d34 * dSin4) + (d11 * dSin2 * dCos4) + d28;
            double d44 = (d30 * dSin4) - (d31 * dCos4);
            double d45 = (dCos4 * d34) + (dSin4 * d33);
            double d46 = d41 - d37;
            double dTan = Math.tan(d46 / 2.0d);
            double dSqrt3 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d46)) / 3.0d;
            zfVar.f((float) ((d38 * dSqrt3) + d2), (float) ((d39 * dSqrt3) + d40), (float) (d42 - (dSqrt3 * d44)), (float) (d43 - (dSqrt3 * d45)), (float) d42, (float) d43);
            d36 = d36;
            d2 = d42;
            i++;
            d33 = d33;
            dSin2 = dSin2;
            d27 = d27;
            d37 = d41;
            d39 = d45;
            d38 = d44;
            iCeil = i2;
            d40 = d43;
            d11 = d6;
        }
    }

    public static final void d(StringBuilder sb, StringBuilder sb2, int i) {
        if (i < 10) {
            sb.append('0');
        }
        sb2.append(i);
    }

    public static final ze3 e(String str, String str2, int i, z83 z83Var) {
        char cCharAt = str.charAt(i);
        if (((Boolean) z83Var.n(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return f(str, "Expected " + str2 + ", but got '" + cCharAt + "' at position " + i);
    }

    public static final ze3 f(String str, String str2) {
        StringBuilder sbM = uq1.m(str2, " when parsing an Instant from \"");
        sbM.append(j(str, 64));
        sbM.append('\"');
        return new ze3(1, sbM.toString(), str);
    }

    public static final int g(String str, int i) {
        return (str.charAt(i + 1) - '0') + ((str.charAt(i) - '0') * 10);
    }

    public static final void h(List list, zf zfVar) {
        Path path;
        zj5 zj5Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        List list2 = list;
        zf zfVar2 = zfVar;
        Path path2 = zfVar2.a;
        Path path3 = zfVar2.a;
        Path.FillType fillType = path2.getFillType();
        Path.FillType fillType2 = Path.FillType.EVEN_ODD;
        boolean z = fillType == fillType2;
        zfVar2.l();
        if (!z) {
            fillType2 = Path.FillType.WINDING;
        }
        path3.setFillType(fillType2);
        zj5 zj5Var2 = list2.isEmpty() ? hj5.c : (zj5) list2.get(0);
        int size = list2.size();
        float f10 = 0.0f;
        int i = 0;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        while (i < size) {
            zj5 zj5Var3 = (zj5) list2.get(i);
            if (zj5Var3 instanceof hj5) {
                zfVar2.e();
                path = path3;
                size = size;
                f10 = f10;
                i = i;
                zj5Var = zj5Var3;
                f11 = f15;
                f13 = f11;
                f12 = f16;
                f14 = f12;
            } else {
                if (zj5Var3 instanceof tj5) {
                    tj5 tj5Var = (tj5) zj5Var3;
                    float f17 = tj5Var.c;
                    f13 += f17;
                    float f18 = tj5Var.d;
                    f14 += f18;
                    path3.rMoveTo(f17, f18);
                    path = path3;
                    f15 = f13;
                    f16 = f14;
                } else if (zj5Var3 instanceof lj5) {
                    lj5 lj5Var = (lj5) zj5Var3;
                    float f19 = lj5Var.c;
                    float f20 = lj5Var.d;
                    zfVar2.i(f19, f20);
                    f14 = f20;
                    f16 = f14;
                    path = path3;
                    f13 = f19;
                    f15 = f13;
                } else {
                    if (zj5Var3 instanceof sj5) {
                        sj5 sj5Var = (sj5) zj5Var3;
                        float f21 = sj5Var.d;
                        float f22 = sj5Var.c;
                        path3.rLineTo(f22, f21);
                        f13 += f22;
                        f14 += f21;
                    } else if (zj5Var3 instanceof kj5) {
                        kj5 kj5Var = (kj5) zj5Var3;
                        float f23 = kj5Var.d;
                        float f24 = kj5Var.c;
                        zfVar2.h(f24, f23);
                        f13 = f24;
                        path = path3;
                        f14 = f23;
                    } else if (zj5Var3 instanceof rj5) {
                        float f25 = ((rj5) zj5Var3).c;
                        path3.rLineTo(f25, f10);
                        f13 += f25;
                    } else if (zj5Var3 instanceof jj5) {
                        float f26 = ((jj5) zj5Var3).c;
                        zfVar2.h(f26, f14);
                        f13 = f26;
                    } else if (zj5Var3 instanceof xj5) {
                        float f27 = ((xj5) zj5Var3).c;
                        path3.rLineTo(f10, f27);
                        f14 += f27;
                    } else if (zj5Var3 instanceof yj5) {
                        float f28 = ((yj5) zj5Var3).c;
                        zfVar2.h(f13, f28);
                        f14 = f28;
                    } else if (zj5Var3 instanceof qj5) {
                        qj5 qj5Var = (qj5) zj5Var3;
                        path3.rCubicTo(qj5Var.c, qj5Var.d, qj5Var.e, qj5Var.f, qj5Var.g, qj5Var.h);
                        Path path4 = path3;
                        float f29 = qj5Var.e + f13;
                        float f30 = qj5Var.f + f14;
                        f13 += qj5Var.g;
                        f14 += qj5Var.h;
                        f12 = f30;
                        path = path4;
                        size = size;
                        f10 = f10;
                        i = i;
                        zj5Var = zj5Var3;
                        f11 = f29;
                    } else {
                        Path path5 = path3;
                        if (zj5Var3 instanceof ij5) {
                            ij5 ij5Var = (ij5) zj5Var3;
                            zfVar2.f(ij5Var.c, ij5Var.d, ij5Var.e, ij5Var.f, ij5Var.g, ij5Var.h);
                            f4 = ij5Var.e;
                            f5 = ij5Var.f;
                            f6 = ij5Var.g;
                            f7 = ij5Var.h;
                        } else {
                            if (zj5Var3 instanceof vj5) {
                                if (zj5Var2.a) {
                                    f8 = f13 - f11;
                                    f9 = f14 - f12;
                                } else {
                                    f8 = f10;
                                    f9 = f8;
                                }
                                vj5 vj5Var = (vj5) zj5Var3;
                                path5.rCubicTo(f8, f9, vj5Var.c, vj5Var.d, vj5Var.e, vj5Var.f);
                                path5 = path5;
                                float f31 = vj5Var.c + f13;
                                float f32 = vj5Var.d + f14;
                                f13 += vj5Var.e;
                                f14 += vj5Var.f;
                                f11 = f31;
                                f12 = f32;
                            } else if (zj5Var3 instanceof nj5) {
                                if (zj5Var2.a) {
                                    f13 = (f13 * 2.0f) - f11;
                                    f14 = (2.0f * f14) - f12;
                                }
                                nj5 nj5Var = (nj5) zj5Var3;
                                zfVar.f(f13, f14, nj5Var.c, nj5Var.d, nj5Var.e, nj5Var.f);
                                f4 = nj5Var.c;
                                f5 = nj5Var.d;
                                f6 = nj5Var.e;
                                f7 = nj5Var.f;
                            } else {
                                if (zj5Var3 instanceof uj5) {
                                    uj5 uj5Var = (uj5) zj5Var3;
                                    float f33 = uj5Var.f;
                                    float f34 = uj5Var.e;
                                    float f35 = uj5Var.d;
                                    float f36 = uj5Var.c;
                                    path5.rQuadTo(f36, f35, f34, f33);
                                    f4 = f36 + f13;
                                    f3 = f35 + f14;
                                    f13 += f34;
                                    f14 += f33;
                                } else if (zj5Var3 instanceof mj5) {
                                    mj5 mj5Var = (mj5) zj5Var3;
                                    float f37 = mj5Var.f;
                                    float f38 = mj5Var.e;
                                    f3 = mj5Var.d;
                                    f4 = mj5Var.c;
                                    path5.quadTo(f4, f3, f38, f37);
                                    f14 = f37;
                                    f13 = f38;
                                } else if (zj5Var3 instanceof wj5) {
                                    if (zj5Var2.b) {
                                        f = f13 - f11;
                                        f2 = f14 - f12;
                                    } else {
                                        f = f10;
                                        f2 = f;
                                    }
                                    wj5 wj5Var = (wj5) zj5Var3;
                                    float f39 = wj5Var.d;
                                    float f40 = wj5Var.c;
                                    path5.rQuadTo(f, f2, f40, f39);
                                    float f41 = f + f13;
                                    float f42 = f2 + f14;
                                    f13 += f40;
                                    f14 += f39;
                                    f11 = f41;
                                    f12 = f42;
                                } else if (zj5Var3 instanceof oj5) {
                                    if (zj5Var2.b) {
                                        f13 = (f13 * 2.0f) - f11;
                                        f14 = (2.0f * f14) - f12;
                                    }
                                    oj5 oj5Var = (oj5) zj5Var3;
                                    float f43 = oj5Var.d;
                                    float f44 = oj5Var.c;
                                    path5.quadTo(f13, f14, f44, f43);
                                    path = path5;
                                    size = size;
                                    f10 = f10;
                                    i = i;
                                    f11 = f13;
                                    f12 = f14;
                                    zj5Var = zj5Var3;
                                    f13 = f44;
                                    f14 = f43;
                                } else if (zj5Var3 instanceof pj5) {
                                    pj5 pj5Var = (pj5) zj5Var3;
                                    float f45 = pj5Var.h + f13;
                                    float f46 = pj5Var.i + f14;
                                    size = size;
                                    i = i;
                                    path = path5;
                                    f10 = 0.0f;
                                    c(zfVar, f13, f14, f45, f46, pj5Var.c, pj5Var.d, pj5Var.e, pj5Var.f, pj5Var.g);
                                    f11 = f45;
                                    f13 = f11;
                                    f12 = f46;
                                    f14 = f12;
                                    zj5Var = zj5Var3;
                                } else {
                                    path = path5;
                                    size = size;
                                    f10 = f10;
                                    i = i;
                                    if (!(zj5Var3 instanceof gj5)) {
                                        ev2.m();
                                        return;
                                    }
                                    gj5 gj5Var = (gj5) zj5Var3;
                                    float f47 = gj5Var.i;
                                    float f48 = gj5Var.h;
                                    zj5Var = zj5Var3;
                                    c(zfVar, f13, f14, f48, f47, gj5Var.c, gj5Var.d, gj5Var.e, gj5Var.f, gj5Var.g);
                                    f12 = f47;
                                    f14 = f12;
                                    f11 = f48;
                                    f13 = f11;
                                }
                                f12 = f3;
                                path = path5;
                                size = size;
                                f10 = f10;
                                i = i;
                                zj5Var = zj5Var3;
                                f11 = f4;
                            }
                            path = path5;
                        }
                        f12 = f5;
                        f13 = f6;
                        f14 = f7;
                        path = path5;
                        size = size;
                        f10 = f10;
                        i = i;
                        zj5Var = zj5Var3;
                        f11 = f4;
                    }
                    path = path3;
                }
                zj5Var = zj5Var3;
            }
            i++;
            list2 = list;
            zfVar2 = zfVar;
            path3 = path;
            size = size;
            zj5Var2 = zj5Var;
            f10 = f10;
        }
    }

    public static int i(he2 he2Var, kb6 kb6Var) {
        if (he2Var instanceof fe2) {
            return ((fe2) he2Var).a;
        }
        int iOrdinal = kb6Var.ordinal();
        if (iOrdinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (iOrdinal == 1) {
            return Integer.MAX_VALUE;
        }
        ev2.m();
        return 0;
    }

    public static final String j(String str, int i) {
        if (str.length() <= i) {
            return str.toString();
        }
        return str.subSequence(0, i).toString() + "...";
    }

    public static String k(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b2 : bArr) {
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                        } else {
                            sb.append((char) b2);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
