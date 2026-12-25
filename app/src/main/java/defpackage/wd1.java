package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wd1 implements dc1, w90, p37, yl6, k70, b2, dc0, zo1, s95, bs1, zi1 {
    public static final wd1 V = new wd1(1);
    public static final wd1 W = new wd1(2);
    public static final wd1 X = new wd1(3);
    public static final d64 Y = d64.U;
    public static final fc2 Z = new fc2(1.0f, 1.0f);
    public static final wd1 a0 = new wd1(4);
    public static final wd1 b0 = new wd1(5);
    public static final wd1 c0 = new wd1(6);
    public static final wd1 d0 = new wd1(7);
    public static final wd1 e0 = new wd1(8);
    public static final nz7 f0 = new nz7();
    public static final /* synthetic */ wd1 g0 = new wd1(28);
    public final /* synthetic */ int U;

    public /* synthetic */ wd1(int i) {
        this.U = i;
    }

    public static final int n(String str) {
        int length = str.length();
        int lowerCase = 0;
        for (int i = 0; i < length; i++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i));
        }
        return lowerCase;
    }

    public static final int q(int i, long j) {
        int i2 = eh7.b;
        return ((int) (j >> (i * 15))) & 32767;
    }

    public static mt5 r(ed0 ed0Var, float f, dc2 dc2Var) {
        bn0 bn0Var = ed0Var.m;
        float f2 = bn0Var.i;
        float f3 = bn0Var.j;
        if (f2 <= 0.0f || f3 <= 0.0f) {
            return null;
        }
        float fMin = Math.min(32.0f / dc2Var.F0(f3), f / dc2Var.F0(f2));
        ap1 ap1Var = (ap1) ed0Var.v.U.getValue();
        bn0 bn0Var2 = ed0Var.g;
        float fF0 = dc2Var.F0(bn0Var.i) * fMin;
        float fF1 = dc2Var.F0(f3) * fMin;
        nt5 nt5VarS = s(bn0Var, dc2Var, fMin, ap1Var, (o9) ed0Var.z.U.getValue());
        long j = ap1Var.a;
        nt5 nt5VarS2 = s(bn0Var, dc2Var, fMin, (ap1) ed0Var.x.U.getValue(), (o9) ed0Var.B.U.getValue());
        ot5 ot5Var = new ot5(dc2Var.F0(bn0Var2.e - bn0Var.e) * fMin, dc2Var.F0(bn0Var2.f - bn0Var.f) * fMin, dc2Var.F0(bn0Var2.i) * fMin, dc2Var.F0(bn0Var2.j) * fMin);
        int i = (int) (j & 4294967295L);
        float fF2 = dc2Var.F0(Float.intBitsToFloat(i) * 0.46f) * fMin;
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float f4 = gn1.a;
        float fF3 = dc2Var.F0(fIntBitsToFloat * 0.31333333f) * fMin;
        float fIntBitsToFloat2 = Float.intBitsToFloat(i);
        float f5 = gn1.b;
        return new mt5(fF0, fF1, nt5VarS, nt5VarS2, ot5Var, fF2, fF3, dc2Var.F0(fIntBitsToFloat2 * 0.15666667f) * fMin);
    }

    public static final nt5 s(bn0 bn0Var, dc2 dc2Var, float f, ap1 ap1Var, o9 o9Var) {
        float fF0 = dc2Var.F0(((int) (ap1Var.b >> 32)) - bn0Var.e) * f;
        float fF1 = dc2Var.F0(((int) (ap1Var.b & 4294967295L)) - bn0Var.f) * f;
        long j = ap1Var.a;
        float fF2 = dc2Var.F0(Float.intBitsToFloat((int) (j >> 32))) * f;
        int i = (int) (j & 4294967295L);
        float fF3 = dc2Var.F0(Float.intBitsToFloat(i)) * f;
        boolean z = ap1Var.c;
        float fF4 = dc2Var.F0(ap1Var.d) * f;
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float f2 = gn1.a;
        return new nt5(fF0, fF1, fF2, fF3, z, o9Var, fF4, dc2Var.F0(fIntBitsToFloat * 0.68666667f) * f);
    }

    public static mt5 t(ch2 ch2Var, ch2 ch2Var2, float f) {
        float f2 = ch2Var != null ? ((ch2) xu9.e(ch2Var, new ch2(32.0f), x19.e(new ch2(32.0f), new ch2(f)))).U : 32.0f;
        float f3 = ch2Var2 != null ? ((ch2) xu9.e(ch2Var2, new ch2(32.0f), x19.e(new ch2(32.0f), new ch2(f)))).U : 32.0f;
        float fA = gn1.a(f2, f3, 0.5f);
        float fA2 = gn1.a(f3, f2, 0.5f);
        return new mt5(fA + fA2 + 16.0f, 32.0f, u(5.0133333f, 21.973333f, 0.0f, fA, f2, ch2Var != null, ro3.Y), u(5.0133333f, 21.973333f, fA + 16.0f, fA2, f3, ch2Var2 != null, ro3.a0), null, 14.72f, gn1.a * 32.0f, 32.0f * gn1.b);
    }

    public static final nt5 u(float f, float f2, float f3, float f4, float f5, boolean z, b30 b30Var) {
        boolean z2 = ch2.a(f4, f5) > 0;
        if (!z2) {
            b30Var = ro3.Z;
        }
        return new nt5(f3, 0.0f, f4, 32.0f, z, b30Var, (!z2 || z) ? 0.0f : f, f2);
    }

    public static long v(int i, int i2, int i3, int i4) {
        return (((long) (i2 & 32767)) << 15) | ((long) (i & 32767)) | (((long) (i3 & 32767)) << 30) | (((long) (i4 & 32767)) << 45) | Long.MIN_VALUE;
    }

    @Override // defpackage.dc0
    public byte[] a(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // defpackage.w90
    public dc2 b() {
        return Z;
    }

    @Override // defpackage.k70
    public long c(vz vzVar, int i) {
        String str = ((sc7) vzVar.e).a.a.V;
        return faa.a(j6a.b(str, i), j6a.a(str, i));
    }

    @Override // defpackage.w90
    public long d() {
        return 9205357640488583168L;
    }

    @Override // defpackage.zo1
    public long e(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        int i = pb6.a;
        return jFloatToRawIntBits;
    }

    @Override // defpackage.yl6
    public void f(Object obj, OutputStream outputStream) {
        ib3 ib3VarA;
        Map mapA = ((dy4) obj).a();
        es5 es5VarN = gs5.n();
        for (Map.Entry entry : mapA.entrySet()) {
            bs5 bs5Var = (bs5) entry.getKey();
            Object value = entry.getValue();
            String str = bs5Var.a;
            if (value instanceof Boolean) {
                js5 js5VarD = ks5.D();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                js5VarD.c();
                ks5.q((ks5) js5VarD.V, zBooleanValue);
                ib3VarA = js5VarD.a();
            } else if (value instanceof Float) {
                js5 js5VarD2 = ks5.D();
                float fFloatValue = ((Number) value).floatValue();
                js5VarD2.c();
                ks5.r((ks5) js5VarD2.V, fFloatValue);
                ib3VarA = js5VarD2.a();
            } else if (value instanceof Double) {
                js5 js5VarD3 = ks5.D();
                double dDoubleValue = ((Number) value).doubleValue();
                js5VarD3.c();
                ks5.o((ks5) js5VarD3.V, dDoubleValue);
                ib3VarA = js5VarD3.a();
            } else if (value instanceof Integer) {
                js5 js5VarD4 = ks5.D();
                int iIntValue = ((Number) value).intValue();
                js5VarD4.c();
                ks5.s((ks5) js5VarD4.V, iIntValue);
                ib3VarA = js5VarD4.a();
            } else if (value instanceof Long) {
                js5 js5VarD5 = ks5.D();
                long jLongValue = ((Number) value).longValue();
                js5VarD5.c();
                ks5.l((ks5) js5VarD5.V, jLongValue);
                ib3VarA = js5VarD5.a();
            } else if (value instanceof String) {
                js5 js5VarD6 = ks5.D();
                js5VarD6.c();
                ks5.m((ks5) js5VarD6.V, (String) value);
                ib3VarA = js5VarD6.a();
            } else if (value instanceof Set) {
                js5 js5VarD7 = ks5.D();
                hs5 hs5VarO = is5.o();
                hs5VarO.c();
                is5.l((is5) hs5VarO.V, (Set) value);
                js5VarD7.c();
                ks5.n((ks5) js5VarD7.V, (is5) hs5VarO.a());
                ib3VarA = js5VarD7.a();
            } else {
                if (!(value instanceof byte[])) {
                    ev2.r("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                js5 js5VarD8 = ks5.D();
                byte[] bArr = (byte[]) value;
                gc0 gc0VarE = gc0.e(bArr, 0, bArr.length);
                js5VarD8.c();
                ks5.p((ks5) js5VarD8.V, gc0VarE);
                ib3VarA = js5VarD8.a();
            }
            es5VarN.getClass();
            es5VarN.c();
            gs5.l((gs5) es5VarN.V).put(str, (ks5) ib3VarA);
        }
        gs5 gs5Var = (gs5) es5VarN.a();
        int iA = gs5Var.a(null);
        Logger logger = re1.f;
        if (iA > 4096) {
            iA = 4096;
        }
        re1 re1Var = new re1(outputStream, iA);
        gs5Var.b(re1Var);
        if (re1Var.d > 0) {
            re1Var.k();
        }
    }

    @Override // defpackage.yl6
    public Object g() {
        return new dy4(true);
    }

    @Override // defpackage.w90
    public d64 getLayoutDirection() {
        return Y;
    }

    @Override // defpackage.p37
    public void h(o37 o37Var) {
        o37Var.clear();
    }

    @Override // defpackage.yl6
    public Object i(InputStream inputStream) throws mr1 {
        byte[] bArr;
        inputStream.getClass();
        try {
            gs5 gs5VarO = gs5.o(inputStream);
            dy4 dy4Var = new dy4(false);
            cs5[] cs5VarArr = (cs5[]) Arrays.copyOf(new cs5[0], 0);
            dy4Var.b();
            if (cs5VarArr.length > 0) {
                cs5 cs5Var = cs5VarArr[0];
                throw null;
            }
            Map mapM = gs5VarO.m();
            mapM.getClass();
            for (Map.Entry entry : mapM.entrySet()) {
                String str = (String) entry.getKey();
                ks5 ks5Var = (ks5) entry.getValue();
                str.getClass();
                ks5Var.getClass();
                int iC = ks5Var.C();
                switch (iC == 0 ? -1 : ds5.a[uq1.D(iC)]) {
                    case -1:
                        throw new mr1("Value case is null.", null);
                    case 0:
                    default:
                        ev2.m();
                        return null;
                    case 1:
                        dy4Var.f(new bs5(str), Boolean.valueOf(ks5Var.t()));
                        break;
                    case 2:
                        dy4Var.f(new bs5(str), Float.valueOf(ks5Var.x()));
                        break;
                    case 3:
                        dy4Var.f(new bs5(str), Double.valueOf(ks5Var.w()));
                        break;
                    case 4:
                        dy4Var.f(new bs5(str), Integer.valueOf(ks5Var.y()));
                        break;
                    case 5:
                        dy4Var.f(new bs5(str), Long.valueOf(ks5Var.z()));
                        break;
                    case 6:
                        dy4Var.f(new bs5(str), ks5Var.A());
                        break;
                    case 7:
                        bs5 bs5Var = new bs5(str);
                        wy3 wy3VarN = ks5Var.B().n();
                        wy3VarN.getClass();
                        dy4Var.f(bs5Var, df1.r0(wy3VarN));
                        break;
                    case 8:
                        bs5 bs5Var2 = new bs5(str);
                        gc0 gc0VarU = ks5Var.u();
                        int size = gc0VarU.size();
                        if (size == 0) {
                            bArr = yy3.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            gc0VarU.h(size, bArr2);
                            bArr = bArr2;
                        }
                        dy4Var.f(bs5Var2, bArr);
                        break;
                    case 9:
                        throw new mr1("Value not set.", null);
                }
            }
            return new dy4(new LinkedHashMap(dy4Var.a()), true);
        } catch (zz3 e) {
            throw new mr1("Unable to parse preferences proto.", e);
        }
    }

    @Override // defpackage.zi1
    public /* synthetic */ Object j(d66 d66Var) {
        return new nw2(d66Var.d(jt4.class));
    }

    public void m(Drawable drawable, ra3 ra3Var, int i) {
        ra3Var.c0(257732500);
        int i2 = (ra3Var.h(drawable) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            lu4 lu4VarI = nt6.i(iu4.b, np1.e);
            boolean zH = ra3Var.h(drawable);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new wv5(29, drawable);
                ra3Var.k0(objO);
            }
            o70.a(d79.b(lu4VarI, (z83) objO), ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ds6(i, this, drawable, 3);
        }
    }

    @Override // defpackage.p37
    public boolean o(Object obj, Object obj2) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dc1
    public void p(cn3 cn3Var, e67 e67Var) {
        cn3Var.getClass();
        cn3Var.a0.f(ho3.i, new r8((n93) e67Var, (rp1) null, 0));
    }

    public String toString() {
        switch (this.U) {
            case 23:
                int iHashCode = hashCode();
                n58.b(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return j33.o("CreationExtras.Key@", string, "<", m26.a(Bundle.class).d(), ">");
            case 26:
                int iHashCode2 = hashCode();
                n58.b(16);
                String string2 = Integer.toString(iHashCode2, 16);
                string2.getClass();
                return j33.o("CreationExtras.Key@", string2, "<", m26.a(String.class).d(), ">");
            default:
                return super.toString();
        }
    }

    @Override // defpackage.s95
    public int k(int i) {
        return i;
    }

    @Override // defpackage.s95
    public int l(int i) {
        return i;
    }
}
