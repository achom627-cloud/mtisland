package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'V' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sq1 {
    public static final sq1 V;
    public static final sq1 W;
    public static final sq1 X;
    public static final sq1 Y;
    public static final sq1 Z;
    public static final sq1 a0;
    public static final sq1 b0;
    public static final /* synthetic */ sq1[] c0;
    public final mo6 U;

    static {
        float f = st6.d;
        float f2 = st6.e;
        sq1 sq1Var = new sq1("TOP_ITEM", 0, t86.c(f, f, f2, f2));
        V = sq1Var;
        sq1 sq1Var2 = new sq1("MIDDLE_ITEM", 1, t86.b(f2));
        W = sq1Var2;
        sq1 sq1Var3 = new sq1("END_ITEM", 2, t86.c(f2, f2, f, f));
        X = sq1Var3;
        sq1 sq1Var4 = new sq1("SINGLE_ITEM", 3, t86.b(f));
        Y = sq1Var4;
        final float f3 = 32.0f;
        sq1 sq1Var5 = new sq1("PREVIEW_SHAPE", 4, t86.b(32.0f));
        sq1 sq1Var6 = new sq1("PREVIEW_SHAPE_TOP", 5, t86.c(32.0f, 32.0f, f2, f2));
        sq1 sq1Var7 = new sq1("PREVIEW_SHAPE_BOTTOM", 6, t86.c(f2, f2, 32.0f, 32.0f));
        final float f4 = 12.0f;
        sq1 sq1Var8 = new sq1("SmoothIconShape", 7, new mo6(f4) { // from class: sv6
            public final float a;

            {
                this.a = f4;
            }

            @Override // defpackage.mo6
            public final c89 a(long j, d64 d64Var, dc2 dc2Var) {
                d64Var.getClass();
                dc2Var.getClass();
                float fC = dc2Var.C(this.a);
                float fIntBitsToFloat = Float.intBitsToFloat(0);
                float fIntBitsToFloat2 = Float.intBitsToFloat(0);
                int i = (int) (j >> 32);
                float fIntBitsToFloat3 = Float.intBitsToFloat(i) + fIntBitsToFloat;
                int i2 = (int) (j & 4294967295L);
                float fIntBitsToFloat4 = Float.intBitsToFloat(i2) + fIntBitsToFloat2;
                float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f;
                float f5 = 1.0f;
                float fB = xu9.b(0.9f, 0.0f, 1.0f);
                if (fC < 0.0f) {
                    fC = 0.0f;
                }
                float f6 = 0.45f * fC * fB;
                float f7 = fC + f6;
                if (f7 > fMin && f7 > 0.0f) {
                    f5 = fMin / f7;
                }
                float f8 = fC * f5;
                float f9 = f6 * f5;
                float fZ = uq1.z(-0.17228478f, fB, 0.5522848f, f8);
                zf zfVarA = bg.a();
                float f10 = fIntBitsToFloat + f8;
                float f11 = f10 + f9;
                zfVarA.i(f11, fIntBitsToFloat2);
                float f12 = fIntBitsToFloat3 - f8;
                float f13 = f12 - f9;
                zfVarA.h(f13, fIntBitsToFloat2);
                float f14 = f12 + fZ;
                float f15 = fIntBitsToFloat2 + f8;
                float f16 = f15 - fZ;
                float f17 = f15 + f9;
                zfVarA.f(f14, fIntBitsToFloat2, fIntBitsToFloat3, f16, fIntBitsToFloat3, f17);
                float f18 = fIntBitsToFloat4 - f8;
                float f19 = f18 - f9;
                zfVarA.h(fIntBitsToFloat3, f19);
                float f20 = f18 + fZ;
                zfVarA.f(fIntBitsToFloat3, f20, f14, fIntBitsToFloat4, f13, fIntBitsToFloat4);
                zfVarA.h(f11, fIntBitsToFloat4);
                float f21 = f10 - fZ;
                zfVarA.f(f21, fIntBitsToFloat4, fIntBitsToFloat, f20, fIntBitsToFloat, f19);
                zfVarA.h(fIntBitsToFloat, f17);
                zfVarA.f(fIntBitsToFloat, f16, f21, fIntBitsToFloat2, f11, fIntBitsToFloat2);
                zfVarA.e();
                return new ce5(zfVarA);
            }
        });
        Z = sq1Var8;
        sq1 sq1Var9 = new sq1("PREVIEW_SMOOTH_SHAPE", 8, new mo6(f3) { // from class: sv6
            public final float a;

            {
                this.a = f3;
            }

            @Override // defpackage.mo6
            public final c89 a(long j, d64 d64Var, dc2 dc2Var) {
                d64Var.getClass();
                dc2Var.getClass();
                float fC = dc2Var.C(this.a);
                float fIntBitsToFloat = Float.intBitsToFloat(0);
                float fIntBitsToFloat2 = Float.intBitsToFloat(0);
                int i = (int) (j >> 32);
                float fIntBitsToFloat3 = Float.intBitsToFloat(i) + fIntBitsToFloat;
                int i2 = (int) (j & 4294967295L);
                float fIntBitsToFloat4 = Float.intBitsToFloat(i2) + fIntBitsToFloat2;
                float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f;
                float f5 = 1.0f;
                float fB = xu9.b(0.9f, 0.0f, 1.0f);
                if (fC < 0.0f) {
                    fC = 0.0f;
                }
                float f6 = 0.45f * fC * fB;
                float f7 = fC + f6;
                if (f7 > fMin && f7 > 0.0f) {
                    f5 = fMin / f7;
                }
                float f8 = fC * f5;
                float f9 = f6 * f5;
                float fZ = uq1.z(-0.17228478f, fB, 0.5522848f, f8);
                zf zfVarA = bg.a();
                float f10 = fIntBitsToFloat + f8;
                float f11 = f10 + f9;
                zfVarA.i(f11, fIntBitsToFloat2);
                float f12 = fIntBitsToFloat3 - f8;
                float f13 = f12 - f9;
                zfVarA.h(f13, fIntBitsToFloat2);
                float f14 = f12 + fZ;
                float f15 = fIntBitsToFloat2 + f8;
                float f16 = f15 - fZ;
                float f17 = f15 + f9;
                zfVarA.f(f14, fIntBitsToFloat2, fIntBitsToFloat3, f16, fIntBitsToFloat3, f17);
                float f18 = fIntBitsToFloat4 - f8;
                float f19 = f18 - f9;
                zfVarA.h(fIntBitsToFloat3, f19);
                float f20 = f18 + fZ;
                zfVarA.f(fIntBitsToFloat3, f20, f14, fIntBitsToFloat4, f13, fIntBitsToFloat4);
                zfVarA.h(f11, fIntBitsToFloat4);
                float f21 = f10 - fZ;
                zfVarA.f(f21, fIntBitsToFloat4, fIntBitsToFloat, f20, fIntBitsToFloat, f19);
                zfVarA.h(fIntBitsToFloat, f17);
                zfVarA.f(fIntBitsToFloat, f16, f21, fIntBitsToFloat2, f11, fIntBitsToFloat2);
                zfVarA.e();
                return new ce5(zfVarA);
            }
        });
        a0 = sq1Var9;
        final float f5 = 26.0f;
        sq1 sq1Var10 = new sq1("PREVIEW_CARD_SHAPE", 9, new mo6(f5) { // from class: sv6
            public final float a;

            {
                this.a = f5;
            }

            @Override // defpackage.mo6
            public final c89 a(long j, d64 d64Var, dc2 dc2Var) {
                d64Var.getClass();
                dc2Var.getClass();
                float fC = dc2Var.C(this.a);
                float fIntBitsToFloat = Float.intBitsToFloat(0);
                float fIntBitsToFloat2 = Float.intBitsToFloat(0);
                int i = (int) (j >> 32);
                float fIntBitsToFloat3 = Float.intBitsToFloat(i) + fIntBitsToFloat;
                int i2 = (int) (j & 4294967295L);
                float fIntBitsToFloat4 = Float.intBitsToFloat(i2) + fIntBitsToFloat2;
                float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f;
                float f6 = 1.0f;
                float fB = xu9.b(0.9f, 0.0f, 1.0f);
                if (fC < 0.0f) {
                    fC = 0.0f;
                }
                float f7 = 0.45f * fC * fB;
                float f8 = fC + f7;
                if (f8 > fMin && f8 > 0.0f) {
                    f6 = fMin / f8;
                }
                float f9 = fC * f6;
                float f10 = f7 * f6;
                float fZ = uq1.z(-0.17228478f, fB, 0.5522848f, f9);
                zf zfVarA = bg.a();
                float f11 = fIntBitsToFloat + f9;
                float f12 = f11 + f10;
                zfVarA.i(f12, fIntBitsToFloat2);
                float f13 = fIntBitsToFloat3 - f9;
                float f14 = f13 - f10;
                zfVarA.h(f14, fIntBitsToFloat2);
                float f15 = f13 + fZ;
                float f16 = fIntBitsToFloat2 + f9;
                float f17 = f16 - fZ;
                float f18 = f16 + f10;
                zfVarA.f(f15, fIntBitsToFloat2, fIntBitsToFloat3, f17, fIntBitsToFloat3, f18);
                float f19 = fIntBitsToFloat4 - f9;
                float f110 = f19 - f10;
                zfVarA.h(fIntBitsToFloat3, f110);
                float f20 = f19 + fZ;
                zfVarA.f(fIntBitsToFloat3, f20, f15, fIntBitsToFloat4, f14, fIntBitsToFloat4);
                zfVarA.h(f12, fIntBitsToFloat4);
                float f21 = f11 - fZ;
                zfVarA.f(f21, fIntBitsToFloat4, fIntBitsToFloat, f20, fIntBitsToFloat, f110);
                zfVarA.h(fIntBitsToFloat, f18);
                zfVarA.f(fIntBitsToFloat, f17, f21, fIntBitsToFloat2, f12, fIntBitsToFloat2);
                zfVarA.e();
                return new ce5(zfVarA);
            }
        });
        b0 = sq1Var10;
        c0 = new sq1[]{sq1Var, sq1Var2, sq1Var3, sq1Var4, sq1Var5, sq1Var6, sq1Var7, sq1Var8, sq1Var9, sq1Var10};
    }

    public sq1(String str, int i, mo6 mo6Var) {
        super(str, i);
        this.U = mo6Var;
    }

    public static sq1 valueOf(String str) {
        return (sq1) Enum.valueOf(sq1.class, str);
    }

    public static sq1[] values() {
        return (sq1[]) c0.clone();
    }
}
