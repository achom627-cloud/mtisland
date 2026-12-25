package defpackage;

import android.graphics.Rect;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o89 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0064->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0081 -> B:25:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0084 -> B:25:0x0064). Please report as a decompilation issue!!! */
    public static final Object a(List list, xy1 xy1Var, sp1 sp1Var) throws Throwable {
        kv1 kv1Var;
        List list2;
        j26 j26Var;
        Iterator it;
        Throwable th;
        z83 z83Var;
        if (sp1Var instanceof kv1) {
            kv1Var = (kv1) sp1Var;
            int i = kv1Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                kv1Var.a0 = i - Integer.MIN_VALUE;
            } else {
                kv1Var = new kv1(sp1Var);
            }
        } else {
            kv1Var = new kv1(sp1Var);
        }
        Object obj = kv1Var.Z;
        int i2 = kv1Var.a0;
        rp1 rp1Var = null;
        Object obj2 = hr1.U;
        if (i2 != 0) {
            if (i2 == 1) {
                list2 = (List) kv1Var.X;
                fy9.e(obj);
            } else {
                if (i2 != 2) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = kv1Var.Y;
                j26Var = (j26) kv1Var.X;
                try {
                    fy9.e(obj);
                } catch (Throwable th2) {
                    Object obj3 = j26Var.U;
                    if (obj3 == null) {
                        j26Var.U = th2;
                    } else {
                        fv9.a((Throwable) obj3, th2);
                    }
                }
            }
            while (it.hasNext()) {
                z83Var = (z83) it.next();
                kv1Var.X = j26Var;
                kv1Var.Y = it;
                kv1Var.a0 = 2;
                if (z83Var.n(kv1Var) == obj2) {
                    return obj2;
                }
            }
            th = (Throwable) j26Var.U;
            if (th == null) {
                return mm7.a;
            }
            throw th;
        }
        fy9.e(obj);
        ArrayList arrayList = new ArrayList();
        gf gfVar = new gf(list, arrayList, rp1Var, 5);
        kv1Var.X = arrayList;
        kv1Var.a0 = 1;
        if (xy1Var.a(gfVar, kv1Var) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        j26Var = new j26();
        it = list2.iterator();
        while (it.hasNext()) {
            z83Var = (z83) it.next();
            kv1Var.X = j26Var;
            kv1Var.Y = it;
            kv1Var.a0 = 2;
            if (z83Var.n(kv1Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) j26Var.U;
        if (th == null) {
            return mm7.a;
        }
        throw th;
    }

    public static final Rect b(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i - 1, i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i < i2) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    textPaint2.getTextBounds(charSequence, i, iNextSpanTransition, rect2);
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        textPaint.getTextBounds(charSequence, i, i2, rect3);
        return rect3;
    }

    public static void c(int i, int i2) {
        String strF;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strF = a99.f("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ev2.o(kq5.n("negative size: ", i2));
                    return;
                }
                strF = a99.f("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static void d(int i, int i2, int i3) {
        String strE;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strE = e(i, i3, "start index");
            } else {
                strE = (i2 < 0 || i2 > i3) ? e(i2, i3, "end index") : a99.f("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strE);
        }
    }

    public static String e(int i, int i2, String str) {
        if (i < 0) {
            return a99.f("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return a99.f("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ev2.o(kq5.n("negative size: ", i2));
        return null;
    }
}
