package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lf1 extends m44 {
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lf1(int i, List list) {
        super(list);
        this.i = i;
    }

    @Override // defpackage.z00
    public final Object f(l44 l44Var, float f) {
        int i;
        int iIntValue;
        Integer num;
        Object obj;
        switch (this.i) {
            case 0:
                return Integer.valueOf(l(l44Var, f));
            case 1:
                Object obj2 = l44Var.b;
                if (obj2 == null) {
                    ev2.r("Missing values for keyframe.");
                    return null;
                }
                Object obj3 = l44Var.c;
                if (obj3 == null) {
                    if (l44Var.k == 784923401) {
                        l44Var.k = ((Integer) obj2).intValue();
                    }
                    i = l44Var.k;
                } else {
                    if (l44Var.l == 784923401) {
                        l44Var.l = ((Integer) obj3).intValue();
                    }
                    i = l44Var.l;
                }
                int i2 = i;
                p00 p00Var = this.e;
                if (p00Var == null || (num = (Integer) p00Var.y(l44Var.g, l44Var.h.floatValue(), (Integer) obj2, Integer.valueOf(i2), f, d(), this.d)) == null) {
                    if (l44Var.k == 784923401) {
                        l44Var.k = ((Integer) obj2).intValue();
                    }
                    int i3 = l44Var.k;
                    PointF pointF = et4.a;
                    iIntValue = (int) ((f * (i2 - i3)) + i3);
                } else {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            default:
                Object obj4 = l44Var.b;
                p00 p00Var2 = this.e;
                if (p00Var2 == null) {
                    return (f != 1.0f || (obj = l44Var.c) == null) ? (eg2) obj4 : (eg2) obj;
                }
                float f2 = l44Var.g;
                Float f3 = l44Var.h;
                float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
                eg2 eg2Var = (eg2) obj4;
                Object obj5 = l44Var.c;
                return (eg2) p00Var2.y(f2, fFloatValue, eg2Var, obj5 == null ? eg2Var : (eg2) obj5, f, c(), this.d);
        }
    }

    public int l(l44 l44Var, float f) {
        float f2;
        Float f3;
        Object obj = l44Var.b;
        Object obj2 = l44Var.b;
        if (obj == null || l44Var.c == null) {
            ev2.r("Missing values for keyframe.");
            return 0;
        }
        p00 p00Var = this.e;
        if (p00Var == null || (f3 = l44Var.h) == null) {
            f2 = f;
        } else {
            f2 = f;
            Integer num = (Integer) p00Var.y(l44Var.g, f3.floatValue(), (Integer) obj2, (Integer) l44Var.c, f2, d(), this.d);
            if (num != null) {
                return num.intValue();
            }
        }
        return k1a.e(et4.b(f2, 0.0f, 1.0f), ((Integer) obj2).intValue(), ((Integer) l44Var.c).intValue());
    }
}
