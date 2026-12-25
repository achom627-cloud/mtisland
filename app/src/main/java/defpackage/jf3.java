package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jf3 extends m44 {
    public final /* synthetic */ int i;
    public final Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf3(int i, List list) {
        super(list);
        this.i = i;
        switch (i) {
            case 1:
                super(list);
                this.j = new PointF();
                break;
            case 2:
                super(list);
                this.j = new qb6();
                break;
            default:
                int iMax = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if3 if3Var = (if3) ((l44) list.get(i2)).b;
                    if (if3Var != null) {
                        iMax = Math.max(iMax, if3Var.b.length);
                    }
                }
                this.j = new if3(new float[iMax], new int[iMax]);
                break;
        }
    }

    @Override // defpackage.z00
    public final Object f(l44 l44Var, float f) {
        Object obj;
        float f2;
        int i = this.i;
        Object obj2 = this.j;
        switch (i) {
            case 0:
                if3 if3Var = (if3) obj2;
                if3 if3Var2 = (if3) l44Var.b;
                if3 if3Var3 = (if3) l44Var.c;
                int[] iArr = if3Var.b;
                float[] fArr = if3Var.a;
                boolean zEquals = if3Var2.equals(if3Var3);
                int[] iArr2 = if3Var2.b;
                if (zEquals || f <= 0.0f) {
                    if3Var.a(if3Var2);
                } else if (f >= 1.0f) {
                    if3Var.a(if3Var3);
                } else {
                    int length = iArr2.length;
                    int[] iArr3 = if3Var3.b;
                    if (length != iArr3.length) {
                        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                        sb.append(iArr2.length);
                        sb.append(" vs ");
                        ev2.o(hi0.j(iArr3.length, ")", sb));
                        return null;
                    }
                    for (int i2 = 0; i2 < iArr2.length; i2++) {
                        fArr[i2] = et4.f(if3Var2.a[i2], if3Var3.a[i2], f);
                        iArr[i2] = k1a.e(f, iArr2[i2], iArr3[i2]);
                    }
                    for (int length2 = iArr2.length; length2 < fArr.length; length2++) {
                        fArr[length2] = fArr[iArr2.length - 1];
                        iArr[length2] = iArr[iArr2.length - 1];
                    }
                }
                return if3Var;
            case 1:
                return l(l44Var, f, f, f);
            default:
                qb6 qb6Var = (qb6) obj2;
                Object obj3 = l44Var.b;
                if (obj3 == null || (obj = l44Var.c) == null) {
                    ev2.r("Missing values for keyframe.");
                    return null;
                }
                qb6 qb6Var2 = (qb6) obj3;
                qb6 qb6Var3 = (qb6) obj;
                p00 p00Var = this.e;
                if (p00Var != null) {
                    f2 = f;
                    qb6 qb6Var4 = (qb6) p00Var.y(l44Var.g, l44Var.h.floatValue(), qb6Var2, qb6Var3, f2, d(), this.d);
                    if (qb6Var4 != null) {
                        return qb6Var4;
                    }
                } else {
                    f2 = f;
                }
                float f3 = et4.f(qb6Var2.a, qb6Var3.a, f2);
                float f4 = et4.f(qb6Var2.b, qb6Var3.b, f2);
                qb6Var.a = f3;
                qb6Var.b = f4;
                return qb6Var;
        }
    }

    @Override // defpackage.z00
    public /* bridge */ /* synthetic */ Object g(l44 l44Var, float f, float f2, float f3) {
        switch (this.i) {
            case 1:
                return l(l44Var, f, f2, f3);
            default:
                return super.g(l44Var, f, f2, f3);
        }
    }

    public PointF l(l44 l44Var, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        PointF pointF2 = (PointF) this.j;
        Object obj2 = l44Var.b;
        if (obj2 == null || (obj = l44Var.c) == null) {
            ev2.r("Missing values for keyframe.");
            return null;
        }
        PointF pointF3 = (PointF) obj2;
        PointF pointF4 = (PointF) obj;
        p00 p00Var = this.e;
        if (p00Var != null && (pointF = (PointF) p00Var.y(l44Var.g, l44Var.h.floatValue(), pointF3, pointF4, f, d(), this.d)) != null) {
            return pointF;
        }
        float f4 = pointF3.x;
        float fB = uq1.b(pointF4.x, f4, f2, f4);
        float f5 = pointF3.y;
        pointF2.set(fB, uq1.b(pointF4.y, f5, f3, f5));
        return pointF2;
    }
}
