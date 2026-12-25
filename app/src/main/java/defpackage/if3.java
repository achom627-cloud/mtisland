package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class if3 {
    public final float[] a;
    public final int[] b;

    public if3(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public final void a(if3 if3Var) {
        int i = 0;
        while (true) {
            int[] iArr = if3Var.b;
            if (i >= iArr.length) {
                return;
            }
            this.a[i] = if3Var.a[i];
            this.b[i] = iArr[i];
            i++;
        }
    }

    public final if3 b(float[] fArr) {
        int iE;
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            float f = fArr[i];
            float[] fArr2 = this.a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f);
            int[] iArr2 = this.b;
            if (iBinarySearch >= 0) {
                iE = iArr2[iBinarySearch];
            } else {
                int i2 = -(iBinarySearch + 1);
                if (i2 == 0) {
                    iE = iArr2[0];
                } else if (i2 == iArr2.length - 1) {
                    iE = iArr2[iArr2.length - 1];
                } else {
                    int i3 = i2 - 1;
                    float f2 = fArr2[i3];
                    iE = k1a.e((f - f2) / (fArr2[i2] - f2), iArr2[i3], iArr2[i2]);
                }
            }
            iArr[i] = iE;
        }
        return new if3(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || if3.class != obj.getClass()) {
            return false;
        }
        if3 if3Var = (if3) obj;
        return Arrays.equals(this.a, if3Var.a) && Arrays.equals(this.b, if3Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31);
    }
}
