package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ed0 {
    public final tz6 A;
    public final g06 B;
    public final tz6 C;
    public final g06 D;
    public volatile float E;
    public volatile float F;
    public float G;
    public int H;
    public u15 I;
    public boolean J;
    public mt0 K;
    public bx2 L;
    public cm M;
    public float N;
    public g70 O;
    public float P;
    public boolean Q;
    public int R;
    public final ji5 S;
    public final ji5 T;
    public float U;
    public final Context a;
    public sd6 b;
    public vd6 c;
    public int d;
    public int e;
    public bn0 f;
    public bn0 g;
    public bn0 h;
    public final bn0 i;
    public bn0 j;
    public bn0 k;
    public bn0 l;
    public bn0 m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public int t;
    public final tz6 u;
    public final g06 v;
    public final tz6 w;
    public final g06 x;
    public final tz6 y;
    public final g06 z;

    public ed0(Context context) {
        context.getClass();
        this.a = context;
        this.b = new sd6(context);
        this.c = new vd6(null, false, 0, 0, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, 134217727);
        this.f = new bn0();
        this.g = new bn0();
        this.h = new bn0();
        this.i = new bn0();
        this.j = new bn0();
        this.k = new bn0();
        this.l = new bn0();
        this.m = new bn0();
        this.r = 0.0f;
        this.s = 0.0f;
        tz6 tz6VarA = ws9.a(new ap1(0.0f, 15, 0L, false));
        this.u = tz6VarA;
        this.v = pz9.b(tz6VarA);
        tz6 tz6VarA2 = ws9.a(new ap1(0.0f, 15, 0L, false));
        this.w = tz6VarA2;
        this.x = pz9.b(tz6VarA2);
        b30 b30Var = ro3.Z;
        tz6 tz6VarA3 = ws9.a(b30Var);
        this.y = tz6VarA3;
        this.z = pz9.b(tz6VarA3);
        tz6 tz6VarA4 = ws9.a(b30Var);
        this.A = tz6VarA4;
        this.B = pz9.b(tz6VarA4);
        tz6 tz6VarA5 = ws9.a(vr4.U);
        this.C = tz6VarA5;
        this.D = pz9.b(tz6VarA5);
        this.I = u15.W;
        this.K = mt0.U;
        this.L = bx2.U;
        this.M = cm.U;
        this.O = g70.U;
        this.P = 1.0f;
        Boolean bool = Boolean.FALSE;
        this.S = a5a.k(bool);
        this.T = a5a.k(bool);
    }

    public static bn0 y(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        float f11 = f9 < 0.0f ? 0.0f : f9;
        float f12 = f10 < 0.0f ? 0.0f : f10;
        return new bn0(f, f2, f3, f4, f5, f6, xu9.b(f7, 0.0f, Math.min(f11, f12) / 2.0f), f8, f11, f12);
    }

    public final boolean A(float f, float f2) {
        if (f == this.E && f2 == this.F) {
            return false;
        }
        this.E = f;
        this.F = f2;
        return true;
    }

    public final float B() {
        boolean zW = w();
        bn0 bn0Var = this.m;
        return (((Boolean) this.T.getValue()).booleanValue() ? 0.8f : 1.0f) * (zW ? bn0Var.i : bn0Var.j);
    }

    public final long C(int i, float f, float f2, float f3, float f4, float f5) {
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        if (w()) {
            float fB = B();
            float f6 = 0.15f * fB;
            float f7 = this.m.i;
            float f8 = (f7 - fB) / 2.0f;
            boolean zD = D(i);
            boolean zW = w();
            vd6 vd6Var = this.c;
            int i2 = 0;
            if (!zW ? vd6Var.n != vr4.U : vd6Var.A != os4.U) {
                i2 = i;
            }
            float f9 = (fB + f6) * i2;
            float f10 = zD ? f2 + f4 + f6 + f9 : ((f2 - f6) - fB) - f9;
            float f11 = zD ? ((f2 + f4) - f7) + f8 : f2 + f8;
            float fX = uq1.x(f3, fB, 2.0f, f);
            float fB2 = uq1.b(f10, f11, f5, f11);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fX);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fB2);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        } else {
            float f12 = this.m.j;
            float fB3 = (f12 - B()) / 2.0f;
            float f13 = D(i) ? ((f + f3) - f12) + fB3 : f + fB3;
            float F = ((F(f, f3, i) - f13) * f5) + f13;
            bn0 bn0Var = this.m;
            float fB4 = ((bn0Var.j - B()) / 2.0f) + bn0Var.f;
            jFloatToRawIntBits = ((long) Float.floatToRawIntBits(F)) << 32;
            jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fB4)) & 4294967295L;
        }
        return jFloatToRawIntBits | jFloatToRawIntBits2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x004d A[RETURN] */
    public final boolean D(int i) {
        boolean zW = w();
        vd6 vd6Var = this.c;
        ji5 ji5Var = this.S;
        if (!zW) {
            vr4 vr4Var = vd6Var.n;
            if (vr4Var == vr4.U) {
                if ((i == 0) != ((Boolean) ji5Var.getValue()).booleanValue()) {
                    return true;
                }
                return false;
            }
            if (vr4Var == vr4.V) {
                return true;
            }
            return false;
        }
        int iOrdinal = vd6Var.A.ordinal();
        if (iOrdinal == 0) {
            if ((i == 0) != ((Boolean) ji5Var.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                ev2.m();
                return false;
            }
            return true;
        }
        return false;
    }

    public final x16 E(int i) {
        bn0 bn0Var = this.m;
        float fB = B();
        if (fB <= 0.0f) {
            return null;
        }
        if (w()) {
            long jC = C(i, bn0Var.e, bn0Var.f, bn0Var.i, bn0Var.j, 1.0f);
            int i2 = (int) (4294967295L & jC);
            if (Float.intBitsToFloat(i2) < 0.0f || Float.intBitsToFloat(i2) + fB > this.b.f) {
                return null;
            }
            int i3 = (int) (jC >> 32);
            return new x16(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3) + fB, Float.intBitsToFloat(i2) + fB);
        }
        float F = F(bn0Var.e, bn0Var.i, i);
        if (F < 0.0f) {
            return null;
        }
        float f = F + fB;
        if (f > this.e) {
            return null;
        }
        bn0 bn0Var2 = this.m;
        float fB2 = ((bn0Var2.j - B()) / 2.0f) + bn0Var2.f;
        return new x16(F, fB2, f, fB + fB2);
    }

    public final float F(float f, float f2, int i) {
        float fB = B();
        float f3 = 0.15f * fB;
        boolean zW = w();
        vd6 vd6Var = this.c;
        int i2 = 0;
        if (!zW ? vd6Var.n != vr4.U : vd6Var.A != os4.U) {
            i2 = i;
        }
        float f4 = (fB + f3) * i2;
        return D(i) ? f + f2 + f3 + f4 : ((f - f3) - fB) - f4;
    }

    public final float G() {
        float f;
        int i;
        int iOrdinal = this.c.z.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                vd6 vd6Var = this.c;
                i = vd6Var.f + vd6Var.h;
            } else {
                if (iOrdinal != 2) {
                    ev2.m();
                    return 0.0f;
                }
                i = this.b.e - this.c.f;
            }
            f = i;
        } else {
            f = 0.0f;
        }
        if (f < 0.0f) {
            return 0.0f;
        }
        return f;
    }

    /* JADX WARN: Code duplicated, block: B:200:0x0517  */
    /* JADX WARN: Code duplicated, block: B:201:0x051b  */
    /* JADX WARN: Code duplicated, block: B:209:0x0537  */
    /* JADX WARN: Code duplicated, block: B:210:0x053a  */
    /* JADX WARN: Code duplicated, block: B:239:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:241:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:243:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:244:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:246:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:247:0x0610  */
    /* JADX WARN: Code duplicated, block: B:255:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:260:0x06af  */
    /* JADX WARN: Code duplicated, block: B:262:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:264:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:266:0x06c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:267:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:268:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:271:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:272:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fc  */
    public final void a(ie3 ie3Var) {
        int i;
        u15 u15Var;
        int iH;
        float f;
        Float fValueOf;
        float f2;
        float f3;
        float fB;
        float fA;
        float f4;
        float fA2;
        b30 b30Var;
        b30 b30Var2;
        int i2;
        float f5;
        float f6;
        int i3;
        int iOrdinal;
        float f7;
        boolean z;
        boolean z2;
        float f8;
        float f9;
        float f10;
        ch5 ch5Var;
        u15 u15Var2 = u15.W;
        if (ie3Var == null) {
            return;
        }
        this.b = ie3Var.b;
        vd6 vd6Var = ie3Var.a;
        this.c = vd6Var;
        this.K = vd6Var.r;
        this.C.k(vd6Var.n);
        vd6 vd6Var2 = this.c;
        this.L = vd6Var2.s;
        Context context = this.a;
        sd6 sd6Var = this.b;
        int i4 = sd6Var.e;
        yj0 yj0Var = vd6Var2.z;
        yj0 yj0Var2 = yj0.U;
        if (yj0Var != yj0Var2) {
            int iMin = Math.min(i4, ln4.i(G()) + xq7.i(context, 411));
            this.d = this.c.z == yj0.V ? 0 : i4 - iMin;
            this.e = iMin;
        } else {
            int i5 = sd6Var.n == de6.V ? i4 / 2 : xq7.i(context, 411);
            if (this.L != bx2.V || (i = i4 - i5) < xq7.i(context, 48)) {
                this.d = 0;
                this.e = i4;
            } else {
                vd6 vd6Var3 = this.c;
                int i6 = vd6Var3.h;
                float fMin = Math.min(i6, vd6Var3.i);
                float f11 = ((i6 / 2.0f) + this.c.f) - (i5 / 2.0f);
                if (f11 <= fMin) {
                    i = 0;
                } else if (f11 < i - fMin) {
                    i = ln4.i(f11);
                }
                this.d = i;
                this.e = i5;
            }
        }
        vd6 vd6Var4 = this.c;
        this.R = vd6Var4.f - this.d;
        this.t = st6.a;
        this.M = vd6Var4.z != yj0Var2 ? cm.U : ie3Var.c.b;
        ie3Var.c.getClass();
        cp0 cp0Var = ie3Var.c;
        this.N = cp0Var.f;
        this.O = cp0Var.d;
        this.Q = cp0Var.e;
        this.S.setValue(Boolean.valueOf(cp0Var.g));
        this.T.setValue(Boolean.valueOf(ie3Var.c.h));
        float fA3 = this.c.a();
        sd6 sd6Var2 = this.b;
        float f12 = sd6Var2.l;
        vd6 vd6Var5 = this.c;
        if (vd6Var5.g + fA3 < f12) {
            int i7 = this.d;
            boolean z3 = i7 == 0;
            int i8 = this.e;
            boolean z4 = i7 + i8 >= sd6Var2.e;
            int i9 = this.R;
            float f13 = i9 + fA3;
            float f14 = (i9 + vd6Var5.h) - fA3;
            if (z3 && f13 < f12) {
                u15Var = u15.U;
            } else if (!z4 || f14 <= i8 - f12) {
                u15Var = u15Var2;
            } else {
                u15Var = u15.V;
            }
        } else {
            u15Var = u15Var2;
        }
        this.I = u15Var;
        float f15 = this.e;
        float fA4 = vd6Var5.a();
        float f16 = this.b.l;
        float f17 = this.R;
        vd6 vd6Var6 = this.c;
        float f18 = f15 - (vd6Var6.h + f17);
        float f19 = vd6Var6.g;
        ArrayList arrayListM = qz8.m(Float.valueOf(f17), Float.valueOf(f18), Float.valueOf(f19));
        u15 u15Var3 = this.I;
        if (u15Var3 != u15Var2) {
            float f20 = f16 - (f19 + fA4);
            float f21 = cd0.a[u15Var3.ordinal()] == 1 ? f16 - (f17 + fA4) : f16 - (f15 - ((f17 + this.c.h) - fA4));
            arrayListM.add(Float.valueOf(f16 - (((float) Math.sqrt((f20 * f20) + (f21 * f21))) + fA4)));
        }
        Iterator it = arrayListM.iterator();
        if (!it.hasNext()) {
            e83.b();
            return;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
        }
        if (fFloatValue < 0.0f) {
            fFloatValue = 0.0f;
        }
        this.G = fFloatValue;
        int iOrdinal2 = this.O.ordinal();
        if (iOrdinal2 == 0) {
            float f22 = gn1.a;
            iH = xq7.h(0.0f, this.a);
        } else if (iOrdinal2 == 1) {
            float f23 = gn1.a;
            iH = xq7.h(1.5f, this.a);
        } else if (iOrdinal2 == 2) {
            float f24 = gn1.a;
            iH = xq7.h(2.5f, this.a);
        } else if (iOrdinal2 != 3) {
            ev2.m();
            return;
        } else {
            float f25 = gn1.a;
            iH = xq7.h(3.0f, this.a);
        }
        this.H = Math.min(iH, ln4.i(this.G));
        int iOrdinal3 = this.O.ordinal();
        if (iOrdinal3 == 0) {
            ns1 ns1Var = mn1.a;
            f = 1.0f;
        } else if (iOrdinal3 == 1) {
            ns1 ns1Var2 = mn1.a;
            f = 0.93f;
        } else if (iOrdinal3 != 2 && iOrdinal3 != 3) {
            ev2.m();
            return;
        } else {
            ns1 ns1Var3 = mn1.a;
            f = 0.86f;
        }
        this.P = f;
        vd6 vd6Var7 = this.c;
        float f26 = vd6Var7.q ? 0.0f : 1.0f;
        float f27 = this.R;
        float f28 = vd6Var7.g;
        float fMin2 = Math.min(vd6Var7.h, vd6Var7.i) / 2.0f;
        vd6 vd6Var8 = this.c;
        bn0 bn0VarY = y(f26, 0.0f, 0.0f, 0.0f, f27, f28, fMin2, 0.0f, vd6Var8.h, vd6Var8.i);
        this.g = bn0VarY;
        int iOrdinal4 = this.c.u.ordinal();
        if (iOrdinal4 == 0) {
            fValueOf = null;
        } else if (iOrdinal4 == 1) {
            fValueOf = Float.valueOf(xq7.j(4.0f, this.a));
        } else {
            if (iOrdinal4 != 2) {
                ev2.m();
                return;
            }
            fValueOf = Float.valueOf(0.0f);
        }
        if (fValueOf != null) {
            bn0VarY = y(bn0VarY.a, 0.0f, 0.0f, 0.0f, ((bn0VarY.i / 2.0f) + bn0VarY.e) - (fValueOf.floatValue() / 2.0f), ((bn0VarY.j / 2.0f) + bn0VarY.f) - (fValueOf.floatValue() / 2.0f), fValueOf.floatValue() / 2.0f, 0.0f, fValueOf.floatValue(), fValueOf.floatValue());
        }
        this.h = bn0VarY;
        b30 b30Var3 = ro3.a0;
        b30 b30Var4 = ro3.Y;
        b30 b30Var5 = ro3.Z;
        boolean zW = w();
        int i10 = this.R;
        vd6 vd6Var9 = this.c;
        if (zW) {
            int i11 = vd6Var9.g;
            bn0 bn0Var = this.g;
            float f29 = bn0Var.i;
            float f30 = bn0Var.j;
            float f31 = vd6Var9.o * f29;
            int i12 = ln4.i(f31);
            int i13 = ln4.i(i10 - ((f31 - f29) / 2.0f));
            int i14 = this.e - i12;
            if (i13 > i14) {
                i13 = i14;
            }
            int i15 = i13 >= 0 ? i13 : 0;
            tz6 tz6Var = this.y;
            tz6Var.getClass();
            tz6Var.l(null, b30Var5);
            tz6 tz6Var2 = this.A;
            tz6Var2.getClass();
            tz6Var2.l(null, b30Var5);
            ap1 ap1Var = new ap1(0.0f, 10, (((long) Float.floatToRawIntBits(f31)) << 32) | (((long) Float.floatToRawIntBits(f31)) & 4294967295L), false);
            ap1 ap1Var2 = new ap1(0.0f, 10, (((long) Float.floatToRawIntBits(f31)) << 32) | (((long) Float.floatToRawIntBits(f31)) & 4294967295L), false);
            int i16 = ln4.i(f30) + i11;
            int iOrdinal5 = this.c.A.ordinal();
            if (iOrdinal5 == 0) {
                ch5Var = new ch5(Integer.valueOf(i11 - i12), Integer.valueOf(i16));
            } else if (iOrdinal5 == 1) {
                ch5Var = new ch5(Integer.valueOf(i11 - (i12 * 2)), Integer.valueOf(i11 - i12));
            } else {
                if (iOrdinal5 != 2) {
                    ev2.m();
                    return;
                }
                ch5Var = new ch5(Integer.valueOf(i16), Integer.valueOf(i16 + i12));
            }
            int iIntValue = ((Number) ch5Var.U).intValue();
            int iIntValue2 = ((Number) ch5Var.V).intValue();
            long j = ((long) i15) << 32;
            int i17 = i15;
            ap1Var.b = (((long) iIntValue) & 4294967295L) | j;
            ap1Var2.b = (((long) iIntValue2) & 4294967295L) | j;
            int iMin2 = Math.min(i11, iIntValue);
            int iMin3 = Math.min(i10, i17);
            float fMax = Math.max(ln4.i(f29) + i10, i17 + i12) - iMin3;
            float fI = (i12 * 2.0f) + ln4.i(f30);
            tz6 tz6Var3 = this.u;
            tz6Var3.getClass();
            tz6Var3.l(null, ap1Var);
            tz6 tz6Var4 = this.w;
            tz6Var4.getClass();
            tz6Var4.l(null, ap1Var2);
            boolean z5 = this.c.w;
            this.m = y(1.0f, 0.0f, 1.0f, 0.0f, iMin3, iMin2, z5 ? f31 * gn1.d : fMax / 2.0f, z5 ? gn1.e : 0.0f, fMax, fI);
        } else {
            int i18 = vd6Var9.g;
            vr4 vr4Var = vd6Var9.n;
            float f32 = vd6Var9.o;
            lt0 lt0Var = vd6Var9.p;
            bn0 bn0Var2 = this.g;
            float f33 = bn0Var2.i;
            float f34 = bn0Var2.j;
            vr4 vr4Var2 = vr4.U;
            int i19 = (vr4Var == vr4Var2 && this.O == g70.X) ? xq7.i(this.a, 8) : 0;
            if (this.D.U.getValue() != vr4Var2) {
                f2 = f34;
            } else {
                int iOrdinal6 = this.O.ordinal();
                if (iOrdinal6 == 0 || iOrdinal6 == 1) {
                    f2 = 0.8333333f * f34;
                } else {
                    if (iOrdinal6 != 2 && iOrdinal6 != 3) {
                        ev2.m();
                        return;
                    }
                    f2 = f34;
                }
            }
            float f35 = f2 * f32;
            float f36 = f34 * f32;
            boolean z6 = this.E > 0.0f;
            boolean z7 = this.F > 0.0f;
            if (z6) {
                f3 = 0.46f;
                fB = xu9.b((gn1.a * f36 * 2.0f) + (f36 * 0.46f * this.E), f35, Math.max(f35, f36 * 3.0f));
            } else {
                f3 = 0.46f;
                fB = f35;
            }
            float fB2 = z7 ? xu9.b((gn1.a * f36 * 2.0f) + (f3 * f36 * this.F), f35, Math.max(f35, f36 * 3.0f)) : f35;
            if (vr4Var == vr4Var2) {
                float f37 = this.c.v.V;
                fA = gn1.a(fB, fB2, f37);
                fA2 = gn1.a(fB2, fB, f37);
                f4 = fB;
            } else {
                fA = fB;
                f4 = fA;
                fA2 = fB2;
            }
            g70 g70Var = this.O;
            float f38 = fB2;
            boolean z8 = vr4Var == vr4Var2 && (g70Var == g70.U || g70Var == g70.V);
            float f39 = f35 - (0.68666667f * f36);
            if (!z8) {
                f39 /= 2.0f;
            }
            if (f39 < 0.0f) {
                f39 = 0.0f;
            }
            boolean z9 = fA > f4 + 0.5f;
            boolean z10 = fA2 > f38 + 0.5f;
            boolean z11 = z8;
            tz6 tz6Var5 = this.y;
            if (z6) {
                if (z9) {
                    b30Var = b30Var4;
                } else {
                    b30Var = b30Var5;
                }
            } else if (z9) {
                b30Var = b30Var4;
            } else if (z11) {
                b30Var = b30Var3;
            } else {
                b30Var = b30Var5;
            }
            tz6Var5.getClass();
            float f40 = f39;
            tz6Var5.l(null, b30Var);
            tz6 tz6Var6 = this.A;
            if (z7) {
                if (z10) {
                    b30Var2 = b30Var3;
                } else {
                    b30Var2 = b30Var5;
                }
            } else if (z10 != 0) {
                b30Var2 = b30Var3;
            } else if (z11) {
                b30Var2 = b30Var4;
            } else {
                b30Var2 = b30Var5;
            }
            tz6Var6.getClass();
            tz6Var6.l(null, b30Var2);
            ap1 ap1Var3 = new ap1((!z9 || z6) ? 0.0f : f40, 2, (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(f36)) & 4294967295L), z6);
            boolean z12 = z10;
            float f41 = fA2;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fA2)) << 32) | (((long) Float.floatToRawIntBits(f36)) & 4294967295L);
            if (!z12 || z7) {
                f40 = 0.0f;
            }
            ap1 ap1Var4 = new ap1(f40, 2, jFloatToRawIntBits, z7);
            int i20 = ln4.i(fA);
            int i21 = ln4.i(f41);
            int i22 = ln4.i(f36);
            int i23 = ln4.i(f33);
            float f42 = f36 - f34;
            int iOrdinal7 = lt0Var.ordinal();
            if (iOrdinal7 != 0) {
                i2 = i21;
                if (iOrdinal7 == 1) {
                    f5 = i18;
                } else {
                    if (iOrdinal7 != 2) {
                        ev2.m();
                        return;
                    }
                    f6 = i18;
                }
                i3 = ln4.i(f6);
                iOrdinal = vr4Var.ordinal();
                if (iOrdinal != 0) {
                    int i24 = i19;
                    long j2 = ((long) ((i10 - i20) - i24)) << 32;
                    long j3 = ((long) i3) & 4294967295L;
                    ap1Var3.b = j2 | j3;
                    ap1Var4.b = j3 | (((long) ((i10 + i23) + i24)) << 32);
                } else if (iOrdinal != 1) {
                    int i25 = i10 + i23;
                    long j4 = ((long) i3) & 4294967295L;
                    ap1Var3.b = (((long) i25) << 32) | j4;
                    ap1Var4.b = j4 | (((long) (i25 + i20)) << 32);
                } else if (iOrdinal == 2) {
                    ev2.m();
                    return;
                } else {
                    long j5 = ((long) i3) & 4294967295L;
                    ap1Var4.b = (((long) (i10 - i2)) << 32) | j5;
                    ap1Var3.b = (((long) (i10 - (i20 + i2))) << 32) | j5;
                }
                int iMin4 = Math.min(i10, Math.min((int) (ap1Var3.b >> 32), (int) (ap1Var4.b >> 32)));
                int iMin5 = Math.min(i18, Math.min((int) (ap1Var3.b & 4294967295L), (int) (ap1Var4.b & 4294967295L)));
                int iMax = Math.max(i10 + i23, Math.max(((int) (ap1Var3.b >> 32)) + i20, ((int) (ap1Var4.b >> 32)) + i2));
                int iMax2 = Math.max(ln4.i(f34) + i18, Math.max(((int) (ap1Var3.b & 4294967295L)) + i22, ((int) (ap1Var4.b & 4294967295L)) + i22));
                float f43 = iMax - iMin4;
                f7 = iMax2 - iMin5;
                tz6 tz6Var7 = this.u;
                tz6Var7.getClass();
                tz6Var7.l(null, ap1Var3);
                tz6 tz6Var8 = this.w;
                tz6Var8.getClass();
                tz6Var8.l(null, ap1Var4);
                if (vr4Var != vr4Var2 || f32 <= 1.0f || lt0Var == lt0.U) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.c.w || z) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z) {
                    f8 = this.g.g;
                    f10 = f7 / 2.0f;
                    if (f8 > f10) {
                        f8 = f10;
                    }
                } else if (z2) {
                    f8 = gn1.d * f36;
                } else {
                    f8 = f7 / 2.0f;
                }
                float f44 = f8;
                float f45 = iMin4;
                float f46 = iMin5;
                if (z2) {
                    f9 = gn1.e;
                } else {
                    f9 = 0.0f;
                }
                this.m = y(1.0f, 0.0f, 1.0f, 0.0f, f45, f46, f44, f9, f43, f7);
            } else {
                i2 = i21;
                f5 = i18;
                f42 /= 2.0f;
            }
            f6 = f5 - f42;
            i3 = ln4.i(f6);
            iOrdinal = vr4Var.ordinal();
            if (iOrdinal != 0) {
                int i26 = i19;
                long j6 = ((long) ((i10 - i20) - i26)) << 32;
                long j7 = ((long) i3) & 4294967295L;
                ap1Var3.b = j6 | j7;
                ap1Var4.b = j7 | (((long) ((i10 + i23) + i26)) << 32);
            } else if (iOrdinal != 1) {
                int i27 = i10 + i23;
                long j8 = ((long) i3) & 4294967295L;
                ap1Var3.b = (((long) i27) << 32) | j8;
                ap1Var4.b = j8 | (((long) (i27 + i20)) << 32);
            } else if (iOrdinal == 2) {
                ev2.m();
                return;
            } else {
                long j9 = ((long) i3) & 4294967295L;
                ap1Var4.b = (((long) (i10 - i2)) << 32) | j9;
                ap1Var3.b = (((long) (i10 - (i20 + i2))) << 32) | j9;
            }
            int iMin6 = Math.min(i10, Math.min((int) (ap1Var3.b >> 32), (int) (ap1Var4.b >> 32)));
            int iMin7 = Math.min(i18, Math.min((int) (ap1Var3.b & 4294967295L), (int) (ap1Var4.b & 4294967295L)));
            int iMax3 = Math.max(i10 + i23, Math.max(((int) (ap1Var3.b >> 32)) + i20, ((int) (ap1Var4.b >> 32)) + i2));
            int iMax4 = Math.max(ln4.i(f34) + i18, Math.max(((int) (ap1Var3.b & 4294967295L)) + i22, ((int) (ap1Var4.b & 4294967295L)) + i22));
            float f47 = iMax3 - iMin6;
            f7 = iMax4 - iMin7;
            tz6 tz6Var9 = this.u;
            tz6Var9.getClass();
            tz6Var9.l(null, ap1Var3);
            tz6 tz6Var10 = this.w;
            tz6Var10.getClass();
            tz6Var10.l(null, ap1Var4);
            if (vr4Var != vr4Var2) {
                z = false;
            } else {
                z = false;
            }
            if (this.c.w) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (z) {
                f8 = this.g.g;
                f10 = f7 / 2.0f;
                if (f8 > f10) {
                    f8 = f10;
                }
            } else if (z2) {
                f8 = gn1.d * f36;
            } else {
                f8 = f7 / 2.0f;
            }
            float f48 = f8;
            float f49 = iMin6;
            float f410 = iMin7;
            if (z2) {
                f9 = gn1.e;
            } else {
                f9 = 0.0f;
            }
            this.m = y(1.0f, 0.0f, 1.0f, 0.0f, f49, f410, f48, f9, f47, f7);
        }
        this.J = true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    public final void b(float f) {
        Context context = this.a;
        float fK = xq7.k(context, 32);
        float fJ = xq7.j(38.0f, context);
        vd6 vd6Var = this.c;
        float fMax = vd6Var.i;
        float f2 = this.b.g - vd6Var.g;
        int iOrdinal = this.K.ordinal();
        if (iOrdinal == 0) {
            fMax = Math.max(fMax, Math.max(f2, fJ));
        } else if (iOrdinal == 1) {
            fMax = fK;
        } else if (iOrdinal != 2) {
            ev2.m();
            return;
        } else if (fMax < fK) {
            fMax = fK;
        }
        this.n = fMax;
        if (fMax <= fK) {
            fK = fMax;
        }
        this.o = fK;
        z(fMax, fK);
        float f3 = this.t;
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.k = x(this.e, (2.0f * this.n) + f3 + f, this.K == mt0.V ? 16.0f : 8.0f);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(kj1 kj1Var, ij1 ij1Var, sp1 sp1Var) {
        dd0 dd0Var;
        float f;
        if (sp1Var instanceof dd0) {
            dd0Var = (dd0) sp1Var;
            int i = dd0Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                dd0Var.Z = i - Integer.MIN_VALUE;
            } else {
                dd0Var = new dd0(this, sp1Var);
            }
        } else {
            dd0Var = new dd0(this, sp1Var);
        }
        Object objA = dd0Var.X;
        int i2 = dd0Var.Z;
        if (i2 == 0) {
            fy9.e(objA);
            float fK = xq7.k(this.a, 24);
            if (this.K == mt0.V) {
                f = fK;
            } else {
                f = this.g.j;
                if (f < fK) {
                    f = fK;
                }
            }
            z(f, fK);
            ch5 ch5VarH = h();
            int i3 = this.e - ln4.i(((Number) ch5VarH.U).floatValue() + ((Number) ch5VarH.V).floatValue());
            ij1 ij1Var2 = new ij1(-2129945597, true, new f9(ij1Var, 2, (byte) 0));
            dd0Var.Z = 1;
            objA = kj1Var.a(i3, ij1Var2, dd0Var);
            Object obj = hr1.U;
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objA);
        }
        long j = ((tx3) objA).a;
        this.k = x((int) (j >> 32), (int) (j & 4294967295L), 12.0f);
        return mm7.a;
    }

    public final void d(int i, int i2) {
        float f;
        Context context = this.a;
        float fJ = xq7.j(38.0f, context);
        ch5 ch5VarH = h();
        float fFloatValue = ((Number) ch5VarH.V).floatValue() + ((Number) ch5VarH.U).floatValue();
        if (this.K == mt0.V) {
            f = fJ;
        } else {
            f = this.g.j;
            float fK = xq7.k(context, 16);
            if (f < fK) {
                f = fK;
            }
        }
        float f2 = this.e - fFloatValue;
        float f3 = f2 - (fJ * 2.0f);
        float f4 = i;
        if (f4 > f3) {
            fJ /= 2.0f;
            f3 = f2 - (fJ * 2.0f);
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        z(f, fJ);
        this.k = x((fJ * 2.0f) + xu9.b(f4, 0.0f, f3), (2.0f * f) + i2, 12.0f);
    }

    public final void e() {
        bn0 bn0Var = this.k;
        float f = this.H;
        t0 t0Var = rz5.V;
        float fC = ((t0Var.c() * 0.2f) + 0.6f) * f;
        float fC2 = ((t0Var.c() * 0.15f) + 1.1f) * this.H;
        float f2 = bn0Var.a;
        float f3 = bn0Var.b;
        float f4 = bn0Var.c;
        float f5 = bn0Var.d;
        float f6 = bn0Var.e - fC;
        float f7 = bn0Var.f;
        float f8 = bn0Var.g;
        float f9 = gn1.a;
        this.j = y(f2, f3, f4, f5, f6, f7, f8, 0.6f, (fC * 2.0f) + bn0Var.i, bn0Var.j + fC2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    public final void f(zz0 zz0Var) {
        int iOrdinal;
        float f;
        float fC;
        float f2;
        float fC2;
        float fC3;
        float f3;
        float f4;
        bn0 bn0VarY;
        zz0Var.getClass();
        int iOrdinal2 = this.K.ordinal();
        if (iOrdinal2 == 0) {
            iOrdinal = this.O.ordinal();
            if (iOrdinal != 0) {
                f = this.H;
                fC = (rz5.V.c() * 0.25f) + 0.25f;
            } else if (iOrdinal == 1) {
                f2 = this.H;
                fC2 = rz5.V.c() * 0.2f;
                f4 = (fC2 + 0.5f) * f2;
            } else {
                if (iOrdinal == 2 && iOrdinal != 3) {
                    ev2.m();
                    return;
                }
                f = this.H;
                fC3 = rz5.V.c() * 0.2f;
                f3 = 0.55f;
                fC = fC3 + f3;
            }
            f4 = fC * f;
        } else if (iOrdinal2 != 1) {
            if (iOrdinal2 != 2) {
                ev2.m();
                return;
            }
            iOrdinal = this.O.ordinal();
            if (iOrdinal != 0) {
                f = this.H;
                fC = (rz5.V.c() * 0.25f) + 0.25f;
            } else if (iOrdinal == 1) {
                if (iOrdinal == 2) {
                }
                f = this.H;
                fC3 = rz5.V.c() * 0.2f;
                f3 = 0.55f;
                fC = fC3 + f3;
            } else {
                f2 = this.H;
                fC2 = rz5.V.c() * 0.2f;
                f4 = (fC2 + 0.5f) * f2;
            }
            f4 = fC * f;
        } else {
            int iOrdinal3 = this.O.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 == 1) {
                    f = this.H;
                    fC3 = rz5.V.c() * 0.25f;
                    f3 = 0.65f;
                } else if (iOrdinal3 != 2 && iOrdinal3 != 3) {
                    ev2.m();
                    return;
                } else {
                    f = this.H;
                    fC3 = rz5.V.c() * 0.28f;
                    f3 = 0.72f;
                }
                fC = fC3 + f3;
                f4 = fC * f;
            } else {
                f2 = this.H;
                fC2 = rz5.V.c() * 0.25f;
                f4 = (fC2 + 0.5f) * f2;
            }
        }
        vd6 vd6Var = this.c;
        float f5 = vd6Var.q ? 0.4f : 1.0f;
        bn0 bn0Var = this.h;
        bn0 bn0Var2 = vd6Var.u == te1.W ? this.m : bn0Var;
        if (zz0Var instanceof xz0) {
            float f6 = bn0Var.e;
            float f7 = bn0Var.f;
            float f8 = 0.2f * f4;
            float f9 = f6 - f8;
            float f10 = f7 - f4;
            bn0VarY = y(f5, 0.0f, 0.0f, 0.0f, f9, f10, bn0Var.g + f4, 0.0f, ((f6 + bn0Var.i) + f8) - f9, (f7 + bn0Var.j) - f10);
        } else if (w()) {
            float f11 = bn0Var.e;
            float f12 = f11 - f4;
            float f13 = bn0Var.f;
            float f14 = f13 - f4;
            bn0VarY = y(f5, 0.0f, 0.0f, 0.0f, f12, f14, bn0Var.g + f4, 0.0f, ((f11 + bn0Var.i) + f4) - f12, ((f13 + bn0Var.j) + f4) - f14);
        } else {
            if (cd0.b[this.c.n.ordinal()] == 3) {
                float f15 = bn0Var.e;
                float f16 = bn0Var.f;
                float f17 = f15 - 0.0f;
                float f18 = f16 - (f4 / 3.0f);
                bn0VarY = y(f5, 0.0f, 0.0f, 0.0f, f17, f18, bn0Var.g + f4, 0.0f, ((f15 + bn0Var.i) + 0.0f) - f17, (f16 + bn0Var2.j) - f18);
            } else {
                float f19 = bn0Var.e;
                float f20 = bn0Var.f;
                float f21 = f19 - f4;
                float f22 = f20 - f4;
                bn0VarY = y(f5, 0.0f, 0.0f, 0.0f, f21, f22, bn0Var.g + f4, 0.0f, ((f19 + bn0Var.i) + f4) - f21, (f20 + bn0Var2.j) - f22);
            }
        }
        this.f = bn0VarY;
    }

    public final void g(zz0 zz0Var) {
        bn0 bn0VarY;
        int iOrdinal;
        float f;
        float fC;
        float fC2;
        bn0 bn0VarY2;
        zz0Var.getClass();
        bn0 bn0Var = this.g;
        bn0 bn0Var2 = this.m;
        if (w()) {
            float f2 = this.H;
            float f3 = 0.2f * f2;
            if (zz0Var instanceof xz0) {
                float f4 = bn0Var2.e;
                float f5 = f4 - f3;
                float f6 = bn0Var2.f;
                float f7 = f6 - f3;
                bn0VarY2 = y(1.0f, 2.0f, 1.0f, 1.0f, f5, f7, bn0Var2.g + f2, bn0Var2.h, ((f4 + bn0Var2.i) + f3) - f5, ((f6 + bn0Var2.j) + f3) - f7);
            } else {
                float f8 = bn0Var2.f;
                float fB = uq1.b(bn0Var.f, f8, 0.8f, f8);
                float f9 = bn0Var2.j;
                float f10 = f9 - ((f9 - bn0Var.j) * 0.8f);
                float f11 = this.c.q ? 0.4f : 1.0f;
                float f12 = bn0Var2.e;
                float f13 = f12 - f3;
                bn0VarY2 = y(f11, 2.0f, 1.0f, 1.0f, f13, fB, bn0Var.g + f2, 0.0f, ((f12 + bn0Var2.i) + f3) - f13, (f10 + fB) - fB);
            }
            this.l = bn0VarY2;
            return;
        }
        if (zz0Var.equals(wz0.a) || zz0Var.equals(yz0.a)) {
            float f14 = this.H;
            float f15 = bn0Var2.e;
            float fB2 = uq1.b(bn0Var.e, f15, 0.8f, f15);
            float f16 = bn0Var2.i;
            float f17 = f16 - ((f16 - bn0Var.i) * 0.8f);
            float f18 = bn0Var.f;
            float f19 = f18 - (0.2f * f14);
            bn0VarY = y(this.c.q ? 0.4f : 1.0f, 2.0f, 1.0f, 1.0f, fB2, f19, bn0Var.g + f14, 0.0f, (f17 + fB2) - fB2, (f18 + bn0Var2.j) - f19);
        } else {
            if (!(zz0Var instanceof xz0)) {
                ev2.m();
                return;
            }
            int iOrdinal2 = this.c.n.ordinal();
            float f20 = 0.5f;
            if (iOrdinal2 == 0) {
                float fK = this.O == g70.X ? xq7.k(this.a, 8) : 0.0f;
                int iOrdinal3 = this.K.ordinal();
                if (iOrdinal3 == 0) {
                    iOrdinal = this.O.ordinal();
                    if (iOrdinal != 0 || iOrdinal == 1) {
                        f = this.H;
                        fC = (rz5.V.c() * 0.2f) + 0.25f;
                    } else {
                        if (iOrdinal != 2 && iOrdinal != 3) {
                            ev2.m();
                            return;
                        }
                        f = this.H;
                        fC2 = rz5.V.c() * 0.2f;
                        f20 = 0.55f;
                        fC = fC2 + f20;
                    }
                } else {
                    if (iOrdinal3 != 1) {
                        if (iOrdinal3 != 2) {
                            ev2.m();
                            return;
                        }
                        iOrdinal = this.O.ordinal();
                        if (iOrdinal != 0) {
                        }
                        f = this.H;
                        fC = (rz5.V.c() * 0.2f) + 0.25f;
                    } else {
                        int iOrdinal4 = this.O.ordinal();
                        if (iOrdinal4 == 0 || iOrdinal4 == 1) {
                            f = this.H;
                            fC2 = rz5.V.c() * 0.25f;
                        } else if (iOrdinal4 != 2 && iOrdinal4 != 3) {
                            ev2.m();
                            return;
                        } else {
                            f = this.H;
                            fC2 = rz5.V.c() * 0.28f;
                            f20 = 0.72f;
                        }
                    }
                    fC = fC2 + f20;
                }
                float f21 = fC * f;
                float f22 = this.H;
                float fC3 = (rz5.V.c() * 2.0f * f22) + f22;
                float f23 = bn0Var2.i;
                float f24 = f23 - ((fC3 + fK) * 2.0f);
                float fX = uq1.x(f23, f24, 2.0f, bn0Var2.e);
                float f25 = bn0Var2.f;
                float f26 = f25 - f21;
                bn0VarY = y(1.0f, 2.0f, 1.0f, 1.0f, fX, f26, bn0Var2.g + f21, bn0Var2.h, (f24 + fX) - fX, (f25 + bn0Var2.j) - f26);
            } else if (iOrdinal2 == 1) {
                float f27 = bn0Var2.e;
                float f28 = this.H;
                float f29 = 0.5f * f28;
                float f30 = f27 - f29;
                float f31 = bn0Var2.f;
                float f32 = f31 - f29;
                bn0VarY = y(1.0f, 2.0f, 1.0f, 1.0f, f30, f32, bn0Var2.g + f28, bn0Var2.h, (bn0Var2.i + f30) - f30, (f31 + bn0Var2.j) - f32);
            } else {
                if (iOrdinal2 != 2) {
                    ev2.m();
                    return;
                }
                float f33 = bn0Var2.e;
                float f34 = this.H;
                float f35 = 0.5f * f34;
                float f36 = f35 + f33;
                float f37 = bn0Var2.f;
                float f38 = f37 - f35;
                bn0VarY = y(1.0f, 2.0f, 1.0f, 1.0f, f36, f38, bn0Var2.g + f34, bn0Var2.h, (bn0Var2.i + f36) - f36, (f37 + bn0Var2.j) - f38);
            }
        }
        this.l = bn0VarY;
    }

    public final ch5 h() {
        float f = this.G;
        Context context = this.a;
        float fB = xu9.b(f, xq7.k(context, 12), xq7.k(context, 18));
        int iOrdinal = this.c.z.ordinal();
        if (iOrdinal == 0) {
            return new ch5(Float.valueOf(fB), Float.valueOf(fB));
        }
        if (iOrdinal == 1) {
            return new ch5(Float.valueOf(xq7.k(context, 12) + G()), Float.valueOf(fB));
        }
        if (iOrdinal != 2) {
            ev2.m();
            return null;
        }
        return new ch5(Float.valueOf(fB), Float.valueOf(xq7.k(context, 12) + G()));
    }

    public final mt0 i() {
        return this.K;
    }

    public final int j() {
        t().getClass();
        return (int) ((1.0f + this.N) * 380.0f);
    }

    public final bn0 k() {
        return this.h;
    }

    public final int l() {
        t().getClass();
        return (int) ((1.0f + this.N) * 340.0f);
    }

    public final int m() {
        t().getClass();
        return (int) ((1.0f + this.N) * 400.0f);
    }

    public final int n() {
        t().getClass();
        return (int) ((1.0f + this.N) * 250.0f);
    }

    public final int o() {
        t().getClass();
        return (int) ((1.0f + this.N) * 180.0f);
    }

    public final int p() {
        t().getClass();
        return (int) ((1.0f + this.N) * 320.0f);
    }

    public final int q() {
        t().getClass();
        return (int) ((1.0f + this.N) * 280.0f);
    }

    public final bn0 r() {
        return this.k;
    }

    public final bn0 s() {
        return this.m;
    }

    public final qt0 t() {
        qt0 qt0Var = vm0.a;
        cm cmVar = this.M;
        cmVar.getClass();
        return cmVar == cm.U ? vm0.a : vm0.b;
    }

    public final boolean u() {
        return this.Q;
    }

    public final vd6 v() {
        return this.c;
    }

    public final boolean w() {
        return this.c.z != yj0.U;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x008f  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:66:0x010a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0114  */
    /* JADX WARN: Code duplicated, block: B:71:0x0116  */
    /* JADX WARN: Code duplicated, block: B:72:0x011b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x0137  */
    /* JADX WARN: Code duplicated, block: B:79:0x015f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0162  */
    public final bn0 x(float f, float f2, float f3) {
        float f4;
        float fB;
        float f5;
        yj0 yj0Var;
        yj0 yj0Var2;
        Context context;
        float fI;
        yj0 yj0Var3;
        yj0 yj0Var4;
        float fK;
        int i;
        int i2;
        float fK2;
        float f6;
        vd6 vd6Var;
        float f7;
        float fMin;
        float fMax;
        float fB2;
        float f8;
        float f9;
        float f10;
        float fMin2;
        float f11;
        float f12;
        float f13 = this.e;
        ch5 ch5VarH = h();
        float fFloatValue = ((Number) ch5VarH.U).floatValue();
        float fFloatValue2 = ((Number) ch5VarH.V).floatValue();
        float f14 = (f13 - fFloatValue) - fFloatValue2;
        if (f14 < 0.0f) {
            f14 = 0.0f;
        }
        mt0 mt0Var = this.K;
        mt0 mt0Var2 = mt0.V;
        boolean z = mt0Var != mt0Var2;
        bn0 bn0Var = this.g;
        float f15 = bn0Var.e;
        float f16 = bn0Var.i;
        float f17 = f15 + f16;
        if (z) {
            if (f >= f16) {
                f16 = f;
            }
            f4 = bn0Var.j;
            if (f2 >= f4) {
            }
            fB = xu9.b(f16, 0.0f, f14);
            f5 = f14 - fB;
            yj0Var = this.c.z;
            yj0Var2 = yj0.V;
            context = this.a;
            if (yj0Var != yj0Var2) {
                if (yj0Var == yj0.W) {
                    fFloatValue = (f13 - fFloatValue2) - fB;
                } else if (f5 < xq7.k(context, 24)) {
                    fFloatValue += f5 / 2.0f;
                } else {
                    fFloatValue = xu9.b(((this.g.i / 2.0f) + f15) - (fB / 2.0f), fFloatValue, (f13 - fFloatValue2) - fB);
                }
            }
            if (z) {
                if (fFloatValue <= f15) {
                    f15 = fFloatValue;
                }
                f12 = f17 - fB;
                if (f15 < f12) {
                    fFloatValue = f12;
                } else {
                    fFloatValue = f15;
                }
            }
            fI = ln4.i(fFloatValue);
            yj0Var3 = this.c.z;
            yj0Var4 = yj0.U;
            if (yj0Var3 != yj0Var4) {
                if (this.K != mt0Var2) {
                    f6 = this.g.f;
                } else {
                    fK = xq7.k(context, 16);
                    vd6 vd6Var2 = this.c;
                    i = vd6Var2.g + vd6Var2.i;
                    i2 = this.b.g;
                    if (i <= i2) {
                        fK2 = i2;
                    } else {
                        fK2 = i;
                    }
                }
                vd6Var = this.c;
                if (vd6Var.l) {
                    fB2 = vd6Var.m;
                } else if (vd6Var.z != yj0Var4) {
                    fB2 = xu9.b(this.b.l - f6, xq7.k(context, 24), xq7.k(context, 64));
                } else if (this.K == mt0Var2) {
                    sd6 sd6Var = this.b;
                    f7 = sd6Var.l;
                    float f18 = this.d + fI;
                    fMin = Math.min(f18, sd6Var.e - (f18 + fB));
                    if (fMin < f7) {
                        fMax = Math.max(fMin, f6);
                    } else {
                        fMax = f6;
                    }
                    float fMax2 = Math.max(this.g.g, xq7.k(context, 24));
                    fB2 = xu9.b(f7 - fMax, fMax2, Math.max(fMax2, xq7.k(context, 64)));
                } else if (this.I == u15.W) {
                    float f19 = this.b.l;
                    bn0 bn0Var2 = this.g;
                    f8 = f19 - bn0Var2.f;
                    f9 = bn0Var2.g;
                    if (f8 < f9) {
                        f8 = f9;
                    }
                    fB2 = xq7.k(context, 64);
                    if (f8 <= fB2) {
                        fB2 = f8;
                    }
                } else {
                    fB2 = this.g.g;
                }
                f10 = fB2 * 0.974f;
                fMin2 = Math.min(fB, f4) / 2.0f;
                if (f10 > fMin2) {
                    f11 = fMin2;
                } else {
                    f11 = f10;
                }
                float f20 = gn1.a;
                return y(1.0f, f3, 1.0f, 0.8f, fI, f6, f11, 0.6f, fB, f4);
            }
            int i3 = this.b.g;
            fK = i3 >= 0 ? i3 : 0;
            fK2 = xq7.k(context, 16);
            f6 = fK2 + fK;
            vd6Var = this.c;
            if (vd6Var.l) {
                fB2 = vd6Var.m;
            } else if (vd6Var.z != yj0Var4) {
                fB2 = xu9.b(this.b.l - f6, xq7.k(context, 24), xq7.k(context, 64));
            } else if (this.K == mt0Var2) {
                sd6 sd6Var2 = this.b;
                f7 = sd6Var2.l;
                float f110 = this.d + fI;
                fMin = Math.min(f110, sd6Var2.e - (f110 + fB));
                if (fMin < f7) {
                    fMax = Math.max(fMin, f6);
                } else {
                    fMax = f6;
                }
                float fMax3 = Math.max(this.g.g, xq7.k(context, 24));
                fB2 = xu9.b(f7 - fMax, fMax3, Math.max(fMax3, xq7.k(context, 64)));
            } else if (this.I == u15.W) {
                float f111 = this.b.l;
                bn0 bn0Var3 = this.g;
                f8 = f111 - bn0Var3.f;
                f9 = bn0Var3.g;
                if (f8 < f9) {
                    f8 = f9;
                }
                fB2 = xq7.k(context, 64);
                if (f8 <= fB2) {
                    fB2 = f8;
                }
            } else {
                fB2 = this.g.g;
            }
            f10 = fB2 * 0.974f;
            fMin2 = Math.min(fB, f4) / 2.0f;
            if (f10 > fMin2) {
                f11 = fMin2;
            } else {
                f11 = f10;
            }
            float f21 = gn1.a;
            return y(1.0f, f3, 1.0f, 0.8f, fI, f6, f11, 0.6f, fB, f4);
        }
        f16 = f;
        f4 = f2;
        fB = xu9.b(f16, 0.0f, f14);
        f5 = f14 - fB;
        yj0Var = this.c.z;
        yj0Var2 = yj0.V;
        context = this.a;
        if (yj0Var != yj0Var2) {
            if (yj0Var == yj0.W) {
                fFloatValue = (f13 - fFloatValue2) - fB;
            } else if (f5 < xq7.k(context, 24)) {
                fFloatValue += f5 / 2.0f;
            } else {
                fFloatValue = xu9.b(((this.g.i / 2.0f) + f15) - (fB / 2.0f), fFloatValue, (f13 - fFloatValue2) - fB);
            }
        }
        if (z) {
            if (fFloatValue <= f15) {
                f15 = fFloatValue;
            }
            f12 = f17 - fB;
            if (f15 < f12) {
                fFloatValue = f12;
            } else {
                fFloatValue = f15;
            }
        }
        fI = ln4.i(fFloatValue);
        yj0Var3 = this.c.z;
        yj0Var4 = yj0.U;
        if (yj0Var3 != yj0Var4) {
            if (this.K != mt0Var2) {
                f6 = this.g.f;
            } else {
                fK = xq7.k(context, 16);
                vd6 vd6Var3 = this.c;
                i = vd6Var3.g + vd6Var3.i;
                i2 = this.b.g;
                if (i <= i2) {
                    fK2 = i2;
                } else {
                    fK2 = i;
                }
            }
            vd6Var = this.c;
            if (vd6Var.l) {
                fB2 = vd6Var.m;
            } else if (vd6Var.z != yj0Var4) {
                fB2 = xu9.b(this.b.l - f6, xq7.k(context, 24), xq7.k(context, 64));
            } else if (this.K == mt0Var2) {
                sd6 sd6Var3 = this.b;
                f7 = sd6Var3.l;
                float f112 = this.d + fI;
                fMin = Math.min(f112, sd6Var3.e - (f112 + fB));
                if (fMin < f7) {
                    fMax = Math.max(fMin, f6);
                } else {
                    fMax = f6;
                }
                float fMax4 = Math.max(this.g.g, xq7.k(context, 24));
                fB2 = xu9.b(f7 - fMax, fMax4, Math.max(fMax4, xq7.k(context, 64)));
            } else if (this.I == u15.W) {
                float f113 = this.b.l;
                bn0 bn0Var4 = this.g;
                f8 = f113 - bn0Var4.f;
                f9 = bn0Var4.g;
                if (f8 < f9) {
                    f8 = f9;
                }
                fB2 = xq7.k(context, 64);
                if (f8 <= fB2) {
                    fB2 = f8;
                }
            } else {
                fB2 = this.g.g;
            }
            f10 = fB2 * 0.974f;
            fMin2 = Math.min(fB, f4) / 2.0f;
            if (f10 > fMin2) {
                f11 = fMin2;
            } else {
                f11 = f10;
            }
            float f22 = gn1.a;
            return y(1.0f, f3, 1.0f, 0.8f, fI, f6, f11, 0.6f, fB, f4);
        }
        int i4 = this.b.g;
        fK = i4 >= 0 ? i4 : 0;
        fK2 = xq7.k(context, 16);
        f6 = fK2 + fK;
        vd6Var = this.c;
        if (vd6Var.l) {
            fB2 = vd6Var.m;
        } else if (vd6Var.z != yj0Var4) {
            fB2 = xu9.b(this.b.l - f6, xq7.k(context, 24), xq7.k(context, 64));
        } else if (this.K == mt0Var2) {
            sd6 sd6Var4 = this.b;
            f7 = sd6Var4.l;
            float f114 = this.d + fI;
            fMin = Math.min(f114, sd6Var4.e - (f114 + fB));
            if (fMin < f7) {
                fMax = Math.max(fMin, f6);
            } else {
                fMax = f6;
            }
            float fMax5 = Math.max(this.g.g, xq7.k(context, 24));
            fB2 = xu9.b(f7 - fMax, fMax5, Math.max(fMax5, xq7.k(context, 64)));
        } else if (this.I == u15.W) {
            float f115 = this.b.l;
            bn0 bn0Var5 = this.g;
            f8 = f115 - bn0Var5.f;
            f9 = bn0Var5.g;
            if (f8 < f9) {
                f8 = f9;
            }
            fB2 = xq7.k(context, 64);
            if (f8 <= fB2) {
                fB2 = f8;
            }
        } else {
            fB2 = this.g.g;
        }
        f10 = fB2 * 0.974f;
        fMin2 = Math.min(fB, f4) / 2.0f;
        if (f10 > fMin2) {
            f11 = fMin2;
        } else {
            f11 = f10;
        }
        float f23 = gn1.a;
        return y(1.0f, f3, 1.0f, 0.8f, fI, f6, f11, 0.6f, fB, f4);
    }

    public final void z(float f, float f2) {
        this.p = f;
        this.q = f2;
        Context context = this.a;
        this.r = xq7.N(f, context);
        this.s = xq7.N(f2, context);
    }
}
