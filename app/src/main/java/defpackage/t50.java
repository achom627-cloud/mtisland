package defpackage;

import android.text.Layout;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t50 implements z83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Serializable X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ t50(long j, float[] fArr, h26 h26Var, g26 g26Var) {
        this.V = j;
        this.W = fArr;
        this.X = h26Var;
        this.Y = g26Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        long j;
        mm7 mm7Var;
        float[] fArr;
        int i;
        float fA;
        float fA2;
        int i2 = this.U;
        mm7 mm7Var2 = mm7.a;
        Object obj2 = this.Y;
        Serializable serializable = this.X;
        Object obj3 = this.W;
        switch (i2) {
            case 0:
                x16 x16Var = (x16) obj3;
                j26 j26Var = (j26) serializable;
                long j2 = this.V;
                o40 o40Var = (o40) obj2;
                w64 w64Var = (w64) obj;
                w64Var.a();
                float f = x16Var.a;
                float f2 = x16Var.b;
                cm0 cm0Var = w64Var.U;
                ((i36) cm0Var.V.V).U(f, f2);
                try {
                    lj2.Y(w64Var, (ye) j26Var.U, j2, 0L, 0.0f, o40Var, 0, 890);
                    return mm7Var2;
                } finally {
                    ((i36) cm0Var.V.V).U(-f, -f2);
                }
            default:
                float[] fArr2 = (float[]) obj3;
                h26 h26Var = (h26) serializable;
                g26 g26Var = (g26) obj2;
                uh5 uh5Var = (uh5) obj;
                int i3 = uh5Var.b;
                uf ufVar = uh5Var.a;
                int iE = uh5Var.c;
                long j3 = this.V;
                int iF = i3 > ad7.f(j3) ? uh5Var.b : ad7.f(j3);
                if (iE >= ad7.e(j3)) {
                    iE = ad7.e(j3);
                }
                long jA = faa.a(uh5Var.d(iF), uh5Var.d(iE));
                int i4 = h26Var.U;
                qc7 qc7Var = ufVar.d;
                int iF2 = ad7.f(jA);
                int iE2 = ad7.e(jA);
                Layout layout = qc7Var.f;
                int length = layout.getText().length();
                if (iF2 < 0) {
                    wv3.a("startOffset must be > 0");
                }
                if (iF2 >= length) {
                    wv3.a("startOffset must be less than text length");
                }
                if (iE2 <= iF2) {
                    wv3.a("endOffset must be greater than startOffset");
                }
                if (iE2 > length) {
                    wv3.a("endOffset must be smaller or equal to text length");
                }
                if (fArr2.length - i4 < (iE2 - iF2) * 4) {
                    wv3.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int iG = qc7Var.g(iF2);
                int iG2 = qc7Var.g(iE2 - 1);
                el3 el3Var = new el3(qc7Var);
                if (iG <= iG2) {
                    while (true) {
                        int lineStart = layout.getLineStart(iG);
                        j = jA;
                        int iF3 = qc7Var.f(iG);
                        int iMax = Math.max(iF2, lineStart);
                        int iMin = Math.min(iE2, iF3);
                        float fI = qc7Var.i(iG);
                        float fE = qc7Var.e(iG);
                        mm7Var = mm7Var2;
                        fArr = fArr2;
                        boolean z = false;
                        boolean z2 = layout.getParagraphDirection(iG) == 1;
                        int i5 = i4;
                        int i6 = iMax;
                        while (i6 < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(i6);
                            if (!z2 || zIsRtlCharAt) {
                                if (z2 && zIsRtlCharAt) {
                                    z = false;
                                    float fA3 = el3Var.a(i6, false, false, false);
                                    i = iMin;
                                    fA = el3Var.a(i6 + 1, true, true, false);
                                    fA2 = fA3;
                                } else {
                                    i = iMin;
                                    z = false;
                                    if (z2 || !zIsRtlCharAt) {
                                        fA = el3Var.a(i6, false, false, false);
                                        fA2 = el3Var.a(i6 + 1, true, true, false);
                                    } else {
                                        fA2 = el3Var.a(i6, false, false, true);
                                        fA = el3Var.a(i6 + 1, true, true, true);
                                    }
                                }
                                fArr[i5] = fA;
                                fArr[i5 + 1] = fI;
                                fArr[i5 + 2] = fA2;
                                fArr[i5 + 3] = fE;
                                i5 += 4;
                                i6++;
                                iMin = i;
                            } else {
                                fA = el3Var.a(i6, z, z, true);
                                i = iMin;
                                fA2 = el3Var.a(i6 + 1, true, true, true);
                            }
                            z = false;
                            fArr[i5] = fA;
                            fArr[i5 + 1] = fI;
                            fArr[i5 + 2] = fA2;
                            fArr[i5 + 3] = fE;
                            i5 += 4;
                            i6++;
                            iMin = i;
                        }
                        if (iG != iG2) {
                            iG++;
                            jA = j;
                            i4 = i5;
                            mm7Var2 = mm7Var;
                            fArr2 = fArr;
                        }
                    }
                } else {
                    j = jA;
                    mm7Var = mm7Var2;
                    fArr = fArr2;
                }
                int iD = (ad7.d(j) * 4) + h26Var.U;
                for (int i7 = h26Var.U; i7 < iD; i7 += 4) {
                    int i8 = i7 + 1;
                    float f3 = fArr[i8];
                    float f4 = g26Var.U;
                    fArr[i8] = f3 + f4;
                    int i9 = i7 + 3;
                    fArr[i9] = fArr[i9] + f4;
                }
                h26Var.U = iD;
                g26Var.U += ufVar.f;
                return mm7Var;
        }
    }

    public /* synthetic */ t50(x16 x16Var, j26 j26Var, long j, o40 o40Var) {
        this.W = x16Var;
        this.X = j26Var;
        this.V = j;
        this.Y = o40Var;
    }
}
