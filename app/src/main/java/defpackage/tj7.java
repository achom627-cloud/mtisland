package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tj7 {
    public static final sv4 a;
    public static final ij4 b;
    public static Paint c;

    static {
        ln4.e("TypefaceCompat static init");
        sv4 sv4Var = new sv4(25);
        new ConcurrentHashMap();
        a = sv4Var;
        b = new ij4(16);
        c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, p63[] p63VarArr, int i) {
        ln4.e("TypefaceCompat.createFromFontInfo");
        try {
            a.getClass();
            Typeface typefaceBuild = null;
            try {
                FontFamily fontFamilyN = sv4.n(p63VarArr, context.getContentResolver());
                if (fontFamilyN != null) {
                    typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyN).setStyle(sv4.k(fontFamilyN, i).getStyle()).build();
                }
            } catch (Exception e) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            }
            Trace.endSection();
            return typefaceBuild;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:133:0x02be  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface b(Context context, c63 c63Var, Resources resources, int i, String str, int i2, int i3, vp vpVar, boolean z) {
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        int i4 = 29;
        int i5 = -3;
        Typeface typefaceBuild2 = null;
        int i6 = 0;
        if (c63Var instanceof f63) {
            f63 f63Var = (f63) c63Var;
            String str2 = f63Var.d;
            int i7 = 1;
            if (TextUtils.isEmpty(str2) || (typefaceBuild = e(str2)) == null) {
                ArrayList arrayList = f63Var.a;
                if (arrayList.size() != 1) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= arrayList.size()) {
                            Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                            int i9 = 0;
                            while (true) {
                                if (i9 < arrayList.size()) {
                                    w53 w53Var = (w53) arrayList.get(i9);
                                    if (i9 == arrayList.size() - 1 && TextUtils.isEmpty(w53Var.f)) {
                                        customFallbackBuilder.setSystemFallback(w53Var.e);
                                    } else {
                                        String str3 = w53Var.e;
                                        String str4 = w53Var.f;
                                        Font fontF = f(e(str3));
                                        if (fontF == null) {
                                            Log.w("TypefaceCompat", "Unable identify the primary font for " + w53Var.e + ". Falling back to provider font.");
                                        } else {
                                            if (TextUtils.isEmpty(str4)) {
                                                fontFamilyBuild = new FontFamily.Builder(fontF).build();
                                            } else {
                                                try {
                                                    fontFamilyBuild = new FontFamily.Builder(new Font.Builder(fontF).setFontVariationSettings(str4).build()).build();
                                                } catch (IOException unused) {
                                                    Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                }
                                            }
                                            if (customFallbackBuilder == null) {
                                                customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
                                            } else {
                                                customFallbackBuilder.addCustomFallback(fontFamilyBuild);
                                            }
                                            i9++;
                                        }
                                    }
                                }
                                typefaceBuild = customFallbackBuilder.build();
                                break;
                            }
                        }
                        if (e(((w53) arrayList.get(i8)).e) != null) {
                            i8++;
                        }
                        typefaceBuild = null;
                        break;
                    }
                }
                typefaceBuild = e(((w53) arrayList.get(0)).e);
            }
            if (typefaceBuild != null) {
                if (vpVar != null) {
                    new Handler(Looper.getMainLooper()).post(new kd(i4, vpVar, typefaceBuild));
                }
                b.d(d(resources, i, str, i2, i3), typefaceBuild);
                return typefaceBuild;
            }
            Object[] objArr = !z ? vpVar != null : f63Var.c != 0;
            int i10 = z ? f63Var.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            zm4 zm4Var = new zm4();
            zm4Var.U = vpVar;
            ArrayList arrayList2 = f63Var.a;
            w46 w46Var = new w46(handler, 0);
            fw3 fw3Var = new fw3(18, zm4Var, w46Var);
            if (objArr != true) {
                Object objA = b63.a(i3, arrayList2);
                Typeface typeface = (Typeface) b63.a.c(objA);
                if (typeface != null) {
                    w46Var.execute(new ju8(i7, zm4Var, typeface));
                    typefaceBuild2 = typeface;
                } else {
                    qm2 qm2Var = new qm2(i7, fw3Var);
                    synchronized (b63.c) {
                        try {
                            rs6 rs6Var = b63.d;
                            ArrayList arrayList3 = (ArrayList) rs6Var.get(objA);
                            if (arrayList3 != null) {
                                arrayList3.add(qm2Var);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(qm2Var);
                                rs6Var.put(objA, arrayList4);
                                z53 z53Var = new z53(i3, 1, objA, context, arrayList2);
                                ThreadPoolExecutor threadPoolExecutor = b63.b;
                                qm2 qm2Var2 = new qm2(2, objA);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                x46 x46Var = new x46();
                                x46Var.V = z53Var;
                                x46Var.W = qm2Var2;
                                x46Var.X = handler2;
                                threadPoolExecutor.execute(x46Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    ev2.o("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                w53 w53Var2 = (w53) arrayList2.get(0);
                ij4 ij4Var = b63.a;
                String strA = b63.a(i3, List.of(w53Var2));
                Typeface typeface2 = (Typeface) b63.a.c(strA);
                if (typeface2 != null) {
                    w46Var.execute(new ju8(i7, zm4Var, typeface2));
                    typefaceBuild2 = typeface2;
                } else if (i10 == -1) {
                    a63 a63VarB = b63.b(strA, context, List.of(w53Var2), i3);
                    fw3Var.x(a63VarB);
                    typefaceBuild2 = a63VarB.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    a63 a63Var = (a63) b63.b.submit(new z53(i3, 0, strA, context, w53Var2)).get(i10, TimeUnit.MILLISECONDS);
                                    fw3Var.x(a63Var);
                                    typefaceBuild2 = a63Var.a;
                                } catch (TimeoutException unused2) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (InterruptedException unused3) {
                        ((w46) fw3Var.W).execute(new me0((zm4) fw3Var.V, i5, i6));
                    }
                }
            }
        } else {
            d63 d63Var = (d63) c63Var;
            a.getClass();
            try {
                e63[] e63VarArr = d63Var.a;
                int length = e63VarArr.length;
                FontFamily.Builder builder = null;
                while (i6 < length) {
                    e63 e63Var = e63VarArr[i6];
                    try {
                        try {
                            try {
                                Font fontBuild = new Font.Builder(resources, e63Var.e).setWeight(e63Var.a).setSlant(e63Var.b ? 1 : 0).setTtcIndex(e63Var.d).setFontVariationSettings(e63Var.c).build();
                                if (builder == null) {
                                    builder = new FontFamily.Builder(fontBuild);
                                } else {
                                    builder.addFont(fontBuild);
                                }
                            } catch (IOException unused4) {
                            }
                        } catch (Exception e3) {
                            e = e3;
                            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                            if (vpVar != null) {
                                if (typefaceBuild2 != null) {
                                    new Handler(Looper.getMainLooper()).post(new kd(i4, vpVar, typefaceBuild2));
                                } else {
                                    vpVar.a(-3);
                                }
                            }
                            if (typefaceBuild2 != null) {
                                b.d(d(resources, i, str, i2, i3), typefaceBuild2);
                            }
                            return typefaceBuild2;
                        }
                    } catch (IOException unused5) {
                    }
                    i6++;
                }
                if (builder != null) {
                    FontFamily fontFamilyBuild2 = builder.build();
                    typefaceBuild2 = new Typeface.CustomFallbackBuilder(fontFamilyBuild2).setStyle(sv4.k(fontFamilyBuild2, i3).getStyle()).build();
                }
            } catch (Exception e4) {
                e = e4;
            }
            if (vpVar != null) {
                if (typefaceBuild2 != null) {
                    new Handler(Looper.getMainLooper()).post(new kd(i4, vpVar, typefaceBuild2));
                } else {
                    vpVar.a(-3);
                }
            }
        }
        if (typefaceBuild2 != null) {
            b.d(d(resources, i, str, i2, i3), typefaceBuild2);
        }
        return typefaceBuild2;
    }

    public static Typeface c(Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceBuild;
        a.getClass();
        try {
            Font fontBuild = new Font.Builder(resources, i).build();
            typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            typefaceBuild = null;
        }
        if (typefaceBuild != null) {
            b.d(d(resources, i, str, i2, i3), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static String d(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface e(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    public static Font f(Typeface typeface) {
        if (c == null) {
            c = new Paint();
        }
        c.setTextSize(10.0f);
        c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
