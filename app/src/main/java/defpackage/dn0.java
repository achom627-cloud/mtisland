package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dn0 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ float W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ qz6 b0;

    public /* synthetic */ dn0(float f, long j, di7 di7Var, jv3 jv3Var, jv3 jv3Var2, jv3 jv3Var3, jv3 jv3Var4) {
        this.U = 2;
        this.W = f;
        this.V = j;
        this.b0 = di7Var;
        this.Y = jv3Var;
        this.Z = jv3Var2;
        this.a0 = jv3Var3;
        this.X = jv3Var4;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        qz6 qz6Var = this.b0;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.X;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        float f = this.W;
        switch (i) {
            case 0:
                zz0 zz0Var = (zz0) obj5;
                vd6 vd6Var = (vd6) obj4;
                bn0 bn0Var = (bn0) obj3;
                ed0 ed0Var = (ed0) obj2;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                if (zz0Var == null || vd6Var == null) {
                    long j = ef1.b;
                    float f2 = bn0Var.e;
                    float f3 = bn0Var.j;
                    float f4 = bn0Var.i;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(bn0Var.f)) & 4294967295L);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
                    float fMin = Math.min(f4, f3) / 2.0f;
                    lj2.K(lj2Var, j, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMin)) & 4294967295L), null, 0.0f, 240);
                } else {
                    long j2 = ef1.b;
                    long jH = hw4.h(j2, this.V, f * 0.7f);
                    long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(bn0Var.e)) << 32) | (((long) Float.floatToRawIntBits(bn0Var.f)) & 4294967295L);
                    long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(bn0Var.i)) << 32) | (((long) Float.floatToRawIntBits(bn0Var.j)) & 4294967295L);
                    float fA = vd6Var.a();
                    lj2.K(lj2Var, jH, jFloatToRawIntBits3, jFloatToRawIntBits4, (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L), null, 0.0f, 240);
                    if (((Number) qz6Var.getValue()).floatValue() > 0.0f) {
                        bn0 bn0Var2 = ed0Var.h;
                        float fC = lj2Var.C(vd6Var.u == te1.W ? vd6Var.k : 0.0f);
                        float f5 = bn0Var2.e;
                        float f6 = bn0Var2.j;
                        float f7 = bn0Var2.i;
                        long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(bn0Var2.f)) & 4294967295L);
                        long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(f7)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
                        float fMin2 = Math.min(f7, f6) / 2.0f;
                        lj2.K(lj2Var, j2, jFloatToRawIntBits5, jFloatToRawIntBits6, (((long) Float.floatToRawIntBits(fMin2)) << 32) | (((long) Float.floatToRawIntBits(fMin2)) & 4294967295L), fC > 0.0f ? new a37(fC, 0.0f, 0, 0, 30) : vz2.a, xu9.b(((Number) qz6Var.getValue()).floatValue(), 0.0f, 1.0f), 192);
                    }
                }
                return mm7Var;
            case 1:
                lj ljVar = (lj) obj4;
                lj ljVar2 = (lj) obj3;
                long j3 = this.V;
                ed0 ed0Var2 = (ed0) obj2;
                oy4 oy4Var = (oy4) qz6Var;
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                rs1 rs1Var = (rs1) ((oy4) obj5).getValue();
                if (rs1Var == null) {
                    rs1Var = (rs1) ((x83) oy4Var.getValue()).c();
                }
                float fFloatValue = ((Number) ljVar.e()).floatValue();
                float fFloatValue2 = ((Number) ljVar2.e()).floatValue();
                boolean zW = ed0Var2.w();
                rs1Var.getClass();
                float f8 = rs1Var.c;
                if (f8 > 0.0f) {
                    float f9 = rs1Var.d;
                    if (f9 > 0.0f && (fFloatValue > 0.0f || fFloatValue2 > 0.0f)) {
                        float f10 = zW ? f8 : f9;
                        float fMax = Math.max(0.075f * f10, f);
                        a37 a37Var = new a37(fMax, 0.0f, 1, 0, 26);
                        float f11 = rs1Var.h ? 0.0f : rs1Var.f;
                        zf zfVarA = rs1Var.a();
                        ic1 ic1VarJ = lj2Var2.J();
                        long jY = ic1VarJ.y();
                        ic1VarJ.q().m();
                        try {
                            ((i36) ic1VarJ.V).E(zfVarA, 0);
                            rs1 rs1Var2 = rs1Var;
                            t3a.c(lj2Var2, fMax, f10, rs1Var2, f11, zW, j3, a37Var, true, fFloatValue);
                            t3a.c(lj2Var2, fMax, f10, rs1Var2, f11, zW, j3, a37Var, false, fFloatValue2);
                        } finally {
                            uq1.r(ic1VarJ, jY);
                        }
                    }
                }
                return mm7Var;
            default:
                qz6 qz6Var2 = (qz6) obj5;
                qz6 qz6Var3 = (qz6) obj4;
                qz6 qz6Var4 = (qz6) obj3;
                qz6 qz6Var5 = (qz6) obj2;
                lj2 lj2Var3 = (lj2) obj;
                lj2Var3.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var3.d() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var3.d() & 4294967295L));
                if (fIntBitsToFloat > 0.0f && fIntBitsToFloat2 > 0.0f) {
                    qz6 qz6Var6 = this.b0;
                    if (((Number) qz6Var6.getValue()).floatValue() > 0.001f) {
                        float f12 = fIntBitsToFloat2 * f;
                        float fZ = uq1.z(f, 0.35f, 0.45f, fIntBitsToFloat);
                        float fFloatValue3 = ((Number) qz6Var2.getValue()).floatValue() * ((Number) qz6Var6.getValue()).floatValue() * 1.0f;
                        ef1 ef1Var = new ef1(ef1.i);
                        long j4 = this.V;
                        lj2.h0(lj2Var3, k6a.x(qz8.l(ef1Var, new ef1(ef1.b(0.1f * fFloatValue3, j4)), new ef1(ef1.b(fFloatValue3 * 0.3f, j4)), new ef1(ef1.b(fFloatValue3 * 0.65f, j4))), fIntBitsToFloat2 - f12, fIntBitsToFloat2, 8), 0L, 0L, 0.0f, null, 0, 126);
                        long jFloatToRawIntBits7 = (((long) Float.floatToRawIntBits((((Number) qz6Var3.getValue()).floatValue() * (fIntBitsToFloat * 0.35f)) + (fIntBitsToFloat * 0.15f))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - (0.05f * f12))) & 4294967295L);
                        long jFloatToRawIntBits8 = (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - (0.08f * f12))) & 4294967295L) | (((long) Float.floatToRawIntBits((0.85f * fIntBitsToFloat) - (((Number) qz6Var4.getValue()).floatValue() * (fIntBitsToFloat * 0.3f)))) << 32);
                        long jFloatToRawIntBits9 = (((long) Float.floatToRawIntBits((((Number) qz6Var5.getValue()).floatValue() * (fIntBitsToFloat * 0.22f)) + (0.5f * fIntBitsToFloat))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - (f12 * 0.12f))) & 4294967295L);
                        xaa.d(lj2Var3, j4, qz6Var6, qz6Var2, jFloatToRawIntBits7, fZ, 0.55f);
                        float f13 = fZ;
                        float f14 = f13 * 1.05f;
                        xaa.d(lj2Var3, j4, qz6Var6, qz6Var2, jFloatToRawIntBits8, f14, 0.52f);
                        float f15 = f14;
                        float f16 = f13 * 0.9f;
                        xaa.d(lj2Var3, j4, qz6Var6, qz6Var2, jFloatToRawIntBits9, f16, 0.35f);
                        lj2 lj2Var4 = lj2Var3;
                        long j5 = j4;
                        float f17 = f16;
                        float fC2 = lj2Var4.C(24.0f);
                        float fC3 = lj2Var4.C(2.0f);
                        int i2 = ((int) (fIntBitsToFloat / fC2)) + 1;
                        int i3 = ((int) (fIntBitsToFloat2 / fC2)) + 1;
                        float fC4 = lj2Var4.C(8.0f);
                        int i4 = 0;
                        while (i4 < i2) {
                            lj2 lj2Var5 = lj2Var4;
                            int i5 = 0;
                            while (i5 < i3) {
                                int i6 = i2;
                                int i7 = i4;
                                long j6 = j5;
                                long jFloatToRawIntBits10 = (((long) Float.floatToRawIntBits(i4 * fC2)) << 32) | (((long) Float.floatToRawIntBits((fIntBitsToFloat2 - (i5 * fC2)) + fC4)) & 4294967295L);
                                float fE = xaa.e(jFloatToRawIntBits10, jFloatToRawIntBits7, f13);
                                float fE2 = xaa.e(jFloatToRawIntBits10, jFloatToRawIntBits8, f15);
                                float f18 = f13;
                                float fE3 = xaa.e(jFloatToRawIntBits10, jFloatToRawIntBits9, f17);
                                int i8 = i5;
                                float fPow = (float) Math.pow(Math.max(fE, Math.max(fE2, fE3)), 2.5d);
                                long jC = xaa.c(jFloatToRawIntBits10, jFloatToRawIntBits7);
                                long jC2 = xaa.c(jFloatToRawIntBits10, jFloatToRawIntBits8);
                                long jC3 = xaa.c(jFloatToRawIntBits10, jFloatToRawIntBits9);
                                long jFloatToRawIntBits11 = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (jC3 & 4294967295L)) * fE3) + (Float.intBitsToFloat((int) (jC2 & 4294967295L)) * fE2) + (Float.intBitsToFloat((int) (jC & 4294967295L)) * fE))) & 4294967295L) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (jC3 >> 32)) * fE3) + ((Float.intBitsToFloat((int) (jC2 >> 32)) * fE2) + (Float.intBitsToFloat((int) (jC >> 32)) * fE)))) << 32);
                                long jFloatToRawIntBits12 = (((long) Float.floatToRawIntBits((((Float.intBitsToFloat((int) (jFloatToRawIntBits11 >> 32)) * fC2) * fPow) * 0.2f) + Float.intBitsToFloat((int) (jFloatToRawIntBits10 >> 32)))) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (jFloatToRawIntBits11 & 4294967295L)) * fC2 * fPow * 0.15f) + Float.intBitsToFloat((int) (jFloatToRawIntBits10 & 4294967295L)))) & 4294967295L);
                                float f19 = fPow * 0.4f;
                                lj2.x(lj2Var5, ef1.b(xu9.b(((Number) qz6Var2.getValue()).floatValue() * ((Number) qz6Var6.getValue()).floatValue() * (0.02f + f19) * 1.0f, 0.0f, 0.9f), j6), (f19 + 0.8f) * fC3, jFloatToRawIntBits12, null, 12, 56);
                                i5 = i8 + 1;
                                j5 = j6;
                                i2 = i6;
                                i4 = i7;
                                f13 = f18;
                                f15 = f15;
                                f17 = f17;
                            }
                            i4++;
                            j5 = j5;
                            lj2Var4 = lj2Var5;
                            f13 = f13;
                        }
                        return mm7Var;
                    }
                }
                return mm7Var;
        }
    }

    public /* synthetic */ dn0(Object obj, Object obj2, Object obj3, long j, float f, ed0 ed0Var, qz6 qz6Var, int i) {
        this.U = i;
        this.Y = obj;
        this.Z = obj2;
        this.a0 = obj3;
        this.V = j;
        this.W = f;
        this.X = ed0Var;
        this.b0 = qz6Var;
    }
}
