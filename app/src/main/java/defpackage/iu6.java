package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iu6 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ bv6 V;

    public /* synthetic */ iu6(dc2 dc2Var, bv6 bv6Var, oy4 oy4Var) {
        this.U = 2;
        this.V = bv6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws IOException {
        int i;
        int i2;
        int i3 = this.U;
        boolean z = true;
        mm7 mm7Var = mm7.a;
        bv6 bv6Var = this.V;
        switch (i3) {
            case 0:
                fi5 fi5Var = bv6Var.X;
                float fFloatValue = ((Float) obj).floatValue();
                be1 be1Var = bv6Var.W;
                float f = be1Var.a;
                float f2 = be1Var.b;
                float fB = xu9.b(fFloatValue, f, f2);
                int i4 = bv6Var.U;
                if (i4 > 0 && (i = i4 + 1) >= 0) {
                    float fAbs = fB;
                    float f3 = fAbs;
                    int i5 = 0;
                    while (true) {
                        float fE = q58.e(f, f2, i5 / i);
                        float f4 = fE - fB;
                        if (Math.abs(f4) <= fAbs) {
                            fAbs = Math.abs(f4);
                            f3 = fE;
                        }
                        if (i5 != i) {
                            i5++;
                        } else {
                            fB = f3;
                        }
                    }
                }
                if (fB == fi5Var.i()) {
                    z = false;
                } else {
                    if (fB != fi5Var.i()) {
                        z83 z83Var = bv6Var.Z;
                        if (z83Var != null) {
                            z83Var.n(Float.valueOf(fB));
                        } else {
                            bv6Var.g(fB);
                        }
                    }
                    x83 x83Var = bv6Var.V;
                    if (x83Var != null) {
                        x83Var.c();
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                Float f5 = (Float) obj;
                float fFloatValue2 = f5.floatValue();
                z83 z83Var2 = bv6Var.Z;
                if (z83Var2 != null) {
                    z83Var2.n(f5);
                } else {
                    bv6Var.g(fFloatValue2);
                }
                return mm7Var;
            case 2:
                tx3 tx3Var = (tx3) obj;
                bv6Var.g0.i((int) (tx3Var.a >> 32));
                bv6Var.h0.i((int) (tx3Var.a & 4294967295L));
                return mm7Var;
            case 3:
                bv6Var.b(0.0f);
                bv6Var.k0.c();
                return mm7Var;
            case 4:
                tx3 tx3Var2 = (tx3) obj;
                bv6Var.g0.i((int) (tx3Var2.a >> 32));
                bv6Var.h0.i((int) (tx3Var2.a & 4294967295L));
                return mm7Var;
            case 5:
                fi5 fi5Var2 = bv6Var.X;
                float fFloatValue3 = ((Float) obj).floatValue();
                be1 be1Var2 = bv6Var.W;
                float f6 = be1Var2.a;
                float f7 = be1Var2.b;
                float fB2 = xu9.b(fFloatValue3, f6, f7);
                int i6 = bv6Var.U;
                if (i6 > 0 && (i2 = i6 + 1) >= 0) {
                    float fAbs2 = fB2;
                    float f8 = fAbs2;
                    int i7 = 0;
                    while (true) {
                        float f9 = i7 / i2;
                        float f10 = (f9 * f7) + ((1.0f - f9) * f6);
                        float f11 = f10 - fB2;
                        if (Math.abs(f11) <= fAbs2) {
                            fAbs2 = Math.abs(f11);
                            f8 = f10;
                        }
                        if (i7 != i2) {
                            i7++;
                        } else {
                            fB2 = f8;
                        }
                    }
                }
                if (fB2 == fi5Var2.i()) {
                    z = false;
                } else {
                    if (fB2 != fi5Var2.i()) {
                        z83 z83Var3 = bv6Var.Z;
                        if (z83Var3 != null) {
                            z83Var3.n(Float.valueOf(fB2));
                        } else {
                            bv6Var.g(fB2);
                        }
                    }
                    x83 x83Var2 = bv6Var.V;
                    if (x83Var2 != null) {
                        x83Var2.c();
                    }
                }
                return Boolean.valueOf(z);
            default:
                bv6Var.b(0.0f);
                bv6Var.k0.c();
                return mm7Var;
        }
    }

    public /* synthetic */ iu6(bv6 bv6Var, int i) {
        this.U = i;
        this.V = bv6Var;
    }
}
