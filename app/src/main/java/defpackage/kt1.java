package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kt1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ float W;
    public final /* synthetic */ float X;
    public final /* synthetic */ float Y;

    public /* synthetic */ kt1(float f, float f2, float f3, float f4, int i) {
        this.U = i;
        this.V = f;
        this.W = f2;
        this.X = f3;
        this.Y = f4;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        float f = this.Y;
        float f2 = this.X;
        float f3 = this.W;
        float f4 = this.V;
        switch (i) {
            case 0:
                oc0 oc0Var = (oc0) obj;
                oc0Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (oc0Var.U.d() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & oc0Var.U.d()));
                Float fValueOf = Float.valueOf(0.0f);
                float fB = xu9.b(f4, 0.0f, fIntBitsToFloat2);
                float fB2 = xu9.b(fIntBitsToFloat2 - f3, 0.0f, fIntBitsToFloat2);
                float fB3 = xu9.b(f2, 0.0f, fIntBitsToFloat);
                float fB4 = xu9.b(fIntBitsToFloat - f, 0.0f, fIntBitsToFloat);
                long j = ef1.i;
                ch5 ch5Var = new ch5(fValueOf, new ef1(j));
                Float fValueOf2 = Float.valueOf(fB / fIntBitsToFloat2);
                long j2 = ef1.b;
                ch5 ch5Var2 = new ch5(fValueOf2, new ef1(j2));
                ch5 ch5Var3 = new ch5(Float.valueOf(fB2 / fIntBitsToFloat2), new ef1(j2));
                Float fValueOf3 = Float.valueOf(1.0f);
                final ed4 ed4VarY = k6a.y(new ch5[]{ch5Var, ch5Var2, ch5Var3, new ch5(fValueOf3, new ef1(j))}, 0.0f, 0.0f, 14);
                final ed4 ed4VarR = k6a.r(new ch5[]{new ch5(fValueOf, new ef1(j)), new ch5(Float.valueOf(fB3 / fIntBitsToFloat), new ef1(j2)), new ch5(Float.valueOf(fB4 / fIntBitsToFloat), new ef1(j2)), new ch5(fValueOf3, new ef1(j))}, 0.0f, 0.0f, 14);
                final int i2 = 1;
                return oc0Var.a(new z83() { // from class: it1
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        int i3 = i2;
                        mm7 mm7Var = mm7.a;
                        switch (i3) {
                            case 0:
                                w64 w64Var = (w64) obj2;
                                w64Var.getClass();
                                w64Var.a();
                                lj2.h0(w64Var, ed4VarY, 0L, 0L, 0.0f, null, 6, 62);
                                lj2.h0(w64Var, ed4VarR, 0L, 0L, 0.0f, null, 6, 62);
                                break;
                            default:
                                w64 w64Var2 = (w64) obj2;
                                w64Var2.getClass();
                                w64Var2.a();
                                lj2.h0(w64Var2, ed4VarY, 0L, 0L, 0.0f, null, 6, 62);
                                lj2.h0(w64Var2, ed4VarR, 0L, 0L, 0.0f, null, 6, 62);
                                break;
                        }
                        return mm7Var;
                    }
                });
            default:
                oc0 oc0Var2 = (oc0) obj;
                oc0Var2.getClass();
                float fB5 = oc0Var2.b() * f4;
                float fB6 = oc0Var2.b() * f3;
                float fB7 = oc0Var2.b() * f2;
                float fB8 = oc0Var2.b() * f;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (oc0Var2.U.d() >> 32));
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (4294967295L & oc0Var2.U.d()));
                Float fValueOf4 = Float.valueOf(0.0f);
                float fB9 = xu9.b(fB5, 0.0f, fIntBitsToFloat4);
                float fB10 = xu9.b(fIntBitsToFloat4 - fB6, 0.0f, fIntBitsToFloat4);
                float fB11 = xu9.b(fB7, 0.0f, fIntBitsToFloat3);
                float fB12 = xu9.b(fIntBitsToFloat3 - fB8, 0.0f, fIntBitsToFloat3);
                long j3 = ef1.i;
                ch5 ch5Var4 = new ch5(fValueOf4, new ef1(j3));
                Float fValueOf5 = Float.valueOf(fB9 / fIntBitsToFloat4);
                long j4 = ef1.b;
                ch5 ch5Var5 = new ch5(fValueOf5, new ef1(j4));
                ch5 ch5Var6 = new ch5(Float.valueOf(fB10 / fIntBitsToFloat4), new ef1(j4));
                Float fValueOf6 = Float.valueOf(1.0f);
                final ed4 ed4VarY2 = k6a.y(new ch5[]{ch5Var4, ch5Var5, ch5Var6, new ch5(fValueOf6, new ef1(j3))}, 0.0f, 0.0f, 14);
                final ed4 ed4VarR2 = k6a.r(new ch5[]{new ch5(fValueOf4, new ef1(j3)), new ch5(Float.valueOf(fB11 / fIntBitsToFloat3), new ef1(j4)), new ch5(Float.valueOf(fB12 / fIntBitsToFloat3), new ef1(j4)), new ch5(fValueOf6, new ef1(j3))}, 0.0f, 0.0f, 14);
                final int i3 = 0;
                return oc0Var2.a(new z83() { // from class: it1
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        int i4 = i3;
                        mm7 mm7Var = mm7.a;
                        switch (i4) {
                            case 0:
                                w64 w64Var = (w64) obj2;
                                w64Var.getClass();
                                w64Var.a();
                                lj2.h0(w64Var, ed4VarY2, 0L, 0L, 0.0f, null, 6, 62);
                                lj2.h0(w64Var, ed4VarR2, 0L, 0L, 0.0f, null, 6, 62);
                                break;
                            default:
                                w64 w64Var2 = (w64) obj2;
                                w64Var2.getClass();
                                w64Var2.a();
                                lj2.h0(w64Var2, ed4VarY2, 0L, 0L, 0.0f, null, 6, 62);
                                lj2.h0(w64Var2, ed4VarR2, 0L, 0L, 0.0f, null, 6, 62);
                                break;
                        }
                        return mm7Var;
                    }
                });
        }
    }
}
