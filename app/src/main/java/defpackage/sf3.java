package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sf3 {
    public static final HashMap a = new HashMap();

    public static final y80 a(int i, int i2) {
        int i3;
        int i4 = 1;
        int iC = xu9.c(i, 1, 8);
        float f = 0.5f;
        float fB = xu9.b(0.2f, 0.5f, 4.0f);
        ye7 ye7Var = new ye7(iC, ln4.i(10.0f * fB), i2);
        HashMap map = a;
        Object yeVar = map.get(ye7Var);
        if (yeVar == null) {
            q08 q08Var = new q08(i2, 0);
            int i5 = 128 / iC;
            int[] iArr = new int[16384];
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = 0;
                while (i7 < i5) {
                    float fC = q08Var.c();
                    int i8 = i4;
                    float f2 = f;
                    HashMap map2 = map;
                    int iC2 = xu9.c((int) (((float) Math.pow(Math.abs(fC - f) * 2.0f, 1.0f / fB)) * 255.0f), 0, 255);
                    int i9 = fC < f2 ? iC2 << 24 : (iC2 << 24) | 16777215;
                    for (int i10 = 0; i10 < iC; i10++) {
                        for (int i11 = 0; i11 < iC; i11++) {
                            iArr[(i7 * iC) + i11 + (((i6 * iC) + i10) * 128)] = i9;
                        }
                    }
                    i7++;
                    f = f2;
                    map = map2;
                    i4 = i8;
                }
            }
            i3 = i4;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, 128, 128, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            yeVar = new ye(bitmapCreateBitmap);
            map.put(ye7Var, yeVar);
        } else {
            i3 = 1;
        }
        return new y80(new BitmapShader(g2a.a((ye) yeVar), p2a.b(i3), p2a.b(i3)));
    }

    public static lu4 b(x83 x83Var) {
        x83Var.getClass();
        return new qs0(x83Var);
    }
}
