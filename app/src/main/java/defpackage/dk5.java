package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dk5 {
    public static zf a(er3 er3Var, int i) {
        Path path;
        er3 er3Var2 = er3.W;
        switch ((er3Var == null ? er3Var2 : er3Var).ordinal()) {
            case 1:
                path = new Path(du1.a);
                break;
            case 2:
                path = new Path(du1.a);
                break;
            case 3:
                path = new Path(du1.f);
                break;
            case 4:
                Path path2 = du1.a;
                Path path3 = new Path();
                path3.addRoundRect(new RectF(0.0f, 0.0f, 126.0f, 126.0f), new float[]{20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f, 20.0f}, Path.Direction.CW);
                path = new Path(path3);
                break;
            case 5:
                path = new Path(du1.i);
                break;
            case 6:
                path = new Path(du1.c);
                break;
            case 7:
                path = new Path(du1.h);
                break;
            case 8:
                path = new Path(du1.g);
                break;
            case 9:
                path = new Path(du1.d);
                break;
            case 10:
                path = new Path(du1.e);
                break;
            case 11:
                path = new Path(du1.b);
                break;
            case 12:
                path = new Path(du1.j);
                break;
            case 13:
                path = new Path(du1.k);
                break;
            case 14:
                path = new Path(du1.l);
                break;
            case 15:
                path = new Path(du1.m);
                break;
            case 16:
                path = new Path(du1.w);
                break;
            case 17:
                path = new Path(du1.x);
                break;
            case 18:
                path = new Path(du1.v);
                break;
            case 19:
                path = new Path(du1.n);
                break;
            case 20:
                path = new Path(du1.o);
                break;
            case 21:
                path = new Path(du1.y);
                break;
            case 22:
                path = new Path(du1.z);
                break;
            case 23:
                path = new Path(du1.p);
                break;
            case 24:
                path = new Path(du1.q);
                break;
            case 25:
                path = new Path(du1.A);
                break;
            case 26:
                path = new Path(du1.r);
                break;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                path = new Path(du1.s);
                break;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                path = new Path(du1.t);
                break;
            case 29:
                path = new Path(du1.B);
                break;
            case 30:
                path = new Path(du1.u);
                break;
            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                path = new Path(du1.C);
                break;
            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                path = new Path(du1.U);
                break;
            case 33:
                path = new Path(du1.D);
                break;
            case 34:
                path = new Path(du1.E);
                break;
            case 35:
                path = new Path(du1.G);
                break;
            case 36:
                path = new Path(du1.R);
                break;
            case 37:
                path = new Path(du1.T);
                break;
            case 38:
                path = new Path(du1.S);
                break;
            case 39:
                path = new Path(du1.H);
                break;
            case 40:
                path = new Path(du1.I);
                break;
            case 41:
                path = new Path(du1.J);
                break;
            case 42:
                path = new Path(du1.K);
                break;
            case 43:
                path = new Path(du1.L);
                break;
            case 44:
                path = new Path(du1.M);
                break;
            case 45:
                path = new Path(du1.F);
                break;
            case 46:
                path = new Path(du1.Q);
                break;
            case 47:
                path = new Path(du1.N);
                break;
            case 48:
                path = new Path(du1.O);
                break;
            case 49:
                path = new Path(du1.P);
                break;
            default:
                path = new Path(du1.a);
                break;
        }
        if (er3Var == null) {
            er3Var = er3Var2;
        }
        Path path4 = new Path(path);
        Matrix matrix = new Matrix();
        if (er3Var == er3.V) {
            PathMeasure pathMeasure = new PathMeasure(path4, false);
            float[] fArr = new float[2];
            float fMin = Float.MAX_VALUE;
            float fMax = Float.MIN_VALUE;
            float fMax2 = Float.MIN_VALUE;
            float fMin2 = Float.MAX_VALUE;
            do {
                float length = pathMeasure.getLength();
                for (float f = 0.0f; f <= length; f += 0.1f) {
                    pathMeasure.getPosTan(f, fArr, null);
                    float f2 = fArr[0];
                    float f3 = fArr[1];
                    fMin = Math.min(fMin, f2);
                    fMin2 = Math.min(fMin2, f3);
                    fMax = Math.max(fMax, f2);
                    fMax2 = Math.max(fMax2, f3);
                }
            } while (pathMeasure.nextContour());
            RectF rectF = new RectF(fMin, fMin2, fMax, fMax2);
            float f4 = i;
            matrix.setScale(f4 / rectF.width(), f4 / rectF.height());
            path4.transform(matrix);
        } else {
            float f5 = i / 126.0f;
            matrix.setScale(f5, f5);
            path4.transform(matrix);
        }
        return new zf(path4);
    }
}
