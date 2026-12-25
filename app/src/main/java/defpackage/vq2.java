package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vq2 {
    public int a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    public vq2(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.a = 16;
        this.b = 12544;
        this.c = -1;
        ArrayList arrayList2 = new ArrayList();
        this.f = arrayList2;
        if (bitmap == null || bitmap.isRecycled()) {
            ev2.o("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(gh5.Z);
        this.d = bitmap;
        arrayList.add(k87.d);
        arrayList.add(k87.e);
        arrayList.add(k87.f);
        arrayList.add(k87.g);
        arrayList.add(k87.h);
        arrayList.add(k87.i);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0185  */
    public gh5 a() {
        int iMax;
        ArrayList arrayList;
        gh5 gh5Var;
        ArrayList arrayList2 = (ArrayList) this.f;
        Bitmap bitmap = (Bitmap) this.d;
        if (bitmap == null) {
            throw new AssertionError();
        }
        int i = this.c;
        int i2 = this.b;
        double dSqrt = -1.0d;
        if (i2 > 0) {
            int height = bitmap.getHeight() * bitmap.getWidth();
            if (height > i2) {
                dSqrt = Math.sqrt(((double) i2) / ((double) height));
            }
        } else if (i > 0 && (iMax = Math.max(bitmap.getWidth(), bitmap.getHeight())) > i) {
            dSqrt = ((double) i) / ((double) iMax);
        }
        int i3 = 0;
        Bitmap bitmapCreateScaledBitmap = dSqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmap.getHeight()) * dSqrt), false);
        int width = bitmapCreateScaledBitmap.getWidth();
        int height2 = bitmapCreateScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        kf1 kf1Var = new kf1(iArr, this.a, arrayList2.isEmpty() ? null : (eh5[]) arrayList2.toArray(new eh5[arrayList2.size()]));
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) kf1Var.X;
        ArrayList arrayList4 = (ArrayList) this.e;
        gh5 gh5Var2 = new gh5(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) gh5Var2.X;
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            k87 k87Var = (k87) arrayList4.get(i4);
            float[] fArr = k87Var.c;
            float[] fArr2 = k87Var.a;
            int length = fArr.length;
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i5 = i3; i5 < length; i5++) {
                float f3 = fArr[i5];
                if (f3 > 0.0f) {
                    f2 += f3;
                }
            }
            if (f2 != 0.0f) {
                int length2 = fArr.length;
                for (int i6 = i3; i6 < length2; i6++) {
                    float f4 = fArr[i6];
                    if (f4 > 0.0f) {
                        fArr[i6] = f4 / f2;
                    }
                }
            }
            ys ysVar = (ys) gh5Var2.W;
            List list = (List) gh5Var2.V;
            int size2 = list.size();
            int i7 = i3;
            float f5 = 0.0f;
            fh5 fh5Var = null;
            while (i7 < size2) {
                fh5 fh5Var2 = (fh5) list.get(i7);
                float[] fArrB = fh5Var2.b();
                float f6 = fArrB[1];
                float f7 = f;
                float[] fArr3 = k87Var.b;
                if (f6 < fArr2[i7] || f6 > fArr2[2]) {
                    arrayList = arrayList4;
                    gh5Var = gh5Var2;
                } else {
                    float f8 = fArrB[2];
                    if (f8 < fArr3[i7] || f8 > fArr3[2] || sparseBooleanArray.get(fh5Var2.d)) {
                        arrayList = arrayList4;
                        gh5Var = gh5Var2;
                    } else {
                        float[] fArrB2 = fh5Var2.b();
                        arrayList = arrayList4;
                        fh5 fh5Var3 = (fh5) gh5Var2.Y;
                        int i8 = fh5Var3 != null ? fh5Var3.e : 1;
                        gh5Var = gh5Var2;
                        float[] fArr4 = k87Var.c;
                        float f9 = fArr4[i7];
                        float fAbs = f9 > f7 ? (1.0f - Math.abs(fArrB2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float fAbs2 = f10 > f7 ? (1.0f - Math.abs(fArrB2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = fAbs + fAbs2 + (f11 > f7 ? (fh5Var2.e / i8) * f11 : f7);
                        if (fh5Var == null || f12 > f5) {
                            fh5Var = fh5Var2;
                            f5 = f12;
                        }
                    }
                }
                i7++;
                f = f7;
                arrayList4 = arrayList;
                gh5Var2 = gh5Var;
            }
            ArrayList arrayList5 = arrayList4;
            gh5 gh5Var3 = gh5Var2;
            if (fh5Var != null) {
                sparseBooleanArray.append(fh5Var.d, true);
            }
            ysVar.put(k87Var, fh5Var);
            i4++;
            i3 = i7;
            arrayList4 = arrayList5;
            gh5Var2 = gh5Var3;
        }
        gh5 gh5Var4 = gh5Var2;
        sparseBooleanArray.clear();
        return gh5Var4;
    }

    public void b() {
        this.a = 1;
        this.e = (jr4) this.d;
        this.c = 0;
    }

    public boolean c() {
        hr4 hr4VarB = ((jr4) this.e).b.b();
        int iA = hr4VarB.a(6);
        return !(iA == 0 || ((ByteBuffer) hr4VarB.X).get(iA + hr4VarB.U) == 0) || this.b == 65039;
    }

    public vq2(jr4 jr4Var) {
        this.a = 1;
        this.d = jr4Var;
        this.e = jr4Var;
    }
}
