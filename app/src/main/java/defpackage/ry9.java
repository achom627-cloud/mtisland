package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ry9 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final y86 a(float[] fArr, oq1 oq1Var, List list, float f, float f2) {
        float f3;
        int i;
        List listK;
        ms1 ms1VarA;
        oq1 oq1Var2;
        float f4 = 1.0f;
        Float fValueOf = Float.valueOf(1.0f);
        y86 y86Var = null;
        if (fArr.length < 6) {
            ev2.o("Polygons must have at least 3 vertices");
            return null;
        }
        int i2 = 2;
        int i3 = 1;
        if (fArr.length % 2 == 1) {
            ev2.o("The vertices array should have even size");
            return null;
        }
        if (list != null && list.size() * 2 != fArr.length) {
            ev2.o("perVertexRounding list should be either null or the same size as the number of vertices (vertices.size / 2)");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = fArr.length / 2;
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        while (i5 < length) {
            oq1 oq1Var3 = (list == null || (oq1Var2 = (oq1) list.get(i5)) == null) ? oq1Var : oq1Var2;
            int i6 = (((i5 + length) - 1) % length) * 2;
            int i7 = i5 + 1;
            int i8 = (i7 % length) * 2;
            int i9 = i5 * 2;
            arrayList2.add(new q86(f13.a(fArr[i6], fArr[i6 + 1]), f13.a(fArr[i9], fArr[i9 + 1]), f13.a(fArr[i8], fArr[i8 + 1]), oq1Var3));
            i5 = i7;
            f4 = f4;
        }
        float f5 = f4;
        ox3 ox3VarI = xu9.i(0, length);
        ArrayList arrayList3 = new ArrayList(ye1.r(ox3VarI, 10));
        Iterator it = ox3VarI.iterator();
        while (true) {
            f3 = 0.0f;
            if (!((nx3) it).X) {
                break;
            }
            int iNextInt = ((m91) it).nextInt();
            int i10 = (iNextInt + 1) % length;
            float f6 = ((q86) arrayList2.get(iNextInt)).h + ((q86) arrayList2.get(i10)).h;
            float fC = ((q86) arrayList2.get(i10)).c() + ((q86) arrayList2.get(iNextInt)).c();
            int i11 = iNextInt * 2;
            float f7 = fArr[i11];
            float f8 = fArr[i11 + 1];
            int i12 = i10 * 2;
            float f9 = f7 - fArr[i12];
            float f10 = f8 - fArr[i12 + 1];
            float f11 = qq7.b;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f9 * f9));
            arrayList3.add(f6 > fSqrt ? new ch5(Float.valueOf(fSqrt / f6), Float.valueOf(0.0f)) : fC > fSqrt ? new ch5(fValueOf, Float.valueOf((fSqrt - f6) / (fC - f6))) : new ch5(fValueOf, fValueOf));
        }
        for (int i13 = 0; i13 < length; i13 = i + 1) {
            float[] fArrCopyOf = new float[i2];
            int i14 = i4;
            int i15 = i14;
            while (i14 < i2) {
                y86 y86Var2 = y86Var;
                ch5 ch5Var = (ch5) arrayList3.get((((i13 + length) - 1) + i14) % length);
                int i16 = i4;
                float f12 = f3;
                int i17 = i2;
                float fB = uq1.b(((q86) arrayList2.get(i13)).c(), ((q86) arrayList2.get(i13)).h, ((Number) ch5Var.V).floatValue(), ((q86) arrayList2.get(i13)).h * ((Number) ch5Var.U).floatValue());
                int i18 = i15 + 1;
                if (fArrCopyOf.length < i18) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, Math.max(i18, (fArrCopyOf.length * 3) / 2));
                }
                fArrCopyOf[i15] = fB;
                i14++;
                f3 = f12;
                i15 = i18;
                i4 = i16;
                y86Var = y86Var2;
                i2 = i17;
            }
            int i19 = i2;
            y86 y86Var3 = y86Var;
            int i20 = i4;
            float f13 = f3;
            q86 q86Var = (q86) arrayList2.get(i13);
            if (i15 <= 0) {
                ev2.j("Index must be between 0 and size");
                return y86Var3;
            }
            float f14 = fArrCopyOf[i20];
            if (i3 >= i15) {
                ev2.j("Index must be between 0 and size");
                return y86Var3;
            }
            float f15 = fArrCopyOf[i3];
            long j = q86Var.e;
            long j2 = q86Var.d;
            int i21 = i3;
            float f16 = q86Var.f;
            ArrayList arrayList4 = arrayList;
            long j3 = q86Var.b;
            float fMin = Math.min(f14, f15);
            float f17 = q86Var.h;
            if (f17 < 1.0E-4f || fMin < 1.0E-4f || f16 < 1.0E-4f) {
                i = i13;
                q86Var.i = j3;
                float fE = xf9.e(j3);
                float f18 = xf9.f(j3);
                float fE2 = xf9.e(j3);
                float f19 = xf9.f(j3);
                listK = qz8.k(m79.a(fE, f18, qq7.b(fE, fE2, 0.33333334f), qq7.b(f18, f19, 0.33333334f), qq7.b(fE, fE2, 0.6666667f), qq7.b(f18, f19, 0.6666667f), fE2, f19));
            } else {
                float fMin2 = Math.min(fMin, f17);
                float fA = q86Var.a(f14);
                float fA2 = q86Var.a(f15);
                float f20 = (f16 * fMin2) / f17;
                float f21 = qq7.b;
                int i22 = i13;
                float fSqrt2 = (float) Math.sqrt((fMin2 * fMin2) + (f20 * f20));
                long jA = xf9.a(2.0f, xf9.h(j2, j));
                float fC2 = xf9.c(jA);
                if (fC2 <= f13) {
                    ev2.o("Can't get the direction of a 0-length vector");
                    return y86Var3;
                }
                q86Var.i = xf9.h(j3, xf9.i(fSqrt2, xf9.a(fC2, jA)));
                long jH = xf9.h(j3, xf9.i(fMin2, j2));
                long jH2 = xf9.h(j3, xf9.i(fMin2, j));
                ms1 ms1VarB = q86.b(fMin2, fA, q86Var.b, q86Var.a, jH, jH2, q86Var.i, f20);
                ms1 ms1VarB2 = q86.b(fMin2, fA2, q86Var.b, q86Var.c, jH2, jH, q86Var.i, f20);
                float fA3 = ms1VarB2.a();
                float fB2 = ms1VarB2.b();
                float[] fArr2 = ms1VarB2.a;
                ms1 ms1VarA2 = m79.a(fA3, fB2, fArr2[4], fArr2[5], fArr2[i19], fArr2[3], fArr2[i20], fArr2[i21]);
                float fE3 = xf9.e(q86Var.i);
                float f22 = xf9.f(q86Var.i);
                float fA4 = ms1VarB.a();
                float fB3 = ms1VarB.b();
                float[] fArr3 = ms1VarA2.a;
                float f23 = fArr3[i20];
                float f24 = fArr3[i21];
                float f25 = fA4 - fE3;
                float f26 = fB3 - f22;
                long jA2 = qq7.a(f25, f26);
                float f27 = f23 - fE3;
                float f28 = f24 - f22;
                i = i22;
                long jA3 = qq7.a(f27, f28);
                long jA4 = f13.a(-xf9.f(jA2), xf9.e(jA2));
                long jA5 = f13.a(-xf9.f(jA3), xf9.e(jA3));
                int i23 = (xf9.f(jA4) * f28) + (xf9.e(jA4) * f27) >= f13 ? i21 : i20;
                float fB4 = xf9.b(jA2, jA3);
                if (fB4 > 0.999f) {
                    ms1VarA = m79.a(fA4, fB3, qq7.b(fA4, f23, 0.33333334f), qq7.b(fB3, f24, 0.33333334f), qq7.b(fA4, f23, 0.6666667f), qq7.b(fB3, f24, 0.6666667f), f23, f24);
                } else {
                    float f29 = f5 - fB4;
                    float fSqrt3 = (((((float) Math.sqrt(2.0f * f29)) - ((float) Math.sqrt(f5 - (fB4 * fB4)))) * ((((float) Math.sqrt((f26 * f26) + (f25 * f25))) * 4.0f) / 3.0f)) / f29) * (i23 != 0 ? f5 : -1.0f);
                    ms1VarA = m79.a(fA4, fB3, (xf9.e(jA4) * fSqrt3) + fA4, (xf9.f(jA4) * fSqrt3) + fB3, f23 - (xf9.e(jA5) * fSqrt3), f24 - (xf9.f(jA5) * fSqrt3), f23, f24);
                }
                listK = qz8.l(ms1VarB, ms1VarA, ms1VarA2);
            }
            arrayList4.add(listK);
            f3 = f13;
            arrayList = arrayList4;
            arrayList3 = arrayList3;
            arrayList2 = arrayList2;
            i4 = i20;
            y86Var = y86Var3;
            i3 = i21;
            i2 = i19;
        }
        ArrayList arrayList5 = arrayList;
        int i24 = i2;
        y86 y86Var4 = y86Var;
        int i25 = i3;
        int i26 = i4;
        float f30 = f3;
        ArrayList arrayList6 = new ArrayList();
        int i27 = i26;
        while (i27 < length) {
            int i28 = i27 + 1;
            int i29 = i28 % length;
            int i30 = i27 * 2;
            long jA6 = f13.a(fArr[i30], fArr[i30 + 1]);
            int i31 = (((i27 + length) - 1) % length) * 2;
            long jA7 = f13.a(fArr[i31], fArr[i31 + 1]);
            int i32 = i29 * 2;
            long jA8 = f13.a(fArr[i32], fArr[i32 + 1]);
            float f31 = qq7.b;
            long jG = xf9.g(jA6, jA7);
            long jG2 = xf9.g(jA8, jA6);
            arrayList6.add(new ky2((List) arrayList5.get(i27), (xf9.f(jG2) * xf9.e(jG)) - (xf9.e(jG2) * xf9.f(jG)) > f30 ? i25 : i26));
            float fA5 = ((ms1) df1.P((List) arrayList5.get(i27))).a();
            float fB5 = ((ms1) df1.P((List) arrayList5.get(i27))).b();
            float f32 = ((ms1) df1.F((List) arrayList5.get(i29))).a[i26];
            float f33 = ((ms1) df1.F((List) arrayList5.get(i29))).a[i25];
            arrayList6.add(new ly2(qz8.k(m79.a(fA5, fB5, qq7.b(fA5, f32, 0.33333334f), qq7.b(fB5, f33, 0.33333334f), qq7.b(fA5, f32, 0.6666667f), qq7.b(fB5, f33, 0.6666667f), f32, f33))));
            i27 = i28;
        }
        long jD = (f == Float.MIN_VALUE || f2 == Float.MIN_VALUE) ? d(fArr) : f13.a(f, f2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        if (arrayList6.size() < i24) {
            ev2.o("Polygons must have at least 2 features");
            return y86Var4;
        }
        pd4 pd4VarG = qz8.g();
        int size = arrayList6.size();
        int i33 = i26;
        while (i33 < size) {
            Object obj = arrayList6.get(i33);
            i33++;
            for (ms1 ms1Var : ((ny2) obj).a) {
                pd4VarG.add(Float.valueOf(ms1Var.a[i26]));
                pd4VarG.add(Float.valueOf(ms1Var.a[i25]));
            }
        }
        float[] fArrK0 = df1.k0(qz8.f(pd4VarG));
        if (Float.isNaN(fIntBitsToFloat)) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (d(fArrK0) >> 32));
        }
        if (Float.isNaN(fIntBitsToFloat2)) {
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (d(fArrK0) & 4294967295L));
        }
        return new y86(arrayList6, f13.a(fIntBitsToFloat, fIntBitsToFloat2));
    }

    public static y86 b(int i, float f, float f2, float f3, oq1 oq1Var, List list, int i2) {
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        if ((i2 & 4) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            f3 = 0.0f;
        }
        if ((i2 & 16) != 0) {
            oq1Var = oq1.c;
        }
        if ((i2 & 32) != 0) {
            list = null;
        }
        oq1Var.getClass();
        float[] fArr = new float[i * 2];
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            long jH = xf9.h(qq7.d(f, (qq7.b / i) * 2.0f * i4), f13.a(f2, f3));
            int i5 = i3 + 1;
            fArr[i3] = xf9.e(jH);
            i3 += 2;
            fArr[i5] = xf9.f(jH);
        }
        return a(fArr, oq1Var, list, f2, f3);
    }

    public static /* synthetic */ y86 c(float[] fArr, List list, float f, float f2, int i) {
        oq1 oq1Var = oq1.c;
        if ((i & 8) != 0) {
            f = Float.MIN_VALUE;
        }
        if ((i & 16) != 0) {
            f2 = Float.MIN_VALUE;
        }
        return a(fArr, oq1Var, list, f, f2);
    }

    public static final long d(float[] fArr) {
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        while (i < fArr.length) {
            int i2 = i + 1;
            f += fArr[i];
            i += 2;
            f2 += fArr[i2];
        }
        return f13.a(f / (fArr.length / 2), f2 / (fArr.length / 2));
    }

    public static void e(tz2 tz2Var, aj5 aj5Var) {
        if (tz2Var.z(aj5Var)) {
            return;
        }
        try {
            tz2Var.R(aj5Var, false).close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final void f(tz2 tz2Var, aj5 aj5Var) throws IOException {
        try {
            IOException iOException = null;
            for (aj5 aj5Var2 : tz2Var.E(aj5Var)) {
                try {
                    if (tz2Var.F(aj5Var2).c) {
                        f(tz2Var, aj5Var2);
                    }
                    tz2Var.v(aj5Var2);
                } catch (IOException e) {
                    if (iOException == null) {
                        iOException = e;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final void g(pb1 pb1Var, String str) {
        String string;
        pb1Var.getClass();
        String str2 = "in the polymorphic scope of '" + pb1Var.d() + '\'';
        if (str == null) {
            string = uq1.i('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbO = uq1.o("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            hi0.w(sbO, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbO.append(pb1Var.d());
            sbO.append("' has to be sealed and '@Serializable'.");
            string = sbO.toString();
        }
        throw new xl6(string);
    }
}
