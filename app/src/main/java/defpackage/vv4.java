package defpackage;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vv4 {
    public final kf1 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public vv4(kf1 kf1Var, long j, int i, int i2) {
        int i3;
        boolean z;
        int i4;
        int iG;
        int i5;
        this.a = kf1Var;
        this.b = i;
        if (in1.j(j) != 0 || in1.i(j) != 0) {
            wv3.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) kf1Var.X;
        int size = arrayList2.size();
        float f = 0.0f;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= size) {
                i3 = 0;
                z = false;
                break;
            }
            vh5 vh5Var = (vh5) arrayList2.get(i6);
            yf yfVar = vh5Var.a;
            int iH = in1.h(j);
            if (in1.c(j)) {
                i4 = i6;
                iG = in1.g(j) - ((int) Math.ceil(f));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                i4 = i6;
                iG = in1.g(j);
            }
            i3 = 0;
            uf ufVar = new uf(yfVar, this.b - i7, i2, jn1.b(0, iH, 0, iG, 5));
            float f2 = ufVar.f + f;
            qc7 qc7Var = ufVar.d;
            int i8 = i7 + qc7Var.g;
            arrayList.add(new uh5(ufVar, vh5Var.b, vh5Var.c, i7, i8, f, f2));
            if (!qc7Var.d) {
                if (i8 == this.b) {
                    i5 = i4;
                    if (i5 != qz8.i((ArrayList) this.a.X)) {
                    }
                } else {
                    i5 = i4;
                }
                i6 = i5 + 1;
                i7 = i8;
                f = f2;
            }
            z = true;
            i7 = i8;
            f = f2;
            break;
        }
        this.e = f;
        this.f = i7;
        this.c = z;
        this.h = arrayList;
        this.d = in1.h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i9 = i3; i9 < size2; i9++) {
            uh5 uh5Var = (uh5) arrayList.get(i9);
            List list = uh5Var.a.g;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i10 = i3; i10 < size3; i10++) {
                x16 x16Var = (x16) list.get(i10);
                arrayList4.add(x16Var != null ? uh5Var.a(x16Var) : null);
            }
            df1.w(arrayList3, arrayList4);
        }
        if (arrayList3.size() < ((List) this.a.W).size()) {
            int size4 = ((List) this.a.W).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i11 = i3; i11 < size4; i11++) {
                arrayList5.add(null);
            }
            arrayList3 = df1.U(arrayList3, arrayList5);
        }
        this.g = arrayList3;
    }

    public static void j(vv4 vv4Var, am0 am0Var, long j, io6 io6Var, ga7 ga7Var, mj2 mj2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = ef1.j;
        }
        vv4Var.i(am0Var, j, (i2 & 4) != 0 ? null : io6Var, (i2 & 8) != 0 ? null : ga7Var, (i2 & 16) != 0 ? null : mj2Var, (i2 & 32) != 0 ? 3 : i);
    }

    public final void a(long j, float[] fArr) {
        l(ad7.f(j));
        m(ad7.e(j));
        h26 h26Var = new h26();
        h26Var.U = 0;
        n09.d(this.h, j, new t50(j, fArr, h26Var, new g26()));
    }

    public final float b(int i) {
        n(i);
        ArrayList arrayList = this.h;
        uh5 uh5Var = (uh5) arrayList.get(n09.b(i, arrayList));
        uf ufVar = uh5Var.a;
        return ufVar.d.e(i - uh5Var.d) + uh5Var.f;
    }

    public final int c(int i, boolean z) {
        int iF;
        n(i);
        ArrayList arrayList = this.h;
        uh5 uh5Var = (uh5) arrayList.get(n09.b(i, arrayList));
        uf ufVar = uh5Var.a;
        int i2 = i - uh5Var.d;
        qc7 qc7Var = ufVar.d;
        if (z) {
            Layout layout = qc7Var.f;
            ThreadLocal threadLocal = uc7.a;
            if (layout.getEllipsisCount(i2) <= 0 || qc7Var.b != TextUtils.TruncateAt.END) {
                kf1 kf1VarC = qc7Var.c();
                Layout layout2 = (Layout) kf1VarC.V;
                iF = kf1VarC.G(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                iF = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            iF = qc7Var.f(i2);
        }
        return iF + uh5Var.b;
    }

    public final int d(int i) {
        int iA;
        int length = ((nm) this.a.V).V.length();
        ArrayList arrayList = this.h;
        if (i >= length) {
            iA = qz8.i(arrayList);
        } else {
            iA = i < 0 ? 0 : n09.a(i, arrayList);
        }
        uh5 uh5Var = (uh5) arrayList.get(iA);
        return uh5Var.a.d.g(uh5Var.d(i)) + uh5Var.d;
    }

    public final int e(float f) {
        int lineForVertical;
        ArrayList arrayList = this.h;
        uh5 uh5Var = (uh5) arrayList.get(n09.c(arrayList, f));
        int i = uh5Var.c - uh5Var.b;
        int i2 = uh5Var.d;
        if (i == 0) {
            return i2;
        }
        uf ufVar = uh5Var.a;
        float f2 = f - uh5Var.f;
        qc7 qc7Var = ufVar.d;
        int i3 = (int) (f2 - 0.0f);
        int i4 = qc7Var.g;
        if (i4 <= 0) {
            lineForVertical = 0;
        } else {
            lineForVertical = qc7Var.f.getLineForVertical(i3 - qc7Var.h);
            int i5 = i4 - 1;
            if (lineForVertical > i5) {
                lineForVertical = i5;
            }
        }
        return lineForVertical + i2;
    }

    public final float f(int i) {
        n(i);
        ArrayList arrayList = this.h;
        uh5 uh5Var = (uh5) arrayList.get(n09.b(i, arrayList));
        uf ufVar = uh5Var.a;
        return ufVar.d.i(i - uh5Var.d) + uh5Var.f;
    }

    public final int g(long j) {
        int offsetForHorizontal;
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.h;
        uh5 uh5Var = (uh5) arrayList.get(n09.c(arrayList, fIntBitsToFloat));
        int i2 = uh5Var.c;
        int i3 = uh5Var.b;
        if (i2 - i3 == 0) {
            return i3;
        }
        uf ufVar = uh5Var.a;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat(i) - uh5Var.f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        qc7 qc7Var = ufVar.d;
        int iIntBitsToFloat = (int) (Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits)) - 0.0f);
        Layout layout = qc7Var.f;
        int lineForVertical = layout.getLineForVertical(iIntBitsToFloat - qc7Var.h);
        if (lineForVertical >= qc7Var.g) {
            offsetForHorizontal = layout.getText().length();
        } else {
            offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, (qc7Var.b(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
        }
        return offsetForHorizontal + i3;
    }

    public final long h(x16 x16Var, int i, b66 b66Var) {
        long jB;
        long j;
        float f = x16Var.b;
        ArrayList arrayList = this.h;
        int iC = n09.c(arrayList, f);
        float f2 = ((uh5) arrayList.get(iC)).g;
        float f3 = x16Var.d;
        if (f2 >= f3 || iC == qz8.i(arrayList)) {
            uh5 uh5Var = (uh5) arrayList.get(iC);
            return uh5Var.b(uh5Var.a.c(uh5Var.c(x16Var), i, b66Var), true);
        }
        int iC2 = n09.c(arrayList, f3);
        long jB2 = ad7.b;
        while (true) {
            jB = ad7.b;
            if (!ad7.b(jB2, jB) || iC > iC2) {
                break;
            }
            uh5 uh5Var2 = (uh5) arrayList.get(iC);
            jB2 = uh5Var2.b(uh5Var2.a.c(uh5Var2.c(x16Var), i, b66Var), true);
            iC++;
        }
        if (ad7.b(jB2, jB)) {
            return jB;
        }
        while (true) {
            j = ad7.b;
            if (!ad7.b(jB, j) || iC > iC2) {
                break;
            }
            uh5 uh5Var3 = (uh5) arrayList.get(iC2);
            jB = uh5Var3.b(uh5Var3.a.c(uh5Var3.c(x16Var), i, b66Var), true);
            iC2--;
        }
        return ad7.b(jB, j) ? jB2 : faa.a((int) (jB2 >> 32), (int) (4294967295L & jB));
    }

    public final void i(am0 am0Var, long j, io6 io6Var, ga7 ga7Var, mj2 mj2Var, int i) {
        am0Var.m();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            uh5 uh5Var = (uh5) arrayList.get(i2);
            uh5Var.a.e(am0Var, j, io6Var, ga7Var, mj2Var, i);
            am0Var.g(0.0f, uh5Var.a.f);
        }
        am0Var.j();
    }

    public final void k(am0 am0Var, x80 x80Var, float f, io6 io6Var, ga7 ga7Var, mj2 mj2Var) {
        am0Var.m();
        ArrayList arrayList = this.h;
        if (arrayList.size() <= 1 || (x80Var instanceof ex6)) {
            i2a.a(this, am0Var, x80Var, f, io6Var, ga7Var, mj2Var);
        } else {
            if (!(x80Var instanceof go6)) {
                ev2.m();
                return;
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float f2 = 0.0f;
            for (int i = 0; i < size; i++) {
                uf ufVar = ((uh5) arrayList.get(i)).a;
                f2 += ufVar.f;
                fMax = Math.max(fMax, ufVar.d());
            }
            Shader shaderB = ((go6) x80Var).b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                uf ufVar2 = ((uh5) arrayList.get(i2)).a;
                ufVar2.f(am0Var, new y80(shaderB), f, io6Var, ga7Var, mj2Var);
                am0Var.g(0.0f, ufVar2.f);
                matrix.setTranslate(0.0f, -ufVar2.f);
                shaderB.setLocalMatrix(matrix);
            }
        }
        am0Var.j();
    }

    public final void l(int i) {
        nm nmVar = (nm) this.a.V;
        if (i < 0 || i >= nmVar.V.length()) {
            wv3.a("offset(" + i + ") is out of bounds [0, " + nmVar.V.length() + ")");
        }
    }

    public final void m(int i) {
        nm nmVar = (nm) this.a.V;
        if (i < 0 || i > nmVar.V.length()) {
            wv3.a("offset(" + i + ") is out of bounds [0, " + nmVar.V.length() + "]");
        }
    }

    public final void n(int i) {
        boolean z = false;
        int i2 = this.f;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        wv3.a("lineIndex(" + i + ") is out of bounds [0, " + i2 + ")");
    }
}
