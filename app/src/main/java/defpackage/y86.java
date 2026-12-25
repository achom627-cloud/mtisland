package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y86 {
    public final List a;
    public final long b;
    public final pd4 c;

    /* JADX WARN: Multi-variable type inference failed */
    public y86(AbstractList abstractList, long j) {
        ArrayList arrayListM;
        ArrayList arrayListM2;
        char c;
        char c2;
        ms1 ms1Var;
        ms1 ms1Var2;
        List list;
        char c3;
        char c4;
        abstractList.getClass();
        this.a = abstractList;
        this.b = j;
        pd4 pd4VarG = qz8.g();
        char c5 = 3;
        char c6 = 2;
        if (abstractList.size() <= 0 || ((ny2) abstractList.get(0)).a.size() != 3) {
            arrayListM = null;
            arrayListM2 = null;
        } else {
            ch5 ch5VarD = ((ms1) ((ny2) abstractList.get(0)).a.get(1)).d(0.5f);
            ms1 ms1Var3 = (ms1) ch5VarD.U;
            ms1 ms1Var4 = (ms1) ch5VarD.V;
            arrayListM2 = qz8.m(((ny2) abstractList.get(0)).a.get(0), ms1Var3);
            arrayListM = qz8.m(ms1Var4, ((ny2) abstractList.get(0)).a.get(2));
        }
        int size = abstractList.size();
        if (size >= 0) {
            int i = 0;
            ms1Var = null;
            ms1Var2 = null;
            while (true) {
                if (i == 0 && arrayListM != null) {
                    list = arrayListM;
                } else if (i != this.a.size()) {
                    list = ((ny2) this.a.get(i)).a;
                } else {
                    if (arrayListM2 == null) {
                        c = c5;
                        c2 = c6;
                        break;
                    }
                    list = arrayListM2;
                }
                int size2 = list.size();
                int i2 = 0;
                while (i2 < size2) {
                    ms1 ms1Var5 = (ms1) list.get(i2);
                    if (ms1Var5.f()) {
                        c3 = c5;
                        if (ms1Var2 != null) {
                            float[] fArr = ms1Var2.a;
                            c4 = c6;
                            float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
                            ms1 ms1Var6 = new ms1(fArrCopyOf);
                            fArrCopyOf[6] = ms1Var5.a();
                            fArrCopyOf[7] = ms1Var5.b();
                            ms1Var2 = ms1Var6;
                        } else {
                            c4 = c6;
                        }
                    } else {
                        if (ms1Var2 != null) {
                            pd4VarG.add(ms1Var2);
                        }
                        c3 = c5;
                        c4 = c6;
                        if (ms1Var == null) {
                            ms1Var = ms1Var5;
                            ms1Var2 = ms1Var;
                        } else {
                            ms1Var2 = ms1Var5;
                        }
                    }
                    i2++;
                    c5 = c3;
                    c6 = c4;
                }
                c = c5;
                c2 = c6;
                if (i == size) {
                    break;
                }
                i++;
                c5 = c;
                c6 = c2;
            }
        } else {
            c = 3;
            c2 = 2;
            ms1Var = null;
            ms1Var2 = null;
        }
        if (ms1Var2 == null || ms1Var == null) {
            pd4VarG.add(m79.a(xf9.e(this.b), xf9.f(this.b), xf9.e(this.b), xf9.f(this.b), xf9.e(this.b), xf9.f(this.b), xf9.e(this.b), xf9.f(this.b)));
        } else {
            float[] fArr2 = ms1Var2.a;
            float f = fArr2[0];
            float f2 = fArr2[1];
            float f3 = fArr2[c2];
            float f4 = fArr2[c];
            float f5 = fArr2[4];
            float f6 = fArr2[5];
            float[] fArr3 = ms1Var.a;
            pd4VarG.add(m79.a(f, f2, f3, f4, f5, f6, fArr3[0], fArr3[1]));
        }
        pd4 pd4VarF = qz8.f(pd4VarG);
        this.c = pd4VarF;
        Object obj = pd4VarF.get(pd4VarF.b() - 1);
        int iB = pd4VarF.b();
        int i3 = 0;
        while (i3 < iB) {
            ms1 ms1Var7 = (ms1) this.c.get(i3);
            ms1 ms1Var8 = (ms1) obj;
            if (Math.abs(ms1Var7.a[0] - ms1Var8.a()) > 1.0E-4f || Math.abs(ms1Var7.a[1] - ms1Var8.b()) > 1.0E-4f) {
                ev2.o("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
                throw null;
            }
            i3++;
            obj = ms1Var7;
        }
    }

    public static float[] a(y86 y86Var, float[] fArr, int i) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5 = 1;
        char c6 = 4;
        float[] fArr2 = (i & 1) != 0 ? new float[4] : fArr;
        pd4 pd4Var = y86Var.c;
        if (fArr2.length < 4) {
            ev2.o("Required bounds size of 4");
            return null;
        }
        int iB = pd4Var.b();
        float fMax = Float.MIN_VALUE;
        char c7 = 0;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        int i2 = 0;
        float fMax2 = Float.MIN_VALUE;
        while (i2 < iB) {
            ms1 ms1Var = (ms1) pd4Var.get(i2);
            ms1Var.getClass();
            boolean zF = ms1Var.f();
            float[] fArr3 = ms1Var.a;
            if (zF) {
                fArr2[c7] = fArr3[c7];
                fArr2[c5] = fArr3[c5];
                fArr2[2] = fArr3[c7];
                fArr2[3] = fArr3[c5];
                c = c5;
                c2 = c6;
                c3 = c7;
                c4 = 2;
            } else {
                c = c5;
                float fMin3 = Math.min(fArr3[c7], ms1Var.a());
                c2 = c6;
                float fMin4 = Math.min(fArr3[c], ms1Var.b());
                c3 = c7;
                float fMax3 = Math.max(fArr3[c7], ms1Var.a());
                float fMax4 = Math.max(fArr3[c], ms1Var.b());
                c4 = 2;
                fArr2[c3] = Math.min(fMin3, Math.min(fArr3[2], fArr3[c2]));
                fArr2[c] = Math.min(fMin4, Math.min(fArr3[3], fArr3[5]));
                fArr2[2] = Math.max(fMax3, Math.max(fArr3[2], fArr3[c2]));
                fArr2[3] = Math.max(fMax4, Math.max(fArr3[3], fArr3[5]));
            }
            fMin = Math.min(fMin, fArr2[c3]);
            fMin2 = Math.min(fMin2, fArr2[c]);
            fMax = Math.max(fMax, fArr2[c4]);
            fMax2 = Math.max(fMax2, fArr2[3]);
            i2++;
            c7 = c3;
            c6 = c2;
            c5 = c;
        }
        fArr2[c7] = fMin;
        fArr2[c5] = fMin2;
        fArr2[2] = fMax;
        fArr2[3] = fMax2;
        return fArr2;
    }

    public final y86 b() {
        float[] fArrA = a(this, null, 3);
        float f = fArrA[2] - fArrA[0];
        float f2 = fArrA[3] - fArrA[1];
        float fMax = Math.max(f, f2);
        return c(new um2(((fMax - f) / 2.0f) - fArrA[0], fMax, ((fMax - f2) / 2.0f) - fArrA[1]));
    }

    public final y86 c(cq5 cq5Var) {
        long j = this.b;
        long jA = cq5Var.a(xf9.e(j), xf9.f(j));
        long jA2 = f13.a(Float.intBitsToFloat((int) (jA >> 32)), Float.intBitsToFloat((int) (jA & 4294967295L)));
        pd4 pd4VarG = qz8.g();
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            pd4VarG.add(((ny2) list.get(i)).a(cq5Var));
        }
        return new y86(qz8.f(pd4VarG), jA2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y86)) {
            return false;
        }
        return oz3.d(this.a, ((y86) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[RoundedPolygon. Cubics = ");
        sb.append(df1.O(this.c, null, null, null, null, 63));
        sb.append(" || Features = ");
        sb.append(df1.O(this.a, null, null, null, null, 63));
        sb.append(" || Center = (");
        long j = this.b;
        sb.append(xf9.e(j));
        sb.append(", ");
        sb.append(xf9.f(j));
        sb.append(")]");
        return sb.toString();
    }
}
