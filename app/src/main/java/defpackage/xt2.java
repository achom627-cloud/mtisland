package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Rational;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xt2 {
    public final cq7 a;
    public final yh1 b;
    public final Range c;
    public final boolean d;
    public final Rational e;
    public ei1 f;
    public wt2 g;

    public xt2(bj0 bj0Var, cq7 cq7Var, yh1 yh1Var) {
        Integer num;
        Rational rational;
        bj0Var.getClass();
        cq7Var.getClass();
        yh1Var.getClass();
        this.a = cq7Var;
        this.b = yh1Var;
        vi0 vi0Var = bj0Var.b;
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE;
        key.getClass();
        Object obj = ut2.a;
        if0 if0Var = (if0) vi0Var;
        if0Var.getClass();
        Object objC = if0Var.c(key);
        obj = objC != null ? objC : obj;
        obj.getClass();
        Range range = (Range) obj;
        this.c = range;
        Integer num2 = (Integer) range.getUpper();
        boolean z = (num2 == null || num2.intValue() != 0) && ((num = (Integer) range.getLower()) == null || num.intValue() != 0);
        this.d = z;
        if (z) {
            CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP;
            key2.getClass();
            Object objC2 = if0Var.c(key2);
            objC2.getClass();
            rational = (Rational) objC2;
        } else {
            rational = Rational.ZERO;
            rational.getClass();
        }
        this.e = rational;
    }
}
