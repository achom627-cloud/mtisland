package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b63 {
    public static final ij4 a = new ij4(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final rs6 d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new wj3(1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new rs6(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((w53) list.get(i2)).g);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static a63 b(String str, Context context, List list, int i) {
        int i2;
        Typeface typefaceA;
        ij4 ij4Var = a;
        ln4.e("getFontSync");
        try {
            Typeface typeface = (Typeface) ij4Var.c(str);
            if (typeface != null) {
                a63 a63Var = new a63(typeface);
                Trace.endSection();
                return a63Var;
            }
            try {
                ts8 ts8VarA = v53.a(context, list);
                List list2 = (List) ts8VarA.c;
                int i3 = ts8VarA.b;
                if (i3 == 0) {
                    p63[] p63VarArr = (p63[]) list2.get(0);
                    if (p63VarArr == null || p63VarArr.length == 0) {
                        i2 = 1;
                    } else {
                        int length = p63VarArr.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                i2 = 0;
                                break;
                            }
                            int i5 = p63VarArr[i4].f;
                            if (i5 != 0) {
                                if (i5 >= 0) {
                                    i2 = i5;
                                    break;
                                }
                                i2 = -3;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        i2 = -3;
                        break;
                    }
                    i2 = -2;
                }
                if (i2 != 0) {
                    a63 a63Var2 = new a63(i2);
                    Trace.endSection();
                    return a63Var2;
                }
                if (list2.size() > 1) {
                    sv4 sv4Var = tj7.a;
                    ln4.e("TypefaceCompat.createFromFontInfoWithFallback");
                    try {
                        typefaceA = tj7.a.i(context, list2, i);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    typefaceA = tj7.a(context, (p63[]) list2.get(0), i);
                }
                if (typefaceA == null) {
                    a63 a63Var3 = new a63(-3);
                    Trace.endSection();
                    return a63Var3;
                }
                ij4Var.d(str, typefaceA);
                a63 a63Var4 = new a63(typefaceA);
                Trace.endSection();
                return a63Var4;
            } catch (PackageManager.NameNotFoundException unused) {
                a63 a63Var5 = new a63(-1);
                Trace.endSection();
                return a63Var5;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }
}
