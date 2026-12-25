package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fj5 extends m44 {
    public final PointF i;
    public final float[] j;
    public final float[] k;
    public final PathMeasure l;
    public ej5 m;

    public fj5(ArrayList arrayList) {
        super(arrayList);
        this.i = new PointF();
        this.j = new float[2];
        this.k = new float[2];
        this.l = new PathMeasure();
    }

    @Override // defpackage.z00
    public final Object f(l44 l44Var, float f) {
        float f2;
        ej5 ej5Var = (ej5) l44Var;
        Path path = ej5Var.q;
        p00 p00Var = this.e;
        if (p00Var == null || l44Var.h == null) {
            f2 = f;
        } else {
            f2 = f;
            PointF pointF = (PointF) p00Var.y(ej5Var.g, ej5Var.h.floatValue(), (PointF) ej5Var.b, (PointF) ej5Var.c, d(), f2, this.d);
            if (pointF != null) {
                return pointF;
            }
        }
        if (path == null) {
            return (PointF) l44Var.b;
        }
        ej5 ej5Var2 = this.m;
        PathMeasure pathMeasure = this.l;
        if (ej5Var2 != ej5Var) {
            pathMeasure.setPath(path, false);
            this.m = ej5Var;
        }
        float length = pathMeasure.getLength();
        float f3 = f2 * length;
        float[] fArr = this.j;
        float[] fArr2 = this.k;
        pathMeasure.getPosTan(f3, fArr, fArr2);
        float f4 = fArr[0];
        float f5 = fArr[1];
        PointF pointF2 = this.i;
        pointF2.set(f4, f5);
        if (f3 < 0.0f) {
            pointF2.offset(fArr2[0] * f3, fArr2[1] * f3);
            return pointF2;
        }
        if (f3 > length) {
            float f6 = f3 - length;
            pointF2.offset(fArr2[0] * f6, fArr2[1] * f6);
        }
        return pointF2;
    }
}
