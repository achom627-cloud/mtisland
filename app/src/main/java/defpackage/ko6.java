package defpackage;

import android.content.Context;
import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ko6 implements jr7, gs7, dm2 {
    public int U;

    public ko6(int i, xh0 xh0Var) {
        xh0Var.getClass();
        this.U = i;
    }

    @Override // defpackage.dm2
    public int d(Context context, String str, boolean z) {
        return 0;
    }

    @Override // defpackage.dm2
    public int e(Context context, String str) {
        return this.U;
    }

    @Override // defpackage.gs7
    public int k() {
        return this.U;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    @Override // defpackage.jr7
    public Object n(u24 u24Var, float f) {
        int i;
        int iArgb;
        float f2;
        int iArgb2;
        float f3;
        float f4;
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        int i3 = 0;
        boolean z = u24Var.I() == 1;
        if (z) {
            u24Var.g();
        }
        while (u24Var.y()) {
            arrayList.add(Float.valueOf((float) u24Var.E()));
        }
        int i4 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.U = 2;
        }
        if (z) {
            u24Var.m();
        }
        if (this.U == -1) {
            this.U = arrayList.size() / 4;
        }
        int i5 = this.U;
        float[] fArr = new float[i5];
        int[] iArr = new int[i5];
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i = this.U * 4;
            if (i6 >= i) {
                break;
            }
            int i9 = i6 / 4;
            double dFloatValue = ((Float) arrayList.get(i6)).floatValue();
            int i10 = i3;
            int i11 = i6 % 4;
            if (i11 != 0) {
                if (i11 == i2) {
                    i7 = (int) (dFloatValue * 255.0d);
                } else if (i11 == 2) {
                    i8 = (int) (dFloatValue * 255.0d);
                } else if (i11 == 3) {
                    iArr[i9] = Color.argb(255, i7, i8, (int) (dFloatValue * 255.0d));
                }
            } else if (i9 > 0) {
                float f5 = (float) dFloatValue;
                if (fArr[i9 - 1] >= f5) {
                    fArr[i9] = f5 + 0.01f;
                } else {
                    fArr[i9] = (float) dFloatValue;
                }
            } else {
                fArr[i9] = (float) dFloatValue;
            }
            i6++;
            i3 = i10;
            i2 = 1;
        }
        int i12 = i3;
        if3 if3Var = new if3(fArr, iArr);
        if (arrayList.size() <= i) {
            return if3Var;
        }
        int size = (arrayList.size() - i) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i13 = i12;
        while (i < arrayList.size()) {
            if (i % 2 == 0) {
                fArr2[i13] = ((Float) arrayList.get(i)).floatValue();
            } else {
                fArr3[i13] = ((Float) arrayList.get(i)).floatValue();
                i13++;
            }
            i++;
        }
        float[] fArrCopyOf = if3Var.a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size != 0) {
            int length = fArrCopyOf.length + size;
            float[] fArr4 = new float[length];
            int i14 = i12;
            int i15 = i14;
            int i16 = i15;
            int i17 = i16;
            while (i14 < length) {
                float f6 = i16 < fArrCopyOf.length ? fArrCopyOf[i16] : Float.NaN;
                float f7 = i17 < size ? fArr2[i17] : Float.NaN;
                if (Float.isNaN(f7) || f6 < f7) {
                    fArr4[i14] = f6;
                    i16++;
                } else if (Float.isNaN(f6) || f7 < f6) {
                    fArr4[i14] = f7;
                    i17++;
                } else {
                    fArr4[i14] = f6;
                    i16++;
                    i17++;
                    i15++;
                }
                i14++;
            }
            fArrCopyOf = i15 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i15);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i18 = i12;
        while (i18 < length2) {
            float f8 = fArrCopyOf[i18];
            int iBinarySearch = Arrays.binarySearch(fArr, f8);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f8);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f9 = fArr3[iBinarySearch2];
                if (i5 < i4 || f8 == fArr[i12]) {
                    iArgb = iArr[i12];
                } else {
                    int i19 = 1;
                    while (true) {
                        if (i19 >= i5) {
                            ev2.o("Unreachable code.");
                            return null;
                        }
                        f2 = fArr[i19];
                        if (f2 >= f8 || i19 == i5 - 1) {
                            break;
                        }
                        i19++;
                    }
                    if (i19 != i5 - 1 || f8 < f2) {
                        int i20 = i19 - 1;
                        float f10 = fArr[i20];
                        int iE = k1a.e((f8 - f10) / (f2 - f10), iArr[i20], iArr[i19]);
                        iArgb = Color.argb((int) (f9 * 255.0f), Color.red(iE), Color.green(iE), Color.blue(iE));
                    } else {
                        iArgb = Color.argb((int) (f9 * 255.0f), Color.red(iArr[i19]), Color.green(iArr[i19]), Color.blue(iArr[i19]));
                    }
                }
                iArr2[i18] = iArgb;
            } else {
                int i21 = iArr[iBinarySearch];
                if (size < i4 || f8 <= fArr2[i12]) {
                    iArgb2 = Color.argb((int) (fArr3[i12] * 255.0f), Color.red(i21), Color.green(i21), Color.blue(i21));
                } else {
                    int i22 = 1;
                    while (true) {
                        if (i22 >= size) {
                            ev2.o("Unreachable code.");
                            return null;
                        }
                        f3 = fArr2[i22];
                        if (f3 >= f8 || i22 == size - 1) {
                            break;
                        }
                        i22++;
                    }
                    if (f3 <= f8) {
                        f4 = fArr3[i22];
                    } else {
                        int i23 = i22 - 1;
                        float f11 = fArr2[i23];
                        f4 = et4.f(fArr3[i23], fArr3[i22], (f8 - f11) / (f3 - f11));
                    }
                    iArgb2 = Color.argb((int) (f4 * 255.0f), Color.red(i21), Color.green(i21), Color.blue(i21));
                }
                iArr2[i18] = iArgb2;
            }
            i18++;
            i4 = 2;
        }
        return new if3(fArrCopyOf, iArr2);
    }

    @Override // defpackage.gs7
    public int o() {
        return 0;
    }

    @Override // defpackage.es7
    public hm p(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        return j < ((long) this.U) * 1000000 ? hmVar : hmVar2;
    }

    @Override // defpackage.es7
    public hm l(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        return hmVar3;
    }
}
