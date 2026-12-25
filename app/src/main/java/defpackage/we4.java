package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class we4 implements z83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ float V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ qz6 Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ qz6 d0;

    public /* synthetic */ we4(float f, long j, di7 di7Var, jv3 jv3Var, di7 di7Var2, di7 di7Var3, jv3 jv3Var2, jv3 jv3Var3, jv3 jv3Var4) {
        this.V = f;
        this.W = j;
        this.X = di7Var;
        this.Y = jv3Var;
        this.Z = di7Var2;
        this.a0 = di7Var3;
        this.b0 = jv3Var2;
        this.c0 = jv3Var3;
        this.d0 = jv3Var4;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Throwable {
        long j;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qz6 qz6Var = this.d0;
        Object obj2 = this.c0;
        Object obj3 = this.b0;
        Object obj4 = this.a0;
        qz6 qz6Var2 = this.Z;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        float f = this.V;
        switch (i) {
            case 0:
                List list = (List) obj4;
                zf zfVar = (zf) obj3;
                float[] fArr = (float[]) obj2;
                long j2 = this.W;
                gi5 gi5Var = (gi5) qz6Var;
                w64 w64Var = (w64) obj;
                float fFloatValue = ((Number) ((lj) obj6).e()).floatValue();
                float fFloatValue2 = ((Number) ((lj) obj5).e()).floatValue() + ((fi5) qz6Var2).i() + (90.0f * fFloatValue);
                long jD0 = w64Var.U.d0();
                cm0 cm0Var = w64Var.U;
                ic1 ic1Var = cm0Var.V;
                long jY = ic1Var.y();
                ic1Var.q().m();
                try {
                    ((i36) ic1Var.V).R(fFloatValue2, jD0);
                    c3a.e((xu4) list.get(gi5Var.a()), fFloatValue, zfVar, false, 120);
                    long jD = cm0Var.d();
                    mn4.d(fArr);
                    mn4.g(fArr, Float.intBitsToFloat((int) (jD >> 32)) * f, Float.intBitsToFloat((int) (jD & 4294967295L)) * f, 4);
                    zfVar.m(fArr);
                    zfVar.n(p95.g(e4a.c(jD), zfVar.g().c()));
                    j = jY;
                    try {
                        lj2.G0(w64Var, zfVar, j2, 0.0f, vz2.a, 52);
                        uq1.r(ic1Var, j);
                        return mm7Var;
                    } catch (Throwable th) {
                        th = th;
                        uq1.r(ic1Var, j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = jY;
                }
                break;
            default:
                qz6 qz6Var3 = (qz6) obj6;
                qz6 qz6Var4 = (qz6) obj5;
                qz6 qz6Var5 = (qz6) obj4;
                qz6 qz6Var6 = (qz6) obj3;
                qz6 qz6Var7 = (qz6) obj2;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L));
                if (fIntBitsToFloat <= 0.0f || fIntBitsToFloat2 <= 0.0f || ((Number) qz6Var3.getValue()).floatValue() <= 0.001f) {
                    return mm7Var;
                }
                float f2 = fIntBitsToFloat2 * f;
                float fFloatValue3 = ((Number) qz6Var2.getValue()).floatValue() * ((Number) qz6Var4.getValue()).floatValue();
                float fFloatValue4 = 0.34f * fIntBitsToFloat * ((Number) qz6Var5.getValue()).floatValue();
                float fFloatValue5 = ((Number) qz6Var5.getValue()).floatValue() * fIntBitsToFloat * 0.3f;
                float fFloatValue6 = ((Number) qz6Var5.getValue()).floatValue() * 0.2f * fIntBitsToFloat;
                float fZ = uq1.z(f, 0.42f, 0.42f, fIntBitsToFloat);
                long j3 = ef1.i;
                ef1 ef1Var = new ef1(j3);
                float fB = waa.b(fFloatValue3, qz6Var3, 0.1f, true);
                long j4 = this.W;
                lj2.h0(lj2Var, k6a.x(qz8.l(ef1Var, new ef1(ef1.b(fB, j4)), new ef1(ef1.b(waa.b(fFloatValue3, qz6Var3, 0.26f, true), j4)), new ef1(ef1.b(waa.b(fFloatValue3, qz6Var3, 0.48f, true), j4)), new ef1(ef1.b(waa.b(fFloatValue3, qz6Var3, 0.72f, true), j4))), fIntBitsToFloat2 - f2, fIntBitsToFloat2, 8), 0L, 0L, 0.0f, null, 3, 62);
                lj2.h0(lj2Var, k6a.x(qz8.l(new ef1(j3), new ef1(ef1.b(waa.b(fFloatValue3, qz6Var3, 0.1f, true), j4)), new ef1(ef1.b(waa.b(fFloatValue3, qz6Var3, 0.3f, true), j4))), fIntBitsToFloat2 - (f2 * 0.22f), fIntBitsToFloat2, 8), 0L, 0L, 0.0f, null, 12, 62);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - (f2 * 0.1f))) & 4294967295L) | (Float.floatToRawIntBits((((Number) qz6Var6.getValue()).floatValue() * fFloatValue4) + (fIntBitsToFloat * 0.14f)) << 32);
                lj2.R(lj2Var, k6a.u(qz8.l(new ef1(ef1.b(waa.b(fFloatValue3, qz6Var3, 0.52f, true), j4)), new ef1(ef1.b(waa.b(fFloatValue3, qz6Var3, 0.24f, false), j4)), new ef1(j3)), jFloatToRawIntBits, fZ), fZ, jFloatToRawIntBits, 12, 56);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - (0.08f * f2))) & 4294967295L) | (Float.floatToRawIntBits((0.86f * fIntBitsToFloat) - (((Number) qz6Var7.getValue()).floatValue() * fFloatValue5)) << 32);
                float f3 = 1.02f * fZ;
                lj2.R(lj2Var, k6a.u(qz8.l(new ef1(ef1.b(waa.b(fFloatValue3, qz6Var3, 0.5f, true), j4)), new ef1(ef1.b(waa.b(fFloatValue3, qz6Var3, 0.22f, false), j4)), new ef1(j3)), jFloatToRawIntBits2, f3), f3, jFloatToRawIntBits2, 12, 56);
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(((((Number) qz6Var.getValue()).floatValue() - 0.5f) * fFloatValue6) + (fIntBitsToFloat * 0.5f))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - (f2 * 0.14f))) & 4294967295L);
                float f4 = fZ * 0.88f;
                lj2.R(lj2Var, k6a.u(qz8.l(new ef1(ef1.b(waa.b(fFloatValue3, qz6Var3, 0.22f, true), j4)), new ef1(ef1.b(waa.b(fFloatValue3, qz6Var3, 0.1f, false), j4)), new ef1(j3)), jFloatToRawIntBits3, f4), f4, jFloatToRawIntBits3, 12, 56);
                return mm7Var;
        }
    }

    public /* synthetic */ we4(lj ljVar, lj ljVar2, fi5 fi5Var, List list, zf zfVar, float f, float[] fArr, long j, gi5 gi5Var) {
        this.X = ljVar;
        this.Y = ljVar2;
        this.Z = fi5Var;
        this.a0 = list;
        this.b0 = zfVar;
        this.V = f;
        this.c0 = fArr;
        this.W = j;
        this.d0 = gi5Var;
    }
}
