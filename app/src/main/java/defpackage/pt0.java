package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pt0 {
    public static final String a = uq1.k(ok7.b(), (String) ok7.d.getValue());

    public static final x16 a(rs1 rs1Var) {
        rs1Var.getClass();
        float f = rs1Var.a;
        float f2 = rs1Var.b;
        return new x16(f, f2, rs1Var.c + f, rs1Var.d + f2);
    }

    public static final lu4 b(lu4 lu4Var, x83 x83Var, long j) {
        lu4Var.getClass();
        x83Var.getClass();
        return lu4Var.c(new zr0(j, x83Var));
    }

    public static lu4 c(lu4 lu4Var, x83 x83Var, long j) {
        lu4Var.getClass();
        x83Var.getClass();
        return lu4Var.c(new yx0(j, x83Var));
    }

    public static final Paint d(Shader shader) {
        Paint paint = new Paint();
        paint.setAntiAlias(false);
        paint.setDither(true);
        if (shader != null) {
            paint.setShader(shader);
            return paint;
        }
        int i = ef1.k;
        paint.setColor(hw4.j(ef1.b));
        return paint;
    }

    public static final boolean e(rs1 rs1Var) {
        rs1Var.getClass();
        return rs1Var.c > 0.0f && rs1Var.d > 0.0f;
    }
}
