package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zf {
    public final Path a;
    public RectF b;
    public float[] c;
    public Matrix d;

    public zf(Path path) {
        this.a = path;
    }

    public static void a(zf zfVar, zf zfVar2) {
        Path path = zfVar.a;
        if (zfVar2 instanceof zf) {
            path.addPath(zfVar2.a, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
        } else {
            b66.o("Unable to obtain android.graphics.Path");
        }
    }

    public static void b(zf zfVar, x16 x16Var) {
        zfVar.getClass();
        float f = x16Var.a;
        float f2 = x16Var.d;
        float f3 = x16Var.c;
        float f4 = x16Var.b;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            bg.c("Invalid rectangle, make sure no value is NaN");
        }
        if (zfVar.b == null) {
            zfVar.b = new RectF();
        }
        RectF rectF = zfVar.b;
        rectF.getClass();
        rectF.set(f, f4, f3, f2);
        Path path = zfVar.a;
        RectF rectF2 = zfVar.b;
        rectF2.getClass();
        path.addRect(rectF2, bg.b(zi5.U));
    }

    public static void c(zf zfVar, p86 p86Var) {
        if (zfVar.b == null) {
            zfVar.b = new RectF();
        }
        RectF rectF = zfVar.b;
        rectF.getClass();
        float f = p86Var.a;
        long j = p86Var.h;
        long j2 = p86Var.g;
        long j3 = p86Var.f;
        long j4 = p86Var.e;
        rectF.set(f, p86Var.b, p86Var.c, p86Var.d);
        if (zfVar.c == null) {
            zfVar.c = new float[8];
        }
        float[] fArr = zfVar.c;
        fArr.getClass();
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = zfVar.a;
        RectF rectF2 = zfVar.b;
        rectF2.getClass();
        float[] fArr2 = zfVar.c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, bg.b(zi5.U));
    }

    public final void d(x16 x16Var, float f, float f2) {
        float f3 = x16Var.a;
        float f4 = x16Var.b;
        float f5 = x16Var.c;
        float f6 = x16Var.d;
        if (this.b == null) {
            this.b = new RectF();
        }
        RectF rectF = this.b;
        rectF.getClass();
        rectF.set(f3, f4, f5, f6);
        RectF rectF2 = this.b;
        rectF2.getClass();
        this.a.arcTo(rectF2, f, f2, false);
    }

    public final void e() {
        this.a.close();
    }

    public final void f(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.cubicTo(f, f2, f3, f4, f5, f6);
    }

    public final x16 g() {
        if (this.b == null) {
            this.b = new RectF();
        }
        RectF rectF = this.b;
        rectF.getClass();
        this.a.computeBounds(rectF, true);
        return new x16(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void h(float f, float f2) {
        this.a.lineTo(f, f2);
    }

    public final void i(float f, float f2) {
        this.a.moveTo(f, f2);
    }

    public final boolean j(zf zfVar, zf zfVar2, int i) {
        Path.Op op;
        if (i == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i == 1) {
            op = Path.Op.INTERSECT;
        } else if (i == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(zfVar instanceof zf)) {
            b66.o("Unable to obtain android.graphics.Path");
            return false;
        }
        Path path = zfVar.a;
        if (zfVar2 instanceof zf) {
            return this.a.op(path, zfVar2.a, op);
        }
        b66.o("Unable to obtain android.graphics.Path");
        return false;
    }

    public final void k() {
        this.a.reset();
    }

    public final void l() {
        this.a.rewind();
    }

    public final void m(float[] fArr) {
        if (this.d == null) {
            this.d = new Matrix();
        }
        Matrix matrix = this.d;
        matrix.getClass();
        h2a.c(matrix, fArr);
        Matrix matrix2 = this.d;
        matrix2.getClass();
        this.a.transform(matrix2);
    }

    public final void n(long j) {
        Matrix matrix = this.d;
        if (matrix == null) {
            this.d = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.d;
        matrix2.getClass();
        matrix2.setTranslate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        Matrix matrix3 = this.d;
        matrix3.getClass();
        this.a.transform(matrix3);
    }
}
