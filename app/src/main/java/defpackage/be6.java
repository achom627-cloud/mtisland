package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowManager;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class be6 {
    public final Context a;
    public final gr1 b;
    public final yc2 c;
    public final c82 d;
    public final b52 e;
    public final sy1 f;
    public final v22 g;
    public final tz6 h;
    public final g06 i;
    public final g06 j;
    public dz6 k;

    public be6(Context context, gr1 gr1Var, bm1 bm1Var, yc2 yc2Var, c82 c82Var, b52 b52Var, sy1 sy1Var, v22 v22Var) {
        this.a = context;
        this.b = gr1Var;
        this.c = yc2Var;
        this.d = c82Var;
        this.e = b52Var;
        this.f = sy1Var;
        this.g = v22Var;
        rp1 rp1Var = null;
        tz6 tz6VarA = ws9.a(null);
        this.h = tz6VarA;
        z81 z81VarT = pz9.t(tz6VarA, new r8(rp1Var, this, 7));
        k6a k6aVar = jq6.a;
        g06 g06VarS = pz9.s(z81VarT, gr1Var, k6aVar, null);
        this.i = g06VarS;
        this.j = pz9.s(pz9.g(g06VarS, tz6VarA, c82Var.c(), new vu0(4, 2, rp1Var)), gr1Var, k6aVar, null);
        pz9.p(new g23(bm1Var.W, new i7(this, rp1Var, 16), 3), gr1Var);
    }

    public static vd6 e(sd6 sd6Var, boolean z) {
        return new vd6(sd6Var.b, z, sd6Var.e, sd6Var.f, sd6Var.c, 0, 0, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, 134217696);
    }

    public final void a(vd6 vd6Var) {
        float f = this.a.getResources().getDisplayMetrics().ydpi;
        Float fValueOf = Float.valueOf(f);
        if (f <= 0.0f) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue();
            int i = vd6Var.i;
            float f2 = (i / fFloatValue) * 25.4f;
            if (i <= 0 || f2 >= 3.6f) {
                return;
            }
            vd6Var.o = 1.15f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:97:0x020d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x020e A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0096, code lost:
    
        if (r1 == r10) goto L97;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.sd6 r46, defpackage.sp1 r47) {
        /*
            Method dump skipped, instruction units count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be6.b(sd6, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:132:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:135:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:141:0x031c  */
    /* JADX WARN: Code duplicated, block: B:142:0x031f  */
    /* JADX WARN: Code duplicated, block: B:145:0x032c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0335  */
    /* JADX WARN: Code duplicated, block: B:151:0x033f  */
    /* JADX WARN: Code duplicated, block: B:155:0x0346  */
    /* JADX WARN: Code duplicated, block: B:158:0x034c  */
    /* JADX WARN: Code duplicated, block: B:159:0x0360 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x0362  */
    /* JADX WARN: Code duplicated, block: B:161:0x0388 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x038a  */
    /* JADX WARN: Code duplicated, block: B:163:0x039e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0171 A[Catch: all -> 0x0145, TryCatch #2 {all -> 0x0145, blocks: (B:62:0x010f, B:64:0x0113, B:67:0x0121, B:70:0x012e, B:72:0x013b, B:77:0x014f, B:79:0x0155, B:81:0x015b, B:83:0x0164, B:93:0x0182, B:95:0x01a7, B:97:0x01cd, B:100:0x01de, B:86:0x0171, B:88:0x0177), top: B:168:0x010f }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0177 A[Catch: all -> 0x0145, TRY_LEAVE, TryCatch #2 {all -> 0x0145, blocks: (B:62:0x010f, B:64:0x0113, B:67:0x0121, B:70:0x012e, B:72:0x013b, B:77:0x014f, B:79:0x0155, B:81:0x015b, B:83:0x0164, B:93:0x0182, B:95:0x01a7, B:97:0x01cd, B:100:0x01de, B:86:0x0171, B:88:0x0177), top: B:168:0x010f }] */
    /* JADX WARN: Code duplicated, block: B:90:0x017d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [int] */
    /* JADX WARN: Type inference failed for: r23v2 */
    public final vd6 c(sd6 sd6Var, boolean z) {
        Object g66Var;
        Object next;
        Object next2;
        kv5 kv5Var;
        boolean z2;
        float f;
        float f2;
        kv5 kv5Var2;
        vd6 vd6VarE;
        bx2 bx2Var;
        de6 de6Var;
        boolean z3;
        boolean z4;
        Object g66Var2;
        Throwable thA;
        RectF rectF;
        ?? r23;
        Display display;
        RectF rectF2;
        RectF rectF3;
        yc2 yc2Var = this.c;
        sc2 sc2VarA = yc2Var.a(sd6Var);
        qd6 qd6Var = qd6.U;
        if (sc2VarA == null || sd6Var.c != qd6Var) {
            sc2VarA = null;
        }
        Context context = yc2Var.a;
        f24 f24Var = uc2.a;
        AssetManager assets = context.getAssets();
        assets.getClass();
        String str = Build.MANUFACTURER;
        str.getClass();
        String str2 = Build.DEVICE;
        str2.getClass();
        try {
            InputStream inputStreamOpen = assets.open("v/31a7c2");
            try {
                inputStreamOpen.getClass();
                byte[] bArrD = c8a.d(inputStreamOpen);
                inputStreamOpen.close();
                byte[] bArrA = uc2.a(bArrD);
                f24 f24Var2 = uc2.a;
                String str3 = new String(bArrA, fa1.a);
                f24Var2.getClass();
                g66Var = (List) f24Var2.a(new ss(zp6.Companion.serializer(), 0), str3);
                if (g66Var instanceof g66) {
                    g66Var = kr2.U;
                }
                Iterator it = ((List) g66Var).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    zp6 zp6Var = (zp6) next;
                    if (y27.n(zp6Var.a, str, true) && y27.n(zp6Var.b, str2, true)) {
                        break;
                    }
                }
                zp6 zp6Var2 = (zp6) next;
                if (zp6Var2 == null) {
                    kv5Var = null;
                } else {
                    int i = sd6Var.c == qd6Var ? 0 : 1;
                    Iterator it2 = zp6Var2.d.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        kv5 kv5Var3 = (kv5) next2;
                        if (kv5Var3.a == sd6Var.e && kv5Var3.b == sd6Var.f && kv5Var3.c == i) {
                            break;
                        }
                    }
                    kv5Var = (kv5) next2;
                }
                if (kv5Var == null && sc2VarA == null) {
                    f = 3.0f;
                    f2 = 2.0f;
                    try {
                        DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
                        if (displayManager != null && (display = displayManager.getDisplay(0)) != null) {
                            Rect bounds = ((WindowManager) context.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
                            bounds.getClass();
                            try {
                                try {
                                    if (bounds.width() == sd6Var.e && bounds.height() == sd6Var.f) {
                                        DisplayCutout cutout = display.getCutout();
                                        if (cutout == null) {
                                            sc2VarA = sc2VarA;
                                            g66Var2 = null;
                                            z2 = true;
                                        } else {
                                            Rect boundingRectTop = cutout.getBoundingRectTop();
                                            boundingRectTop.getClass();
                                            Path cutoutPath = cutout.getCutoutPath();
                                            if (cutoutPath != null) {
                                                rectF2 = new RectF();
                                                cutoutPath.computeBounds(rectF2, true);
                                            } else {
                                                rectF2 = null;
                                            }
                                            if (rectF2 != null && !rectF2.isEmpty() && !boundingRectTop.isEmpty()) {
                                                float f3 = rectF2.top;
                                                int i2 = boundingRectTop.bottom;
                                                if (f3 <= i2 && rectF2.bottom <= i2 + 1) {
                                                    rectF3 = rectF2;
                                                } else if (boundingRectTop.isEmpty()) {
                                                    rectF3 = null;
                                                } else {
                                                    rectF3 = new RectF(boundingRectTop);
                                                }
                                            } else if (boundingRectTop.isEmpty()) {
                                                rectF3 = new RectF(boundingRectTop);
                                            } else {
                                                rectF3 = null;
                                            }
                                            if (rectF3 != null) {
                                                float fMax = Math.max(rectF3.width(), rectF3.height());
                                                if (fMax - Math.min(rectF3.width(), rectF3.height()) > 0.1f * fMax) {
                                                    Log.d("DevicePresets", "cutout: not square " + rectF3 + " (top=" + boundingRectTop + " path=" + rectF2 + ") — ignored");
                                                    sc2VarA = sc2VarA;
                                                    g66Var2 = null;
                                                    z2 = true;
                                                }
                                            }
                                            if (rectF3 != null) {
                                                int i3 = ln4.i(rectF3.left);
                                                int i4 = ln4.i(rectF3.top) - 1;
                                                if (i4 < 0) {
                                                    i4 = 0;
                                                }
                                                int i5 = ln4.i(rectF3.width());
                                                int i6 = i5 + 1;
                                                z2 = true;
                                                int i7 = ln4.i(rectF3.height()) + 1;
                                                int i8 = i3;
                                                try {
                                                    float f4 = ((rectF3.left + rectF3.right) / 2.0f) - (sd6Var.e / 2.0f);
                                                    if (Math.abs(f4) <= 3.0f) {
                                                        int i9 = sd6Var.e;
                                                        if ((i9 - i6) % 2 != 0) {
                                                            i6 = i5 + 2;
                                                        }
                                                        i8 = (i9 - i6) / 2;
                                                        Log.d("DevicePresets", "cutout: centered (offset " + f4 + " px)");
                                                    }
                                                    int i10 = i8;
                                                    g66Var2 = new RectF(i10, i4, i10 + i6, i4 + i7);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    g66Var2 = new g66(th);
                                                }
                                            } else {
                                                z2 = true;
                                                g66Var2 = null;
                                            }
                                            Log.d("DevicePresets", "cutout: top=" + boundingRectTop + " path=" + rectF2 + " -> " + rectF3 + " -> " + g66Var2);
                                        }
                                    } else {
                                        z2 = true;
                                        Log.d("DevicePresets", "cutout: screen " + bounds.width() + "x" + bounds.height() + " != profile " + sd6Var.e + "x" + sd6Var.f);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                z2 = true;
                            }
                            thA = j66.a(g66Var2);
                            if (thA != null) {
                                Log.w("DevicePresets", "cutout failed", thA);
                            }
                            if (g66Var2 instanceof g66) {
                                g66Var2 = null;
                            }
                            rectF = (RectF) g66Var2;
                            if (rectF == null) {
                                int i11 = sd6Var.e;
                                int i12 = sd6Var.f;
                                if (sd6Var.c == qd6Var) {
                                    r23 = 0;
                                } else {
                                    r23 = z2;
                                }
                                kv5Var2 = new kv5(i11, i12, r23, ln4.i(rectF.width()), ln4.i(rectF.height()), ln4.i(rectF.left), ln4.i(rectF.top), 0.0f);
                            }
                            vd6VarE = e(sd6Var, z);
                            if (sd6Var.e > xq7.i(this.a, 600)) {
                                bx2Var = bx2.V;
                            } else {
                                bx2Var = bx2.U;
                            }
                            vd6VarE.s = bx2Var;
                            vd6VarE.l = false;
                            de6Var = sd6Var.n;
                            if (de6Var == de6.U || sd6Var.c != qd6.V) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            vd6VarE.x = z3;
                            vd6VarE.j = 0.0f;
                            if (de6Var == de6.W && sd6Var.c == qd6Var) {
                                z4 = false;
                            } else {
                                z4 = z2;
                            }
                            vd6VarE.q = z4;
                            if (kv5Var != null) {
                                vd6VarE.h = kv5Var.d;
                                vd6VarE.i = kv5Var.e;
                                vd6VarE.f = kv5Var.f;
                                vd6VarE.g = kv5Var.g;
                                a(vd6VarE);
                            } else if (sc2VarA != null) {
                                sc2 sc2Var = sc2VarA;
                                vd6VarE.h = ln4.i(sc2Var.e);
                                vd6VarE.i = ln4.i(sc2Var.f);
                                vd6VarE.f = ln4.i(sc2Var.c);
                                vd6VarE.g = ln4.i(sc2Var.d);
                                a(vd6VarE);
                            } else if (kv5Var2 != null) {
                                vd6VarE.h = kv5Var2.d;
                                vd6VarE.i = kv5Var2.e;
                                vd6VarE.f = kv5Var2.f;
                                vd6VarE.g = kv5Var2.g;
                                a(vd6VarE);
                            } else {
                                int i13 = ln4.i((sd6Var.g * 2) / f);
                                vd6VarE.h = i13;
                                vd6VarE.i = i13;
                                vd6VarE.f = ln4.i((sd6Var.e - i13) / f2);
                                vd6VarE.g = ln4.i((sd6Var.g - i13) / f2);
                            }
                            return vd6VarE;
                        }
                        z2 = true;
                        g66Var2 = null;
                    } catch (Throwable th4) {
                        th = th4;
                        z2 = true;
                    }
                    thA = j66.a(g66Var2);
                    if (thA != null) {
                        Log.w("DevicePresets", "cutout failed", thA);
                    }
                    if (g66Var2 instanceof g66) {
                        g66Var2 = null;
                    }
                    rectF = (RectF) g66Var2;
                    if (rectF == null) {
                        int i14 = sd6Var.e;
                        int i15 = sd6Var.f;
                        if (sd6Var.c == qd6Var) {
                            r23 = 0;
                        } else {
                            r23 = z2;
                        }
                        kv5Var2 = new kv5(i14, i15, r23, ln4.i(rectF.width()), ln4.i(rectF.height()), ln4.i(rectF.left), ln4.i(rectF.top), 0.0f);
                    }
                    vd6VarE = e(sd6Var, z);
                    if (sd6Var.e > xq7.i(this.a, 600)) {
                        bx2Var = bx2.V;
                    } else {
                        bx2Var = bx2.U;
                    }
                    vd6VarE.s = bx2Var;
                    vd6VarE.l = false;
                    de6Var = sd6Var.n;
                    if (de6Var == de6.U) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    vd6VarE.x = z3;
                    vd6VarE.j = 0.0f;
                    if (de6Var == de6.W) {
                        z4 = z2;
                    } else {
                        z4 = z2;
                    }
                    vd6VarE.q = z4;
                    if (kv5Var != null) {
                        vd6VarE.h = kv5Var.d;
                        vd6VarE.i = kv5Var.e;
                        vd6VarE.f = kv5Var.f;
                        vd6VarE.g = kv5Var.g;
                        a(vd6VarE);
                    } else if (sc2VarA != null) {
                        sc2 sc2Var2 = sc2VarA;
                        vd6VarE.h = ln4.i(sc2Var2.e);
                        vd6VarE.i = ln4.i(sc2Var2.f);
                        vd6VarE.f = ln4.i(sc2Var2.c);
                        vd6VarE.g = ln4.i(sc2Var2.d);
                        a(vd6VarE);
                    } else if (kv5Var2 != null) {
                        vd6VarE.h = kv5Var2.d;
                        vd6VarE.i = kv5Var2.e;
                        vd6VarE.f = kv5Var2.f;
                        vd6VarE.g = kv5Var2.g;
                        a(vd6VarE);
                    } else {
                        int i16 = ln4.i((sd6Var.g * 2) / f);
                        vd6VarE.h = i16;
                        vd6VarE.i = i16;
                        vd6VarE.f = ln4.i((sd6Var.e - i16) / f2);
                        vd6VarE.g = ln4.i((sd6Var.g - i16) / f2);
                    }
                    return vd6VarE;
                }
                sc2VarA = sc2VarA;
                z2 = true;
                f = 3.0f;
                f2 = 2.0f;
                kv5Var2 = null;
                vd6VarE = e(sd6Var, z);
                if (sd6Var.e > xq7.i(this.a, 600)) {
                    bx2Var = bx2.V;
                } else {
                    bx2Var = bx2.U;
                }
                vd6VarE.s = bx2Var;
                vd6VarE.l = false;
                de6Var = sd6Var.n;
                if (de6Var == de6.U) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                vd6VarE.x = z3;
                vd6VarE.j = 0.0f;
                if (de6Var == de6.W) {
                    z4 = z2;
                } else {
                    z4 = z2;
                }
                vd6VarE.q = z4;
                if (kv5Var != null) {
                    vd6VarE.h = kv5Var.d;
                    vd6VarE.i = kv5Var.e;
                    vd6VarE.f = kv5Var.f;
                    vd6VarE.g = kv5Var.g;
                    a(vd6VarE);
                } else if (sc2VarA != null) {
                    sc2 sc2Var3 = sc2VarA;
                    vd6VarE.h = ln4.i(sc2Var3.e);
                    vd6VarE.i = ln4.i(sc2Var3.f);
                    vd6VarE.f = ln4.i(sc2Var3.c);
                    vd6VarE.g = ln4.i(sc2Var3.d);
                    a(vd6VarE);
                } else if (kv5Var2 != null) {
                    vd6VarE.h = kv5Var2.d;
                    vd6VarE.i = kv5Var2.e;
                    vd6VarE.f = kv5Var2.f;
                    vd6VarE.g = kv5Var2.g;
                    a(vd6VarE);
                } else {
                    int i17 = ln4.i((sd6Var.g * 2) / f);
                    vd6VarE.h = i17;
                    vd6VarE.i = i17;
                    vd6VarE.f = ln4.i((sd6Var.e - i17) / f2);
                    vd6VarE.g = ln4.i((sd6Var.g - i17) / f2);
                }
                return vd6VarE;
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    ip8.a(inputStreamOpen, th5);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            g66Var = new g66(th7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:41:0x0100  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(sd6 sd6Var, sp1 sp1Var) {
        ae6 ae6Var;
        sd6 sd6Var2;
        xj0 xj0Var;
        long j;
        Object objK;
        xj0 xj0Var2;
        vr4 vr4Var;
        Object objK2;
        vr4 vr4Var2;
        sd6 sd6Var3;
        xj0 xj0Var3;
        if (sp1Var instanceof ae6) {
            ae6Var = (ae6) sp1Var;
            int i = ae6Var.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ae6Var.c0 = i - Integer.MIN_VALUE;
            } else {
                ae6Var = new ae6(this, sp1Var);
            }
        } else {
            ae6Var = new ae6(this, sp1Var);
        }
        Object objK3 = ae6Var.a0;
        int i2 = ae6Var.c0;
        b52 b52Var = this.e;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(objK3);
            t13 t13VarC = this.g.c();
            sd6Var2 = sd6Var;
            ae6Var.X = sd6Var2;
            ae6Var.c0 = 1;
            objK3 = pz9.k(t13VarC, ae6Var);
            if (objK3 != hr1Var) {
            }
            return hr1Var;
        }
        if (i2 == 1) {
            sd6Var2 = ae6Var.X;
            fy9.e(objK3);
        } else {
            if (i2 == 2) {
                sd6Var2 = ae6Var.X;
                fy9.e(objK3);
                xj0Var = (xj0) objK3;
                if (Float.intBitsToFloat((int) (xj0Var.b >> 32)) > 0.0f) {
                    j = 4294967295L;
                    if (Float.intBitsToFloat((int) (xj0Var.b & 4294967295L)) > 0.0f) {
                        t13 t13VarI = pz9.i(new l32(b52Var.a.v(), b52Var, 2));
                        ae6Var.X = sd6Var2;
                        ae6Var.Y = xj0Var;
                        ae6Var.c0 = 3;
                        objK = pz9.k(t13VarI, ae6Var);
                        if (objK != hr1Var) {
                            xj0Var2 = xj0Var;
                            objK3 = objK;
                            vr4Var = (vr4) objK3;
                            t13 t13VarC2 = this.f.c();
                            ae6Var.X = sd6Var2;
                            ae6Var.Y = xj0Var2;
                            ae6Var.Z = vr4Var;
                            ae6Var.c0 = 4;
                            objK2 = pz9.k(t13VarC2, ae6Var);
                            if (objK2 != hr1Var) {
                                objK3 = objK2;
                                vr4Var2 = vr4Var;
                                sd6Var3 = sd6Var2;
                                xj0Var3 = xj0Var2;
                            }
                        }
                        return hr1Var;
                    }
                }
                return null;
            }
            if (i2 == 3) {
                xj0 xj0Var4 = ae6Var.Y;
                sd6 sd6Var4 = ae6Var.X;
                fy9.e(objK3);
                xj0Var2 = xj0Var4;
                sd6Var2 = sd6Var4;
                j = 4294967295L;
                vr4Var = (vr4) objK3;
                t13 t13VarC3 = this.f.c();
                ae6Var.X = sd6Var2;
                ae6Var.Y = xj0Var2;
                ae6Var.Z = vr4Var;
                ae6Var.c0 = 4;
                objK2 = pz9.k(t13VarC3, ae6Var);
                if (objK2 != hr1Var) {
                    objK3 = objK2;
                    vr4Var2 = vr4Var;
                    sd6Var3 = sd6Var2;
                    xj0Var3 = xj0Var2;
                }
                return hr1Var;
            }
            if (i2 != 4) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vr4Var2 = ae6Var.Z;
            xj0Var3 = ae6Var.Y;
            sd6Var3 = ae6Var.X;
            fy9.e(objK3);
            j = 4294967295L;
        }
        vd6 vd6VarE = e(sd6Var3, true);
        vd6VarE.h = ln4.i(Float.intBitsToFloat((int) (xj0Var3.b >> 32)));
        vd6VarE.i = ln4.i(Float.intBitsToFloat((int) (xj0Var3.b & j)));
        long j2 = xj0Var3.a;
        vd6VarE.f = (int) (j2 >> 32);
        vd6VarE.g = (int) (j2 & j);
        vr4Var2.getClass();
        vd6VarE.n = vr4Var2;
        mt0 mt0Var = ((cp0) objK3).a;
        mt0Var.getClass();
        vd6VarE.r = mt0Var;
        return vd6VarE;
        if (((Boolean) objK3).booleanValue()) {
            t13 t13VarI2 = pz9.i(new l32(b52Var.a.v(), b52Var, 1));
            ae6Var.X = sd6Var2;
            ae6Var.c0 = 2;
            objK3 = pz9.k(t13VarI2, ae6Var);
            if (objK3 != hr1Var) {
                xj0Var = (xj0) objK3;
                if (Float.intBitsToFloat((int) (xj0Var.b >> 32)) > 0.0f) {
                    j = 4294967295L;
                    if (Float.intBitsToFloat((int) (xj0Var.b & 4294967295L)) > 0.0f) {
                        t13 t13VarI3 = pz9.i(new l32(b52Var.a.v(), b52Var, 2));
                        ae6Var.X = sd6Var2;
                        ae6Var.Y = xj0Var;
                        ae6Var.c0 = 3;
                        objK = pz9.k(t13VarI3, ae6Var);
                        if (objK != hr1Var) {
                            xj0Var2 = xj0Var;
                            objK3 = objK;
                            vr4Var = (vr4) objK3;
                            t13 t13VarC4 = this.f.c();
                            ae6Var.X = sd6Var2;
                            ae6Var.Y = xj0Var2;
                            ae6Var.Z = vr4Var;
                            ae6Var.c0 = 4;
                            objK2 = pz9.k(t13VarC4, ae6Var);
                            if (objK2 != hr1Var) {
                                objK3 = objK2;
                                vr4Var2 = vr4Var;
                                sd6Var3 = sd6Var2;
                                xj0Var3 = xj0Var2;
                                vd6 vd6VarE2 = e(sd6Var3, true);
                                vd6VarE2.h = ln4.i(Float.intBitsToFloat((int) (xj0Var3.b >> 32)));
                                vd6VarE2.i = ln4.i(Float.intBitsToFloat((int) (xj0Var3.b & j)));
                                long j3 = xj0Var3.a;
                                vd6VarE2.f = (int) (j3 >> 32);
                                vd6VarE2.g = (int) (j3 & j);
                                vr4Var2.getClass();
                                vd6VarE2.n = vr4Var2;
                                mt0 mt0Var2 = ((cp0) objK3).a;
                                mt0Var2.getClass();
                                vd6VarE2.r = mt0Var2;
                                return vd6VarE2;
                            }
                        }
                    }
                }
            }
            return hr1Var;
        }
        return null;
    }
}
