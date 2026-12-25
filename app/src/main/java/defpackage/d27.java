package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d27 extends ly9 implements v82, bl1 {
    public final i14 b;
    public final l08 c;
    public final h0 d;
    public final sv4 e;
    public int f;
    public final q14 g;
    public final b24 h;

    public d27(i14 i14Var, l08 l08Var, h0 h0Var, rl6 rl6Var) {
        rl6Var.getClass();
        this.b = i14Var;
        this.c = l08Var;
        this.d = h0Var;
        this.e = i14Var.b;
        this.f = -1;
        q14 q14Var = i14Var.a;
        this.g = q14Var;
        this.h = q14Var.e ? null : new b24(rl6Var);
    }

    @Override // defpackage.ly9, defpackage.v82
    public final bl1 A(rl6 rl6Var) {
        rl6Var.getClass();
        i14 i14Var = this.b;
        l08 l08VarE = o59.e(i14Var, rl6Var);
        h0 h0Var = this.d;
        sf sfVar = (sf) h0Var.X;
        sfVar.getClass();
        int i = sfVar.b + 1;
        sfVar.b = i;
        if (i == ((Object[]) sfVar.d).length) {
            sfVar.e();
        }
        ((Object[]) sfVar.d)[i] = rl6Var;
        h0Var.i(l08VarE.U);
        if (h0Var.w() == 4) {
            h0.r(h0Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = l08VarE.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new d27(i14Var, l08VarE, h0Var, rl6Var);
        }
        return (this.c == l08VarE && i14Var.a.e) ? this : new d27(i14Var, l08VarE, h0Var, rl6Var);
    }

    @Override // defpackage.ly9, defpackage.v82
    public final int B(rl6 rl6Var) {
        rl6Var.getClass();
        String strX = x();
        String strConcat = " at path ".concat(((sf) this.d.X).a());
        rl6Var.getClass();
        i14 i14Var = this.b;
        i14Var.getClass();
        strX.getClass();
        int iB = p99.b(rl6Var, i14Var, strX);
        if (iB != -3) {
            return iB;
        }
        throw new xl6(rl6Var.b() + " does not contain element with name '" + strX + '\'' + strConcat);
    }

    @Override // defpackage.ly9, defpackage.v82
    public final double C() {
        h0 h0Var = this.d;
        String strM = h0Var.m();
        try {
            double d = Double.parseDouble(strM);
            if (this.b.a.h || Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            h0.r(h0Var, w6a.e(Double.valueOf(d), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            h0.r(h0Var, uq1.i('\'', "Failed to parse type 'double' for input '", strM), 0, null, 6);
            throw null;
        }
    }

    public final z14 H() {
        q14 q14Var = this.b.a;
        f fVar = new f();
        fVar.c = this.d;
        fVar.a = q14Var.c;
        return fVar.e();
    }

    public final i14 I() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0140  */
    /* JADX WARN: Code duplicated, block: B:51:0x0141  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0141, please report this as an issue */
    @Override // defpackage.v82
    public final Object a(p34 p34Var) {
        String message;
        String strB;
        i14 i14Var = this.b;
        h0 h0Var = this.d;
        sf sfVar = (sf) h0Var.X;
        p34Var.getClass();
        try {
            if (!(p34Var instanceof wq5)) {
                return p34Var.b(this);
            }
            String strV = h0Var.v(pg9.b(i14Var, ((wq5) p34Var).c()), this.g.c);
            if (strV != null) {
                try {
                    sg9.d((wq5) p34Var, this, strV);
                    throw null;
                } catch (xl6 e) {
                    String message2 = e.getMessage();
                    message2.getClass();
                    String strV2 = r27.V(message2, '\n');
                    if (r27.z(strV2, ".")) {
                        strV2 = strV2.substring(0, strV2.length() - ".".length());
                    }
                    String message3 = e.getMessage();
                    message3.getClass();
                    String strSubstring = "";
                    int iD = r27.D(message3, '\n', 0, 6);
                    if (iD != -1) {
                        strSubstring = message3.substring(iD + 1, message3.length());
                    }
                    h0.r(h0Var, strV2, 0, strSubstring, 2);
                    throw null;
                }
            }
            String strB2 = pg9.b(i14Var, ((wq5) p34Var).c());
            z14 z14VarH = H();
            String strB3 = ((wq5) p34Var).c().b();
            if (!(z14VarH instanceof o24)) {
                throw new x14(w6a.a(-1, "Expected " + m26.a(o24.class).d() + ", but had " + m26.a(z14VarH.getClass()).d() + " as the serialized body of " + strB3, sfVar.a(), null, i14Var.a.k ? w6a.d(z14VarH.toString(), -1).toString() : null));
            }
            o24 o24Var = (o24) z14VarH;
            z14 z14Var = (z14) o24Var.get(strB2);
            if (z14Var != null) {
                s24 s24VarA = a24.a(z14Var);
                strB = s24VarA instanceof l24 ? null : s24VarA.b();
            }
            try {
                sg9.d((wq5) p34Var, this, strB);
                throw null;
            } catch (xl6 e2) {
                String message4 = e2.getMessage();
                message4.getClass();
                throw new x14(w6a.a(-1, message4, null, null, i14Var.a.k ? w6a.d(o24Var.toString(), -1).toString() : null));
            }
            message = e.getMessage();
            message.getClass();
            if (r27.w(message, "at path", false)) {
                throw e;
            }
            throw new ft4(e.getMessage() + " at path: " + sfVar.a(), e, e.U, e.V);
        } catch (ft4 e3) {
            message = e3.getMessage();
            message.getClass();
            if (r27.w(message, "at path", false)) {
                throw e3;
            }
            throw new ft4(e3.getMessage() + " at path: " + sfVar.a(), e3, e3.U, e3.V);
        }
    }

    @Override // defpackage.ly9, defpackage.v82
    public final long b() {
        return this.d.j();
    }

    @Override // defpackage.ly9, defpackage.v82
    public final boolean d() {
        boolean z;
        boolean z2;
        h0 h0Var = this.d;
        int iZ = h0Var.z();
        if (iZ == h0Var.t().length()) {
            h0.r(h0Var, "EOF", 0, null, 6);
            throw null;
        }
        if (h0Var.t().charAt(iZ) == '\"') {
            iZ++;
            z = true;
        } else {
            z = false;
        }
        int iY = h0Var.y(iZ);
        if (iY >= h0Var.t().length() || iY == -1) {
            h0.r(h0Var, "EOF", 0, null, 6);
            throw null;
        }
        int i = iY + 1;
        int iCharAt = h0Var.t().charAt(iY) | ' ';
        if (iCharAt == 102) {
            h0Var.e("alse", i);
            z2 = false;
        } else {
            if (iCharAt != 116) {
                h0.r(h0Var, "Expected valid boolean literal prefix, but had '" + h0Var.m() + '\'', 0, null, 6);
                throw null;
            }
            h0Var.e("rue", i);
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (h0Var.V == h0Var.t().length()) {
            h0.r(h0Var, "EOF", 0, null, 6);
            throw null;
        }
        if (h0Var.t().charAt(h0Var.V) == '\"') {
            h0Var.V++;
            return z2;
        }
        h0.r(h0Var, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // defpackage.ly9, defpackage.v82
    public final boolean e() {
        boolean z;
        b24 b24Var = this.h;
        if (!(b24Var != null ? b24Var.b : false)) {
            h0 h0Var = this.d;
            int iY = h0Var.y(h0Var.z());
            int length = h0Var.t().length() - iY;
            if (length >= 4 && iY != -1) {
                int i = 0;
                while (true) {
                    if (i >= 4) {
                        if (length <= 4 || ny9.c(h0Var.t().charAt(iY + 4)) != 0) {
                            h0Var.V = iY + 4;
                            z = true;
                            break;
                        }
                    } else if ("null".charAt(i) == h0Var.t().charAt(iY + i)) {
                        i++;
                    }
                    z = false;
                    break;
                }
            } else {
                z = false;
                break;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ly9, defpackage.v82
    public final char f() {
        h0 h0Var = this.d;
        String strM = h0Var.m();
        if (strM.length() == 1) {
            return strM.charAt(0);
        }
        h0.r(h0Var, uq1.i('\'', "Expected single char, but got '", strM), 0, null, 6);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.String, java.lang.Throwable] */
    @Override // defpackage.bl1
    public final int i(rl6 rl6Var) throws Throwable {
        int iB;
        h0 h0Var = this.d;
        sf sfVar = (sf) h0Var.X;
        rl6Var.getClass();
        l08 l08Var = this.c;
        int iOrdinal = l08Var.ordinal();
        Throwable th = null;
        char c = ':';
        int i = 0;
        zB = false;
        boolean zB = false;
        byte b = 1;
        int i2 = -1;
        if (iOrdinal == 0) {
            boolean zB2 = h0Var.B();
            while (true) {
                boolean zD = h0Var.d();
                b24 b24Var = this.h;
                if (zD) {
                    boolean z = this.g.c;
                    String strN = z ? h0Var.n() : h0Var.f();
                    h0Var.i(c);
                    i14 i14Var = this.b;
                    Throwable th2 = th;
                    iB = p99.b(rl6Var, i14Var, strN);
                    b = b;
                    if (iB != -3) {
                        if (b24Var != null) {
                            zp2 zp2Var = b24Var.a;
                            if (iB < 64) {
                                zp2Var.a |= 1 << iB;
                            } else {
                                int i3 = (iB >>> 6) - 1;
                                long[] jArr = (long[]) zp2Var.d;
                                jArr[i3] = jArr[i3] | (1 << (iB & 63));
                            }
                        }
                    } else {
                        if (!p99.d(i14Var, rl6Var)) {
                            int i4 = sfVar.b;
                            int[] iArr = (int[]) sfVar.e;
                            if (iArr[i4] == -2) {
                                iArr[i4] = -1;
                                sfVar.b = i4 - 1;
                            }
                            int i5 = sfVar.b;
                            if (i5 != -1) {
                                sfVar.b = i5 - 1;
                            }
                            h0Var.q(r27.I(6, h0Var.A(0, h0Var.V), strN), uq1.i('\'', "Encountered an unknown key '", strN), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.");
                            throw th2;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bW = h0Var.w();
                        if (bW == 8 || bW == 6) {
                            while (true) {
                                byte bW2 = h0Var.w();
                                b = b;
                                if (bW2 != b) {
                                    if (bW2 == 8 || bW2 == 6) {
                                        arrayList.add(Byte.valueOf(bW2));
                                    } else if (bW2 != 9) {
                                        ?? r14 = th2;
                                        if (bW2 == 7) {
                                            if (((Number) df1.P(arrayList)).byteValue() != 6) {
                                                h0.r(h0Var, "found } instead of ]", 0, r14, 6);
                                                throw r14;
                                            }
                                            df1.a0(arrayList);
                                        } else if (bW2 == 10) {
                                            h0.r(h0Var, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, r14, 6);
                                            throw r14;
                                        }
                                    } else {
                                        if (((Number) df1.P(arrayList)).byteValue() != 8) {
                                            ?? r15 = th2;
                                            h0.r(h0Var, "found ] instead of }", 0, r15, 6);
                                            throw r15;
                                        }
                                        df1.a0(arrayList);
                                    }
                                    h0Var.g();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                    th2 = null;
                                } else if (z) {
                                    h0Var.m();
                                } else {
                                    h0Var.f();
                                }
                            }
                        } else {
                            h0Var.m();
                            b = b;
                        }
                        zB2 = h0Var.B();
                        th = null;
                        c = ':';
                    }
                } else if (!zB2) {
                    if (b24Var == null) {
                        break;
                    }
                    zp2 zp2Var2 = b24Var.a;
                    mn mnVar = (mn) zp2Var2.c;
                    rl6 rl6Var2 = (rl6) zp2Var2.b;
                    int iD = rl6Var2.d();
                    while (true) {
                        long j = zp2Var2.a;
                        long j2 = -1;
                        if (j == -1) {
                            if (iD <= 64) {
                                break;
                            }
                            long[] jArr2 = (long[]) zp2Var2.d;
                            int length = jArr2.length;
                            loop3: while (i < length) {
                                int i6 = i + 1;
                                int i7 = i6 * 64;
                                long j3 = jArr2[i];
                                while (true) {
                                    if (j3 != j2) {
                                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j3);
                                        j3 |= 1 << iNumberOfTrailingZeros;
                                        iB = iNumberOfTrailingZeros + i7;
                                        if (((Boolean) mnVar.k(rl6Var2, Integer.valueOf(iB))).booleanValue()) {
                                            jArr2[i] = j3;
                                        } else {
                                            j2 = -1;
                                        }
                                    } else {
                                        jArr2[i] = j3;
                                        i = i6;
                                        j2 = -1;
                                    }
                                }
                            }
                            break;
                        }
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j);
                        zp2Var2.a |= 1 << iNumberOfTrailingZeros2;
                        if (((Boolean) mnVar.k(rl6Var2, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                            i2 = iNumberOfTrailingZeros2;
                            break;
                        }
                    }
                } else {
                    w6a.c(h0Var, "object");
                    throw null;
                }
                i2 = iB;
                break;
            }
        } else if (iOrdinal != 2) {
            boolean zB3 = h0Var.B();
            if (h0Var.d()) {
                int i8 = this.f;
                if (i8 != -1 && !zB3) {
                    h0.r(h0Var, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i2 = i8 + 1;
                this.f = i2;
            } else if (zB3) {
                w6a.c(h0Var, "array");
                throw null;
            }
        } else {
            int i9 = this.f;
            Object[] objArr = i9 % 2 != 0;
            if (objArr != true) {
                h0Var.i(':');
            } else if (i9 != -1) {
                zB = h0Var.B();
            }
            if (h0Var.d()) {
                if (objArr != false) {
                    int i10 = this.f;
                    int i11 = h0Var.V;
                    if (i10 == -1) {
                        if (zB) {
                            h0.r(h0Var, "Unexpected leading comma", i11, null, 4);
                            throw null;
                        }
                    } else if (!zB) {
                        h0.r(h0Var, "Expected comma after the key-value pair", i11, null, 4);
                        throw null;
                    }
                }
                i2 = this.f + 1;
                this.f = i2;
            } else if (zB) {
                w6a.c(h0Var, "object");
                throw null;
            }
        }
        if (l08Var != l08.MAP) {
            ((int[]) sfVar.e)[sfVar.b] = i2;
        }
        return i2;
    }

    @Override // defpackage.ly9, defpackage.v82
    public final int n() {
        h0 h0Var = this.d;
        long j = h0Var.j();
        int i = (int) j;
        if (j == i) {
            return i;
        }
        h0.r(h0Var, "Failed to parse int for input '" + j + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.ly9, defpackage.bl1
    public final void p(rl6 rl6Var) {
        rl6Var.getClass();
        if (rl6Var.d() == 0 && p99.d(this.b, rl6Var)) {
            while (i(rl6Var) != -1) {
            }
        }
        h0 h0Var = this.d;
        if (h0Var.B()) {
            w6a.c(h0Var, "");
            throw null;
        }
        h0Var.i(this.c.V);
        sf sfVar = (sf) h0Var.X;
        int i = sfVar.b;
        int[] iArr = (int[]) sfVar.e;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            sfVar.b = i - 1;
        }
        int i2 = sfVar.b;
        if (i2 != -1) {
            sfVar.b = i2 - 1;
        }
    }

    @Override // defpackage.bl1
    public final sv4 q() {
        return this.e;
    }

    @Override // defpackage.ly9, defpackage.v82
    public final byte s() {
        h0 h0Var = this.d;
        long j = h0Var.j();
        byte b = (byte) j;
        if (j == b) {
            return b;
        }
        h0.r(h0Var, "Failed to parse byte for input '" + j + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.ly9, defpackage.v82
    public final v82 t(rl6 rl6Var) {
        rl6Var.getClass();
        return f27.a(rl6Var) ? new w14(this.d, this.b) : this;
    }

    @Override // defpackage.ly9, defpackage.bl1
    public final Object u(rl6 rl6Var, int i, p34 p34Var, Object obj) {
        sf sfVar = (sf) this.d.X;
        rl6Var.getClass();
        p34Var.getClass();
        boolean z = this.c == l08.MAP && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) sfVar.e;
            int i2 = sfVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) sfVar.d)[i2] = cn2.Z;
            }
        }
        p34Var.getClass();
        Object objA = a(p34Var);
        if (z) {
            int[] iArr2 = (int[]) sfVar.e;
            int i3 = sfVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                sfVar.b = i4;
                if (i4 == ((Object[]) sfVar.d).length) {
                    sfVar.e();
                }
            }
            Object[] objArr = (Object[]) sfVar.d;
            int i5 = sfVar.b;
            objArr[i5] = ((q14) sfVar.c).k ? objA : wd1.a0;
            ((int[]) sfVar.e)[i5] = -2;
        }
        return objA;
    }

    @Override // defpackage.ly9, defpackage.v82
    public final short w() {
        h0 h0Var = this.d;
        long j = h0Var.j();
        short s = (short) j;
        if (j == s) {
            return s;
        }
        h0.r(h0Var, "Failed to parse short for input '" + j + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.ly9, defpackage.v82
    public final String x() {
        boolean z = this.g.c;
        h0 h0Var = this.d;
        return z ? h0Var.n() : h0Var.k();
    }

    @Override // defpackage.ly9, defpackage.v82
    public final float y() {
        h0 h0Var = this.d;
        String strM = h0Var.m();
        try {
            float f = Float.parseFloat(strM);
            if (this.b.a.h || Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            h0.r(h0Var, w6a.e(Float.valueOf(f), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            h0.r(h0Var, uq1.i('\'', "Failed to parse type 'float' for input '", strM), 0, null, 6);
            throw null;
        }
    }
}
