package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class la1 implements z83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ qz6 Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    public /* synthetic */ la1(qz6 qz6Var, qz6 qz6Var2, a37 a37Var, qz6 qz6Var3, di7 di7Var, di7 di7Var2, a37 a37Var2, ga1 ga1Var) {
        this.V = qz6Var;
        this.W = qz6Var2;
        this.a0 = a37Var;
        this.X = qz6Var3;
        this.Y = di7Var;
        this.Z = di7Var2;
        this.b0 = a37Var2;
        this.c0 = ga1Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        lj2 lj2Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.c0;
        Object obj3 = this.b0;
        Object obj4 = this.a0;
        qz6 qz6Var = this.Z;
        qz6 qz6Var2 = this.Y;
        Object obj5 = this.X;
        Object obj6 = this.W;
        Object obj7 = this.V;
        switch (i) {
            case 0:
                a37 a37Var = (a37) obj4;
                qz6 qz6Var3 = (qz6) obj5;
                a37 a37Var2 = (a37) obj3;
                ga1 ga1Var = (ga1) obj2;
                lj2 lj2Var2 = (lj2) obj;
                long j = ((ef1) ((qz6) obj7).getValue()).a;
                long j2 = ((ef1) ((qz6) obj6).getValue()).a;
                float fC = lj2Var2.C(2.0f);
                float f = a37Var.a;
                float f2 = f / 2.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var2.d() >> 32));
                boolean zD = ef1.d(j, j2);
                vz2 vz2Var = vz2.a;
                if (zD) {
                    lj2Var = lj2Var2;
                    lj2.K(lj2Var, j, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fC)) & 4294967295L), vz2Var, 0.0f, 226);
                } else {
                    lj2Var = lj2Var2;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
                    float f3 = fIntBitsToFloat - (f * 2.0f);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
                    float fMax = Math.max(0.0f, fC - f);
                    lj2.K(lj2Var, j, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L), vz2Var, 0.0f, 224);
                    float f4 = fIntBitsToFloat - f;
                    float f5 = fC - f2;
                    lj2.K(lj2Var, j2, (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), a37Var, 0.0f, 224);
                }
                long j3 = ((ef1) qz6Var3.getValue()).a;
                float fFloatValue = ((Number) qz6Var2.getValue()).floatValue();
                float fFloatValue2 = ((Number) qz6Var.getValue()).floatValue();
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() >> 32));
                float fE = q58.e(0.4f, 0.5f, fFloatValue2);
                float fE2 = q58.e(0.7f, 0.5f, fFloatValue2);
                float fE3 = q58.e(0.5f, 0.5f, fFloatValue2);
                float fE4 = q58.e(0.3f, 0.5f, fFloatValue2);
                ga1Var.a.l();
                zf zfVar = ga1Var.a;
                zfVar.i(0.2f * fIntBitsToFloat2, fE3 * fIntBitsToFloat2);
                zfVar.h(fE * fIntBitsToFloat2, fE2 * fIntBitsToFloat2);
                zfVar.h(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fE4);
                ag agVar = ga1Var.b;
                agVar.b(zfVar, false);
                zf zfVar2 = ga1Var.c;
                zfVar2.l();
                agVar.a(0.0f, agVar.a.getLength() * fFloatValue, zfVar2, true);
                lj2.G0(lj2Var, ga1Var.c, j3, 0.0f, a37Var2, 52);
                break;
            default:
                List list = (List) obj7;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94Var.h(list.size(), null, new j5(9, list), new ij1(802480018, true, new ag1(list, (dt7) obj6, (cg1) obj5, (oy4) qz6Var2, (fi5) qz6Var, (fi5) obj4, (fi5) obj3, (oy4) obj2)));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ la1(List list, dt7 dt7Var, cg1 cg1Var, oy4 oy4Var, fi5 fi5Var, fi5 fi5Var2, fi5 fi5Var3, oy4 oy4Var2) {
        this.V = list;
        this.W = dt7Var;
        this.X = cg1Var;
        this.Y = oy4Var;
        this.Z = fi5Var;
        this.a0 = fi5Var2;
        this.b0 = fi5Var3;
        this.c0 = oy4Var2;
    }
}
