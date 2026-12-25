package defpackage;

import java.nio.ByteBuffer;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g8a {
    public static final x16 a(c64 c64Var) {
        c64 c64VarM = c64Var.m();
        return c64VarM != null ? c64VarM.Q(c64Var, true) : new x16(0.0f, 0.0f, (int) (c64Var.S() >> 32), (int) (c64Var.S() & 4294967295L));
    }

    public static final x16 b(c64 c64Var, boolean z) {
        c64 c64VarD = d(c64Var);
        float fS = (int) (c64VarD.S() >> 32);
        float fS2 = (int) (c64VarD.S() & 4294967295L);
        x16 x16VarQ = c64VarD.Q(c64Var, z);
        float f = x16VarQ.a;
        if (z) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            if (f > fS) {
                f = fS;
            }
        }
        float f2 = x16VarQ.b;
        if (z) {
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 > fS2) {
                f2 = fS2;
            }
        }
        float f3 = x16VarQ.c;
        if (z) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 <= fS) {
                fS = f3;
            }
            f3 = fS;
        }
        float f4 = x16VarQ.d;
        if (z) {
            float f5 = f4 >= 0.0f ? f4 : 0.0f;
            if (f5 <= fS2) {
                fS2 = f5;
            }
            f4 = fS2;
        }
        if (f == f3 || f2 == f4) {
            return x16.e;
        }
        long jK = c64VarD.k((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
        long jK2 = c64VarD.k((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
        long jK3 = c64VarD.k((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        long jK4 = c64VarD.k((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jK >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jK2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jK4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jK3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jK & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jK2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jK4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jK3 & 4294967295L));
        return new x16(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static final boolean c(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i4 = i3 + 1;
                if (i3 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt == ')' && (i2 = i2 - 1) == 0 && i3 != str.length() - 1) {
                    }
                    i++;
                    i3 = i4;
                }
            }
            if (i2 == 0) {
                return oz3.d(r27.Z(str.substring(1, str.length() - 1)).toString(), str2);
            }
        }
        return false;
    }

    public static final c64 d(c64 c64Var) {
        c64 c64Var2;
        c64 c64VarM = c64Var.m();
        while (true) {
            c64 c64Var3 = c64VarM;
            c64Var2 = c64Var;
            c64Var = c64Var3;
            if (c64Var == null) {
                break;
            }
            c64VarM = c64Var.m();
        }
        z35 z35Var = c64Var2 instanceof z35 ? (z35) c64Var2 : null;
        if (z35Var == null) {
            return c64Var2;
        }
        z35 z35Var2 = z35Var.q0;
        while (true) {
            z35 z35Var3 = z35Var2;
            z35 z35Var4 = z35Var;
            z35Var = z35Var3;
            if (z35Var == null) {
                return z35Var4;
            }
            z35Var2 = z35Var.q0;
        }
    }

    public static final String e(Collection collection) {
        collection.getClass();
        return !collection.isEmpty() ? s27.e(df1.O(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    public static final String f(Collection collection) {
        return s27.e(df1.O(collection, ",", null, null, null, 62)).concat(s27.e(" }"));
    }

    public static final String g(Collection collection) {
        return s27.e(df1.O(collection, ",", null, null, null, 62)).concat(s27.e("},"));
    }

    public static int h(eb0 eb0Var, n7 n7Var) {
        eb0Var.getClass();
        if (eb0Var.o()) {
            return -1;
        }
        d90 d90VarC = eb0Var.c();
        d90VarC.getClass();
        mg6 mg6VarE = d90VarC.E(1);
        byte[] bArr = mg6VarE.a;
        int i = mg6VarE.c;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, bArr.length - i);
        byteBufferWrap.getClass();
        n7Var.n(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i;
        int iPosition2 = byteBufferWrap.position() - i;
        if (iPosition2 == 1) {
            mg6VarE.c += iPosition2;
            d90VarC.W += (long) iPosition2;
            return iPosition;
        }
        if (iPosition2 < 0 || iPosition2 > mg6VarE.a()) {
            StringBuilder sbO = hi0.o(iPosition2, "Invalid number of bytes written: ", ". Should be in 0..");
            sbO.append(mg6VarE.a());
            throw new IllegalStateException(sbO.toString().toString());
        }
        if (iPosition2 != 0) {
            mg6VarE.c += iPosition2;
            d90VarC.W += (long) iPosition2;
            return iPosition;
        }
        if (mg6VarE.b() == 0) {
            d90VarC.v();
        }
        return iPosition;
    }
}
