package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class et4 {
    public static final PointF a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int c(int i) {
        return Math.max(0, Math.min(255, i));
    }

    public static int d(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        int i4 = i % i2;
        if (!((i ^ i2) >= 0) && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static void e(vo6 vo6Var, Path path) {
        Path path2;
        path.reset();
        PointF pointF = vo6Var.b;
        ArrayList arrayList = vo6Var.a;
        path.moveTo(pointF.x, pointF.y);
        float f = pointF.x;
        float f2 = pointF.y;
        PointF pointF2 = a;
        pointF2.set(f, f2);
        int i = 0;
        while (i < arrayList.size()) {
            os1 os1Var = (os1) arrayList.get(i);
            PointF pointF3 = os1Var.a;
            PointF pointF4 = os1Var.b;
            PointF pointF5 = os1Var.c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (vo6Var.c) {
            path3.close();
        }
    }

    public static float f(float f, float f2, float f3) {
        return uq1.b(f2, f, f3, f);
    }

    public static void g(d44 d44Var, int i, ArrayList arrayList, d44 d44Var2, f44 f44Var) {
        if (d44Var.a(f44Var.getName(), i)) {
            String name = f44Var.getName();
            d44 d44Var3 = new d44(d44Var2);
            d44Var3.a.add(name);
            d44 d44Var4 = new d44(d44Var3);
            d44Var4.b = f44Var;
            arrayList.add(d44Var4);
        }
    }
}
