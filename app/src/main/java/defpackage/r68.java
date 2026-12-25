package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r68 extends s68 {
    public final InputStream d;
    public int g;
    public int i;
    public int k = Integer.MAX_VALUE;
    public final byte[] e = new byte[4096];
    public int f = 0;
    public int h = 0;
    public int j = 0;

    public /* synthetic */ r68(InputStream inputStream) {
        this.d = inputStream;
    }

    public static boolean L(int i, int i2, int i3) {
        return i3 < i || i2 > i3 - i;
    }

    @Override // defpackage.s68
    public final int A() {
        int i;
        int i2 = this.h;
        int i3 = this.f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.h = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.h = i5;
                return i;
            }
        }
        return (int) N();
    }

    @Override // defpackage.s68
    public final int B(int i) throws l78 {
        if (i < 0) {
            b66.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = this.j + this.h;
        if (i > Integer.MAX_VALUE - i2) {
            b66.p("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return 0;
        }
        int i3 = this.k;
        if (L(i2, i, i3)) {
            b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.k = i2 + i;
        F();
        return i3;
    }

    @Override // defpackage.s68
    public final void C(int i) {
        this.k = i;
        F();
    }

    public final long D() throws l78 {
        int i = this.h;
        if (this.f - i < 8) {
            G(8);
            i = this.h;
        }
        this.h = i + 8;
        byte[] bArr = this.e;
        long j = bArr[i];
        long j2 = (((long) bArr[i + 1]) & 255) << 8;
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        long j5 = bArr[i + 4];
        return ((((long) bArr[i + 7]) & 255) << 56) | j2 | (j & 255) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public final void E(int i) throws l78 {
        InputStream inputStream = this.d;
        int i2 = this.f;
        int i3 = this.h;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.h = i3 + i;
            return;
        }
        if (i < 0) {
            b66.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return;
        }
        int i5 = this.j + i3;
        if (L(i5, i, Integer.MAX_VALUE)) {
            b66.p("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return;
        }
        int i6 = this.k;
        if (L(i5, i, i6)) {
            if (i6 >= i5) {
                E(i6 - i5);
            }
            b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return;
        }
        this.j = i5;
        this.f = 0;
        this.h = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long jSkip = inputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        String strValueOf = String.valueOf(inputStream.getClass());
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 31 + String.valueOf(jSkip).length() + 41);
                        sb.append(strValueOf);
                        sb.append("#skip returned invalid result: ");
                        sb.append(jSkip);
                        sb.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb.toString());
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (l78 e) {
                    e.U = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.j += i4;
                F();
                throw th;
            }
        }
        this.j += i4;
        F();
        if (i4 >= i) {
            return;
        }
        int i7 = this.f;
        int i8 = i7 - this.h;
        this.h = i7;
        G(1);
        while (true) {
            int i9 = i - i8;
            int i10 = this.f;
            if (i9 <= i10) {
                this.h = i9;
                return;
            } else {
                i8 += i10;
                this.h = i10;
                G(1);
            }
        }
    }

    public final void F() {
        int i = this.f + this.g;
        this.f = i;
        int i2 = this.j + i;
        int i3 = this.k;
        if (i2 <= i3) {
            this.g = 0;
            return;
        }
        int i4 = i2 - i3;
        this.g = i4;
        this.f = i - i4;
    }

    public final void G(int i) throws l78 {
        if (H(i)) {
            return;
        }
        if (L(this.j + this.h, i, Integer.MAX_VALUE)) {
            b66.p("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        } else {
            b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final boolean H(int i) throws IOException {
        InputStream inputStream = this.d;
        int i2 = this.h;
        int i3 = i2 + i;
        int i4 = this.f;
        if (i3 <= i4) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 66);
            sb.append("refillBuffer() called when ");
            sb.append(i);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        int i5 = this.j + i2;
        if (!L(i5, i, Integer.MAX_VALUE) && !L(i5, i, this.k)) {
            byte[] bArr = this.e;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.j += i2;
                this.f -= i2;
                this.h = 0;
            }
            while (true) {
                int i6 = this.f;
                if (i6 >= i) {
                    return true;
                }
                int i7 = (Integer.MAX_VALUE - this.j) - i6;
                if (i7 > 0) {
                    try {
                        int i8 = inputStream.read(bArr, this.f, Math.min(4096 - i6, i7));
                        if (i8 == 0 || i8 < -1 || i8 > 4096) {
                            String strValueOf = String.valueOf(inputStream.getClass());
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i8).length() + strValueOf.length() + 39 + 41);
                            sb2.append(strValueOf);
                            sb2.append("#read(byte[]) returned invalid result: ");
                            sb2.append(i8);
                            sb2.append("\nThe InputStream implementation is buggy.");
                            throw new IllegalStateException(sb2.toString());
                        }
                        if (i8 > 0) {
                            this.f += i8;
                            F();
                        }
                    } catch (l78 e) {
                        e.U = true;
                        throw e;
                    }
                }
            }
        }
        return false;
    }

    public final byte[] I(int i) throws IOException {
        byte[] bArrJ = J(i);
        if (bArrJ != null) {
            return bArrJ;
        }
        int i2 = this.h;
        int i3 = this.f;
        int i4 = i3 - i2;
        this.j += i3;
        this.h = 0;
        this.f = 0;
        ArrayList arrayListK = K(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, i2, bArr, 0, i4);
        int size = arrayListK.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayListK.get(i5);
            i5++;
            byte[] bArr2 = (byte[]) obj;
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    public final byte[] J(int i) throws IOException {
        if (i == 0) {
            return i78.a;
        }
        int i2 = this.j;
        int i3 = this.h;
        int i4 = i2 + i3;
        if (L(i4, i, Integer.MAX_VALUE)) {
            b66.p("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return null;
        }
        int i5 = this.k;
        if (L(i4, i, i5)) {
            if (i5 >= i4) {
                E(i5 - i4);
            }
            b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        int i6 = this.f - i3;
        int i7 = i - i6;
        InputStream inputStream = this.d;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (l78 e) {
                e.U = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, i3, bArr, 0, i6);
        this.j += this.f;
        this.h = 0;
        this.f = 0;
        while (i6 < i) {
            try {
                int i8 = inputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return null;
                }
                this.j += i8;
                i6 += i8;
            } catch (l78 e2) {
                e2.U = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList K(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    int i3 = this.d.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        return null;
                    }
                    this.j += i3;
                    i2 += i3;
                } catch (l78 e) {
                    e.U = true;
                    throw e;
                }
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final long M() {
        long j;
        long j2;
        long j3;
        int i = this.h;
        int i2 = this.f;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.e;
            byte b = bArr[i];
            if (b >= 0) {
                this.h = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            long j4 = (-2080896) ^ i9;
                            i4 = i8;
                            j = j4;
                        } else {
                            i6 = i + 5;
                            long j5 = ((long) i9) ^ (((long) bArr[i8]) << 28);
                            if (j5 >= 0) {
                                j2 = 266354560;
                            } else {
                                int i10 = i + 6;
                                long j6 = j5 ^ (((long) bArr[i6]) << 35);
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i6 = i + 7;
                                    j5 = j6 ^ (((long) bArr[i10]) << 42);
                                    if (j5 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i10 = i + 8;
                                        j6 = j5 ^ (((long) bArr[i6]) << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i6 = i + 9;
                                            j5 = j6 ^ (((long) bArr[i10]) << 56);
                                            if (j5 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                byte b2 = bArr[i6];
                                                long j7 = j5 ^ (((long) b2) << 63);
                                                if (j7 >= 0) {
                                                    int i11 = i + 10;
                                                    if (b2 >= 0) {
                                                        j = j7 ^ (-9151873028817141888L);
                                                        i4 = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                j = j6 ^ j3;
                                i4 = i10;
                            }
                            j = j5 ^ j2;
                        }
                    }
                    i4 = i6;
                }
                this.h = i4;
                return j;
            }
        }
        return N();
    }

    public final long N() throws l78 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.h == this.f) {
                G(1);
            }
            int i2 = this.h;
            this.h = i2 + 1;
            byte b = this.e[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        b66.p("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    public final int O() throws l78 {
        int i = this.h;
        if (this.f - i < 4) {
            G(4);
            i = this.h;
        }
        this.h = i + 4;
        byte[] bArr = this.e;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    @Override // defpackage.s68
    public final int a() {
        int i = this.k;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - (this.j + this.h);
    }

    @Override // defpackage.s68
    public final boolean b() {
        return this.h == this.f && !H(1);
    }

    @Override // defpackage.s68
    public final int c() {
        return this.j + this.h;
    }

    @Override // defpackage.s68
    public final int g() throws l78 {
        if (b()) {
            this.i = 0;
            return 0;
        }
        int iA = A();
        this.i = iA;
        if ((iA >>> 3) != 0) {
            return iA;
        }
        b66.p("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // defpackage.s68
    public final void h(int i) throws l78 {
        if (this.i == i) {
            return;
        }
        b66.p("Protocol message end-group tag did not match expected tag.");
    }

    @Override // defpackage.s68
    public final boolean i(int i) throws l78 {
        int i2 = i & 7;
        if (i2 != 0) {
            if (i2 == 1) {
                E(8);
                return true;
            }
            if (i2 == 2) {
                E(A());
                return true;
            }
            if (i2 == 3) {
                f();
                h(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                if (this.b == 0) {
                    h(0);
                }
                return false;
            }
            if (i2 == 5) {
                E(4);
                return true;
            }
            b66.n();
            return false;
        }
        int i3 = this.f - this.h;
        byte[] bArr = this.e;
        if (i3 >= 10) {
            for (int i4 = 0; i4 < 10; i4++) {
                int i5 = this.h;
                this.h = i5 + 1;
                if (bArr[i5] < 0) {
                }
            }
            b66.p("CodedInputStream encountered a malformed varint.");
            return false;
        }
        for (int i6 = 0; i6 < 10; i6++) {
            if (this.h == this.f) {
                G(1);
            }
            int i7 = this.h;
            this.h = i7 + 1;
            if (bArr[i7] < 0) {
            }
        }
        b66.p("CodedInputStream encountered a malformed varint.");
        return false;
        return true;
    }

    @Override // defpackage.s68
    public final double j() {
        return Double.longBitsToDouble(D());
    }

    @Override // defpackage.s68
    public final float k() {
        return Float.intBitsToFloat(O());
    }

    @Override // defpackage.s68
    public final long l() {
        return M();
    }

    @Override // defpackage.s68
    public final long m() {
        return M();
    }

    @Override // defpackage.s68
    public final int n() {
        return A();
    }

    @Override // defpackage.s68
    public final long o() {
        return D();
    }

    @Override // defpackage.s68
    public final int p() {
        return O();
    }

    @Override // defpackage.s68
    public final boolean q() {
        return M() != 0;
    }

    @Override // defpackage.s68
    public final String r() throws l78 {
        int iA = A();
        byte[] bArr = this.e;
        if (iA > 0) {
            int i = this.f;
            int i2 = this.h;
            if (iA <= i - i2) {
                String str = new String(bArr, i2, iA, StandardCharsets.UTF_8);
                this.h += iA;
                return str;
            }
        }
        if (iA == 0) {
            return "";
        }
        if (iA < 0) {
            b66.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        if (iA > this.f) {
            return new String(I(iA), StandardCharsets.UTF_8);
        }
        G(iA);
        String str2 = new String(bArr, this.h, iA, StandardCharsets.UTF_8);
        this.h += iA;
        return str2;
    }

    @Override // defpackage.s68
    public final String s() throws IOException {
        int iA = A();
        int i = this.h;
        int i2 = this.f;
        int i3 = i2 - i;
        byte[] bArrI = this.e;
        if (iA <= i3 && iA > 0) {
            this.h = i + iA;
        } else {
            if (iA == 0) {
                return "";
            }
            if (iA < 0) {
                b66.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return null;
            }
            i = 0;
            if (iA <= i2) {
                G(iA);
                this.h = iA;
            } else {
                bArrI = I(iA);
            }
        }
        return r88.b(bArrI, i, iA);
    }

    @Override // defpackage.s68
    public final m68 t() throws IOException {
        int iA = A();
        int i = this.f;
        int i2 = this.h;
        int i3 = i - i2;
        byte[] bArr = this.e;
        if (iA <= i3 && iA > 0) {
            l68.k(i2, i2 + iA, bArr.length);
            byte[] bArr2 = new byte[iA];
            System.arraycopy(bArr, i2, bArr2, 0, iA);
            m68 m68Var = new m68(bArr2);
            this.h += iA;
            return m68Var;
        }
        if (iA == 0) {
            return l68.V;
        }
        if (iA < 0) {
            b66.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        byte[] bArrJ = J(iA);
        if (bArrJ != null) {
            m68 m68Var2 = l68.V;
            return bArrJ.length == 0 ? l68.V : new m68(bArrJ);
        }
        int i4 = this.h;
        int i5 = this.f;
        int i6 = i5 - i4;
        this.j += i5;
        this.h = 0;
        this.f = 0;
        ArrayList arrayListK = K(iA - i6);
        byte[] bArr3 = new byte[iA];
        System.arraycopy(bArr, i4, bArr3, 0, i6);
        int size = arrayListK.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListK.get(i7);
            i7++;
            byte[] bArr4 = (byte[]) obj;
            int length = bArr4.length;
            System.arraycopy(bArr4, 0, bArr3, i6, length);
            i6 += length;
        }
        try {
            m68 m68Var3 = l68.V;
            return iA == 0 ? l68.V : new m68(bArr3);
        } catch (l78 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    @Override // defpackage.s68
    public final int u() {
        return A();
    }

    @Override // defpackage.s68
    public final int v() {
        return A();
    }

    @Override // defpackage.s68
    public final int w() {
        return O();
    }

    @Override // defpackage.s68
    public final long x() {
        return D();
    }

    @Override // defpackage.s68
    public final int y() {
        int iA = A();
        return (-(iA & 1)) ^ (iA >>> 1);
    }

    @Override // defpackage.s68
    public final long z() {
        long jM = M();
        return (-(jM & 1)) ^ (jM >>> 1);
    }
}
