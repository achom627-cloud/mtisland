package defpackage;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mi4 {
    public static final ds1 a = ds1.R("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final ds1 b = ds1.R("id", "layers", "w", "h", "p", "u");
    public static final ds1 c = ds1.R("list");
    public static final ds1 d = ds1.R("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0045. Please report as an issue. */
    public static ji4 a(z24 z24Var) {
        float f;
        ji4 ji4Var;
        int i;
        float f2;
        ji4 ji4Var2;
        int i2;
        float f3;
        float f4;
        float fB = pq7.b();
        wg4 wg4Var = new wg4((Object) null);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        hy6 hy6Var = new hy6(0);
        ji4 ji4Var3 = new ji4();
        z24Var.h();
        int iE = 0;
        int iE2 = 0;
        float fE = 0.0f;
        float fE2 = 0.0f;
        float fE3 = 0.0f;
        while (z24Var.y()) {
            switch (z24Var.R(a)) {
                case 0:
                    iE = (int) z24Var.E();
                    ji4Var3 = ji4Var3;
                    break;
                case 1:
                    iE2 = (int) z24Var.E();
                    ji4Var3 = ji4Var3;
                    break;
                case 2:
                    fE2 = (float) z24Var.E();
                    ji4Var3 = ji4Var3;
                    break;
                case 3:
                    fE = ((float) z24Var.E()) - 0.01f;
                    ji4Var3 = ji4Var3;
                    fB = fB;
                    break;
                case 4:
                    fE3 = (float) z24Var.E();
                    ji4Var3 = ji4Var3;
                    fB = fB;
                    break;
                case 5:
                    f = fB;
                    ji4Var = ji4Var3;
                    i = iE2;
                    f2 = fE2;
                    String[] strArrSplit = z24Var.G().split("\\.");
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    int i4 = Integer.parseInt(strArrSplit[1]);
                    int i5 = Integer.parseInt(strArrSplit[2]);
                    if (i3 < 4 || (i3 <= 4 && (i4 < 4 || (i4 <= 4 && i5 < 0)))) {
                        ji4Var.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    ji4Var3 = ji4Var;
                    iE2 = i;
                    fB = f;
                    fE2 = f2;
                    break;
                case 6:
                    f = fB;
                    ji4 ji4Var4 = ji4Var3;
                    i = iE2;
                    f2 = fE2;
                    z24Var.g();
                    int i6 = 0;
                    while (z24Var.y()) {
                        ji4 ji4Var5 = ji4Var4;
                        w54 w54VarA = y54.a(z24Var, ji4Var5);
                        if (w54VarA.e == 3) {
                            i6++;
                        }
                        arrayList.add(w54VarA);
                        wg4Var.e(w54VarA.d, w54VarA);
                        if (i6 > 4) {
                            dg4.a("You have " + i6 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        ji4Var4 = ji4Var5;
                    }
                    ji4Var = ji4Var4;
                    z24Var.m();
                    ji4Var3 = ji4Var;
                    iE2 = i;
                    fB = f;
                    fE2 = f2;
                    break;
                case 7:
                    f = fB;
                    i = iE2;
                    f2 = fE2;
                    z24Var.g();
                    while (z24Var.y()) {
                        ArrayList arrayList3 = new ArrayList();
                        wg4 wg4Var2 = new wg4((Object) null);
                        z24Var.h();
                        String strG = null;
                        String strG2 = null;
                        String strG3 = null;
                        int iF = 0;
                        int iF2 = 0;
                        while (z24Var.y()) {
                            int iR = z24Var.R(b);
                            if (iR != 0) {
                                if (iR == 1) {
                                    z24Var.g();
                                    while (z24Var.y()) {
                                        w54 w54VarA2 = y54.a(z24Var, ji4Var3);
                                        wg4Var2.e(w54VarA2.d, w54VarA2);
                                        arrayList3.add(w54VarA2);
                                        ji4Var3 = ji4Var3;
                                    }
                                    ji4Var2 = ji4Var3;
                                    z24Var.m();
                                } else if (iR == 2) {
                                    iF = z24Var.F();
                                } else if (iR == 3) {
                                    iF2 = z24Var.F();
                                } else if (iR == 4) {
                                    strG2 = z24Var.G();
                                } else if (iR != 5) {
                                    z24Var.T();
                                    z24Var.U();
                                    ji4Var2 = ji4Var3;
                                } else {
                                    strG3 = z24Var.G();
                                }
                                ji4Var3 = ji4Var2;
                            } else {
                                strG = z24Var.G();
                            }
                        }
                        ji4 ji4Var6 = ji4Var3;
                        z24Var.r();
                        if (strG2 != null) {
                            map2.put(strG, new yi4(iF, iF2, strG, strG2, strG3));
                        } else {
                            map.put(strG, arrayList3);
                        }
                        ji4Var3 = ji4Var6;
                    }
                    z24Var.m();
                    ji4Var = ji4Var3;
                    ji4Var3 = ji4Var;
                    iE2 = i;
                    fB = f;
                    fE2 = f2;
                    break;
                case 8:
                    f = fB;
                    int i7 = iE2;
                    float f5 = fE2;
                    z24Var.h();
                    while (z24Var.y()) {
                        if (z24Var.R(c) != 0) {
                            z24Var.T();
                            z24Var.U();
                        } else {
                            z24Var.g();
                            while (z24Var.y()) {
                                ds1 ds1Var = t53.a;
                                z24Var.h();
                                String strG4 = null;
                                String strG5 = null;
                                String strG6 = null;
                                while (z24Var.y()) {
                                    i7 = i7;
                                    int iR2 = z24Var.R(t53.a);
                                    if (iR2 != 0) {
                                        float f6 = f5;
                                        if (iR2 == 1) {
                                            strG5 = z24Var.G();
                                        } else if (iR2 == 2) {
                                            strG6 = z24Var.G();
                                        } else if (iR2 != 3) {
                                            z24Var.T();
                                            z24Var.U();
                                        } else {
                                            z24Var.E();
                                        }
                                        f5 = f6;
                                    } else {
                                        strG4 = z24Var.G();
                                    }
                                }
                                z24Var.r();
                                map3.put(strG5, new j53(strG4, strG5, strG6));
                                i7 = i7;
                            }
                            z24Var.m();
                        }
                    }
                    i = i7;
                    f2 = f5;
                    z24Var.r();
                    ji4Var = ji4Var3;
                    ji4Var3 = ji4Var;
                    iE2 = i;
                    fB = f;
                    fE2 = f2;
                    break;
                case 9:
                    f = fB;
                    i2 = iE2;
                    f3 = fE2;
                    z24Var.g();
                    while (z24Var.y()) {
                        ds1 ds1Var2 = l53.a;
                        ArrayList arrayList4 = new ArrayList();
                        z24Var.h();
                        double dE = 0.0d;
                        char cCharAt = 0;
                        String strG7 = null;
                        String strG8 = null;
                        while (z24Var.y()) {
                            int iR3 = z24Var.R(l53.a);
                            if (iR3 == 0) {
                                cCharAt = z24Var.G().charAt(0);
                            } else if (iR3 == 1) {
                                z24Var.E();
                            } else if (iR3 == 2) {
                                dE = z24Var.E();
                            } else if (iR3 == 3) {
                                strG7 = z24Var.G();
                            } else if (iR3 == 4) {
                                strG8 = z24Var.G();
                            } else if (iR3 != 5) {
                                z24Var.T();
                                z24Var.U();
                            } else {
                                z24Var.h();
                                while (z24Var.y()) {
                                    if (z24Var.R(l53.b) != 0) {
                                        z24Var.T();
                                        z24Var.U();
                                    } else {
                                        z24Var.g();
                                        while (z24Var.y()) {
                                            arrayList4.add((ap6) mo1.a(z24Var, ji4Var3));
                                        }
                                        z24Var.m();
                                    }
                                }
                                z24Var.r();
                            }
                        }
                        z24Var.r();
                        k53 k53Var = new k53(arrayList4, cCharAt, dE, strG7, strG8);
                        hy6Var.d(k53Var.hashCode(), k53Var);
                    }
                    z24Var.m();
                    i = i2;
                    f2 = f3;
                    ji4Var = ji4Var3;
                    ji4Var3 = ji4Var;
                    iE2 = i;
                    fB = f;
                    fE2 = f2;
                    break;
                case 10:
                    z24Var.g();
                    while (z24Var.y()) {
                        z24Var.h();
                        String strG9 = null;
                        float fE4 = 0.0f;
                        while (z24Var.y()) {
                            int iR4 = z24Var.R(d);
                            if (iR4 != 0) {
                                f4 = fB;
                                if (iR4 == 1) {
                                    fE2 = fE2;
                                    fE4 = (float) z24Var.E();
                                    iE2 = iE2;
                                } else if (iR4 != 2) {
                                    z24Var.T();
                                    z24Var.U();
                                } else {
                                    z24Var.E();
                                }
                            } else {
                                f4 = fB;
                                strG9 = z24Var.G();
                            }
                            fB = f4;
                        }
                        z24Var.r();
                        arrayList2.add(new yl4(strG9, fE4));
                        iE2 = iE2;
                        fE2 = fE2;
                        fB = fB;
                    }
                    f = fB;
                    i2 = iE2;
                    f3 = fE2;
                    z24Var.m();
                    i = i2;
                    f2 = f3;
                    ji4Var = ji4Var3;
                    ji4Var3 = ji4Var;
                    iE2 = i;
                    fB = f;
                    fE2 = f2;
                    break;
                default:
                    z24Var.T();
                    z24Var.U();
                    f = fB;
                    ji4Var = ji4Var3;
                    i = iE2;
                    f2 = fE2;
                    ji4Var3 = ji4Var;
                    iE2 = i;
                    fB = f;
                    fE2 = f2;
                    break;
            }
        }
        float f7 = fB;
        ji4 ji4Var7 = ji4Var3;
        Rect rect = new Rect(0, 0, (int) (iE * f7), (int) (iE2 * f7));
        float fB2 = pq7.b();
        ji4Var7.k = rect;
        ji4Var7.l = fE2;
        ji4Var7.m = fE;
        ji4Var7.n = fE3;
        ji4Var7.j = arrayList;
        ji4Var7.i = wg4Var;
        ji4Var7.c = map;
        ji4Var7.d = map2;
        ji4Var7.e = fB2;
        ji4Var7.h = hy6Var;
        ji4Var7.f = map3;
        ji4Var7.g = arrayList2;
        return ji4Var7;
    }
}
