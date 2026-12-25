package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class bn1 {
    public final ig1 a;
    public final ig1 b;
    public final ig1 c;
    public final float[] d;

    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Illegal instructions before constructor call */
    public bn1(ig1 ig1Var, ig1 ig1Var2, int i) {
        float[] fArr;
        ig1 ig1VarA = b19.a(ig1Var.b, 12884901888L) ? n19.a(ig1Var) : ig1Var;
        ig1 ig1VarA2 = b19.a(ig1Var2.b, 12884901888L) ? n19.a(ig1Var2) : ig1Var2;
        if (i == 3) {
            boolean zA = b19.a(ig1Var.b, 12884901888L);
            boolean zA2 = b19.a(ig1Var2.b, 12884901888L);
            if (!(zA && zA2) && (zA || zA2)) {
                dx7 dx7Var = ((d76) (zA ? ig1Var : ig1Var2)).d;
                float[] fArrA = c99.e;
                float[] fArrA2 = zA ? dx7Var.a() : fArrA;
                fArrA = zA2 ? dx7Var.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            } else {
                fArr = null;
            }
        } else {
            fArr = null;
        }
        this(ig1Var2, ig1VarA, ig1VarA2, fArr);
    }

    public long a(long j) {
        float fI = ef1.i(j);
        float fH = ef1.h(j);
        float f = ef1.f(j);
        float fE = ef1.e(j);
        ig1 ig1Var = this.b;
        long jD = ig1Var.d(fI, fH, f);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = ig1Var.e(fI, fH, f);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f2 = fIntBitsToFloat;
        float f3 = fIntBitsToFloat2;
        return this.c.f(f2, f3, fE2, fE, this.a);
    }

    public bn1(ig1 ig1Var, ig1 ig1Var2, ig1 ig1Var3, float[] fArr) {
        this.a = ig1Var;
        this.b = ig1Var2;
        this.c = ig1Var3;
        this.d = fArr;
    }
}
