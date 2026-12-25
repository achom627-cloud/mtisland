package defpackage;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vp {
    public final /* synthetic */ int a = 2;
    public int b;
    public int c;
    public Object d;
    public Object e;

    public vp(CharSequence charSequence, int i, Locale locale) {
        this.d = charSequence;
        if (charSequence.length() < 0) {
            wv3.a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            wv3.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.e = wordInstance;
        this.b = Math.max(0, -50);
        this.c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new q91(charSequence, i));
    }

    public static int T(int i) {
        return hi0.a(i, 9, 352) >>> 6;
    }

    public static int U(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static /* synthetic */ String r(int i, int i2, byte b, String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + b + String.valueOf(i).length());
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i);
        return sb.toString();
    }

    public void A(int i, int i2) throws ae1 {
        N((i << 3) | 5);
        B(i2);
    }

    public void B(int i) throws ae1 {
        int i2 = this.c;
        try {
            byte[] bArr = (byte[]) this.e;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.c = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(i2, this.b, 4, e, 6);
        }
    }

    public void C(int i, long j) throws ae1 {
        N((i << 3) | 1);
        D(j);
    }

    public void D(long j) throws ae1 {
        int i = this.c;
        try {
            byte[] bArr = (byte[]) this.e;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.c = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(i, this.b, 8, e, 6);
        }
    }

    public void E(int i, int i2) throws ae1 {
        N(i << 3);
        F(i2);
    }

    public void F(int i) throws ae1 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i >= 0) {
            N(i);
            return;
        }
        int i2 = this.c;
        try {
            byte[] bArr = (byte[]) this.e;
            long j = i;
            int i3 = i2 + 1;
            try {
                bArr[i2] = (byte) (((int) j) | 128);
                int i4 = i2 + 2;
                try {
                    bArr[i3] = (byte) (((int) (j >>> 7)) | 128);
                    int i5 = i2 + 3;
                    bArr[i4] = (byte) (((int) (j >>> 14)) | 128);
                    i4 = i2 + 4;
                    bArr[i5] = (byte) (((int) (j >>> 21)) | 128);
                    int i6 = i2 + 5;
                    bArr[i4] = (byte) (((int) (j >>> 28)) | 128);
                    int i7 = i2 + 6;
                    try {
                        bArr[i6] = -1;
                        int i8 = i2 + 7;
                        bArr[i7] = -1;
                        i7 = i2 + 8;
                        bArr[i8] = -1;
                        i3 = i2 + 9;
                        bArr[i7] = -1;
                        i2 += 10;
                        bArr[i3] = 1;
                        this.c = i2;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i7;
                        throw new ae1(i2, this.b, 10, indexOutOfBoundsException, 6);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i2 = i4;
                }
            } catch (IndexOutOfBoundsException e3) {
                i2 = i3;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    public void G(byte b) throws ae1 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i = this.c;
        try {
            int i2 = i + 1;
            try {
                ((byte[]) this.e)[i] = b;
                this.c = i2;
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                i = i2;
                throw new ae1(i, this.b, 1, indexOutOfBoundsException, 5);
            }
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
        }
    }

    public void H(int i) throws ae1 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i >= 0) {
            I(i);
            return;
        }
        int i2 = this.c;
        try {
            byte[] bArr = (byte[]) this.e;
            long j = i;
            int i3 = i2 + 1;
            try {
                bArr[i2] = (byte) (((int) j) | 128);
                int i4 = i2 + 2;
                try {
                    bArr[i3] = (byte) (((int) (j >>> 7)) | 128);
                    int i5 = i2 + 3;
                    bArr[i4] = (byte) (((int) (j >>> 14)) | 128);
                    i4 = i2 + 4;
                    bArr[i5] = (byte) (((int) (j >>> 21)) | 128);
                    int i6 = i2 + 5;
                    bArr[i4] = (byte) (((int) (j >>> 28)) | 128);
                    int i7 = i2 + 6;
                    try {
                        bArr[i6] = -1;
                        int i8 = i2 + 7;
                        bArr[i7] = -1;
                        i7 = i2 + 8;
                        bArr[i8] = -1;
                        i3 = i2 + 9;
                        bArr[i7] = -1;
                        i2 += 10;
                        bArr[i3] = 1;
                        this.c = i2;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i7;
                        throw new ae1(i2, this.b, 10, indexOutOfBoundsException, 5);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i2 = i4;
                }
            } catch (IndexOutOfBoundsException e3) {
                i2 = i3;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    public void I(int i) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2 = this.c;
        int i3 = i & (-128);
        byte[] bArr = (byte[]) this.e;
        try {
            if (i3 == 0) {
                int i4 = i2 + 1;
                bArr[i2] = (byte) i;
                this.c = i4;
                return;
            }
            int i5 = i2 + 1;
            bArr[i2] = (byte) (i | 128);
            int i6 = i >>> 7;
            try {
                if ((i6 & (-128)) == 0) {
                    int i7 = i2 + 2;
                    bArr[i5] = (byte) i6;
                    this.c = i7;
                    return;
                }
                int i8 = i2 + 2;
                try {
                    bArr[i5] = (byte) (i6 | 128);
                    int i9 = i >>> 14;
                    if ((i9 & (-128)) == 0) {
                        int i10 = i2 + 3;
                        bArr[i8] = (byte) i9;
                        this.c = i10;
                        return;
                    }
                    int i11 = i2 + 3;
                    try {
                        bArr[i8] = (byte) (i9 | 128);
                        int i12 = i >>> 21;
                        if ((i12 & (-128)) == 0) {
                            int i13 = i2 + 4;
                            bArr[i11] = (byte) i12;
                            this.c = i13;
                            return;
                        } else {
                            i8 = i2 + 4;
                            bArr[i11] = (byte) (i12 | 128);
                            int i14 = i2 + 5;
                            bArr[i8] = (byte) (i >>> 28);
                            this.c = i14;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i3 = i11;
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i3 = i8;
                }
                throw new ae1(i3, this.b, 1, indexOutOfBoundsException, 5);
            } catch (IndexOutOfBoundsException e3) {
                i3 = i;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    public void J(int i) throws ae1 {
        int i2 = this.c;
        try {
            byte[] bArr = (byte[]) this.e;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.c = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(i2, this.b, 4, e, 5);
        }
    }

    public void K(int i, int i2) {
        N((i << 3) | i2);
    }

    public void L(int i, int i2) {
        N(i << 3);
        N(i2);
    }

    public void M(long j) throws ae1 {
        long j2 = j & (-128);
        int i = this.c;
        byte[] bArr = (byte[]) this.e;
        try {
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.c = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            int i2 = i + 1;
            long j3 = j >>> 7;
            long j4 = j3 & (-128);
            int i3 = (int) j3;
            if (j4 == 0) {
                bArr[i2] = (byte) i3;
                this.c = i + 2;
                return;
            }
            bArr[i2] = (byte) (i3 | 128);
            int i4 = i + 2;
            long j5 = j >>> 14;
            long j6 = j5 & (-128);
            int i5 = (int) j5;
            if (j6 == 0) {
                bArr[i4] = (byte) i5;
                this.c = i + 3;
                return;
            }
            bArr[i4] = (byte) (i5 | 128);
            int i6 = i + 3;
            long j7 = j >>> 21;
            long j8 = j7 & (-128);
            int i7 = (int) j7;
            if (j8 == 0) {
                bArr[i6] = (byte) i7;
                this.c = i + 4;
                return;
            }
            bArr[i6] = (byte) (i7 | 128);
            int i8 = i + 4;
            long j9 = j >>> 28;
            long j10 = j9 & (-128);
            int i9 = (int) j9;
            if (j10 == 0) {
                bArr[i8] = (byte) i9;
                this.c = i + 5;
                return;
            }
            bArr[i8] = (byte) (i9 | 128);
            int i10 = i + 5;
            long j11 = j >>> 35;
            long j12 = j11 & (-128);
            int i11 = (int) j11;
            if (j12 == 0) {
                bArr[i10] = (byte) i11;
                this.c = i + 6;
                return;
            }
            bArr[i10] = (byte) (i11 | 128);
            int i12 = i + 6;
            long j13 = j >>> 42;
            long j14 = j13 & (-128);
            int i13 = (int) j13;
            if (j14 == 0) {
                bArr[i12] = (byte) i13;
                this.c = i + 7;
                return;
            }
            bArr[i12] = (byte) (i13 | 128);
            int i14 = i + 7;
            long j15 = j >>> 49;
            long j16 = j15 & (-128);
            int i15 = (int) j15;
            if (j16 == 0) {
                bArr[i14] = (byte) i15;
                this.c = i + 8;
                return;
            }
            bArr[i14] = (byte) (i15 | 128);
            int i16 = i + 8;
            long j17 = j >>> 56;
            int i17 = (int) j17;
            if (((-128) & j17) == 0) {
                bArr[i16] = (byte) i17;
                this.c = i + 9;
            } else {
                bArr[i16] = (byte) (i17 | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.c = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(i, this.b, 1, e, 5);
        }
    }

    public void N(int i) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2 = this.c;
        int i3 = i & (-128);
        byte[] bArr = (byte[]) this.e;
        try {
            if (i3 == 0) {
                int i4 = i2 + 1;
                bArr[i2] = (byte) i;
                this.c = i4;
                return;
            }
            int i5 = i2 + 1;
            bArr[i2] = (byte) (i | 128);
            int i6 = i >>> 7;
            try {
                if ((i6 & (-128)) == 0) {
                    int i7 = i2 + 2;
                    bArr[i5] = (byte) i6;
                    this.c = i7;
                    return;
                }
                int i8 = i2 + 2;
                try {
                    bArr[i5] = (byte) (i6 | 128);
                    int i9 = i >>> 14;
                    if ((i9 & (-128)) == 0) {
                        int i10 = i2 + 3;
                        bArr[i8] = (byte) i9;
                        this.c = i10;
                        return;
                    }
                    int i11 = i2 + 3;
                    try {
                        bArr[i8] = (byte) (i9 | 128);
                        int i12 = i >>> 21;
                        if ((i12 & (-128)) == 0) {
                            int i13 = i2 + 4;
                            bArr[i11] = (byte) i12;
                            this.c = i13;
                            return;
                        } else {
                            i8 = i2 + 4;
                            bArr[i11] = (byte) (i12 | 128);
                            int i14 = i2 + 5;
                            bArr[i8] = (byte) (i >>> 28);
                            this.c = i14;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i3 = i11;
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i3 = i8;
                }
                throw new ae1(i3, this.b, 1, indexOutOfBoundsException, 6);
            } catch (IndexOutOfBoundsException e3) {
                i3 = i;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    public void O(long j) throws ae1 {
        int i = this.c;
        try {
            byte[] bArr = (byte[]) this.e;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.c = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(i, this.b, 8, e, 5);
        }
    }

    public void P(int i, long j) throws ae1 {
        N(i << 3);
        R(j);
    }

    public void Q(int i, byte[] bArr) {
        try {
            System.arraycopy(bArr, 0, (byte[]) this.e, this.c, i);
            this.c += i;
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(this.c, this.b, i, e, 5);
        }
    }

    public void R(long j) throws ae1 {
        long j2 = j & (-128);
        int i = this.c;
        byte[] bArr = (byte[]) this.e;
        try {
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.c = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            int i2 = i + 1;
            long j3 = j >>> 7;
            long j4 = j3 & (-128);
            int i3 = (int) j3;
            if (j4 == 0) {
                bArr[i2] = (byte) i3;
                this.c = i + 2;
                return;
            }
            bArr[i2] = (byte) (i3 | 128);
            int i4 = i + 2;
            long j5 = j >>> 14;
            long j6 = j5 & (-128);
            int i5 = (int) j5;
            if (j6 == 0) {
                bArr[i4] = (byte) i5;
                this.c = i + 3;
                return;
            }
            bArr[i4] = (byte) (i5 | 128);
            int i6 = i + 3;
            long j7 = j >>> 21;
            long j8 = j7 & (-128);
            int i7 = (int) j7;
            if (j8 == 0) {
                bArr[i6] = (byte) i7;
                this.c = i + 4;
                return;
            }
            bArr[i6] = (byte) (i7 | 128);
            int i8 = i + 4;
            long j9 = j >>> 28;
            long j10 = j9 & (-128);
            int i9 = (int) j9;
            if (j10 == 0) {
                bArr[i8] = (byte) i9;
                this.c = i + 5;
                return;
            }
            bArr[i8] = (byte) (i9 | 128);
            int i10 = i + 5;
            long j11 = j >>> 35;
            long j12 = j11 & (-128);
            int i11 = (int) j11;
            if (j12 == 0) {
                bArr[i10] = (byte) i11;
                this.c = i + 6;
                return;
            }
            bArr[i10] = (byte) (i11 | 128);
            int i12 = i + 6;
            long j13 = j >>> 42;
            long j14 = j13 & (-128);
            int i13 = (int) j13;
            if (j14 == 0) {
                bArr[i12] = (byte) i13;
                this.c = i + 7;
                return;
            }
            bArr[i12] = (byte) (i13 | 128);
            int i14 = i + 7;
            long j15 = j >>> 49;
            long j16 = j15 & (-128);
            int i15 = (int) j15;
            if (j16 == 0) {
                bArr[i14] = (byte) i15;
                this.c = i + 8;
                return;
            }
            bArr[i14] = (byte) (i15 | 128);
            int i16 = i + 8;
            long j17 = j >>> 56;
            int i17 = (int) j17;
            if (((-128) & j17) == 0) {
                bArr[i16] = (byte) i17;
                this.c = i + 9;
            } else {
                bArr[i16] = (byte) (i17 | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.c = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(i, this.b, 1, e, 6);
        }
    }

    public void S(String str) throws ae1 {
        int i;
        char c;
        int i2;
        char c2;
        int i3;
        int i4;
        char cCharAt;
        int i5 = r88.a;
        int i6 = this.c;
        try {
            int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(str.length()) * 9)) >>> 6;
            int i7 = i6 + iNumberOfLeadingZeros;
            this.c = i7;
            byte[] bArr = (byte[]) this.e;
            int length = bArr.length - i7;
            int length2 = str.length();
            int i8 = 0;
            while (true) {
                i = i7 + length;
                c = 128;
                if (i8 >= length2 || (i4 = i8 + i7) >= i || (cCharAt = str.charAt(i8)) >= 128) {
                    break;
                }
                bArr[i4] = (byte) cCharAt;
                i8++;
            }
            if (i8 == length2) {
                i2 = length2 + i7;
            } else {
                int i9 = i7 + i8;
                while (true) {
                    if (i8 >= length2) {
                        i2 = i9;
                    } else {
                        char cCharAt2 = str.charAt(i8);
                        if (cCharAt2 < c && i9 < i) {
                            bArr[i9] = (byte) cCharAt2;
                            c2 = c;
                            i9++;
                        } else if (cCharAt2 < 2048 && i9 <= i - 2) {
                            bArr[i9] = (byte) ((cCharAt2 >>> 6) | 960);
                            bArr[i9 + 1] = (byte) ((cCharAt2 & '?') | c);
                            c2 = c;
                            i9 += 2;
                        } else if ((cCharAt2 < 55296 || cCharAt2 > 57343) && i9 <= i - 3) {
                            int i10 = i9 + 3;
                            bArr[i9] = (byte) ((cCharAt2 >>> '\f') | 480);
                            bArr[i9 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                            bArr[i9 + 2] = (byte) ((cCharAt2 & '?') | 128);
                            i9 = i10;
                            c2 = 128;
                        } else {
                            if (i9 <= i - 4) {
                                i8++;
                                if (i8 != str.length()) {
                                    char cCharAt3 = str.charAt(i8);
                                    if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                        int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                        int i11 = i9 + 3;
                                        bArr[i9] = (byte) ((codePoint >>> 18) | 240);
                                        c2 = 128;
                                        bArr[i9 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                        bArr[i9 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                        i9 += 4;
                                        bArr[i11] = (byte) ((codePoint & 63) | 128);
                                    }
                                }
                                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                                length2 = bytes.length;
                                if (length2 - i7 > length) {
                                    throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                                }
                                System.arraycopy(bytes, 0, bArr, i7, length2);
                            } else {
                                if (cCharAt2 < 55296 || cCharAt2 > 57343 || ((i3 = i8 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i3)))) {
                                    throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                                }
                                byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
                                length2 = bytes2.length;
                                if (length2 - i7 > length) {
                                    throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                                }
                                System.arraycopy(bytes2, 0, bArr, i7, length2);
                            }
                            i2 = length2 + i7;
                        }
                        i8++;
                        c = c2;
                        length2 = length2;
                    }
                }
            }
            int i12 = (i2 - i6) - iNumberOfLeadingZeros;
            int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(i12) * 9)) >>> 6;
            if (iNumberOfLeadingZeros2 != iNumberOfLeadingZeros) {
                System.arraycopy(bArr, i7, bArr, i6 + iNumberOfLeadingZeros2, i12);
            }
            this.c = i6;
            I(i12);
            this.c = i6 + iNumberOfLeadingZeros2 + i12;
        } catch (IndexOutOfBoundsException e) {
            throw new ae1("CodedOutputStream was writing to a flat byte array and ran out of space.", e);
        }
    }

    public void a(int i) {
        new Handler(Looper.getMainLooper()).post(new yh(this, i, 3));
    }

    public void b(int i) {
        int i2 = this.b;
        int i3 = this.c;
        boolean z = false;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbN = hi0.n(i, i2, "Invalid offset: ", ". Valid range is [", " , ");
        sbN.append(i3);
        sbN.append("]");
        wv3.a(sbN.toString());
    }

    public int c() {
        vz vzVar = (vz) this.e;
        String str = (String) this.d;
        if (vzVar == null) {
            return str.length();
        }
        return (vzVar.b - vzVar.b()) + (str.length() - (this.c - this.b));
    }

    public boolean d(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i3 = i - 1;
            if (!Character.isSurrogate(charSequence.charAt(i3))) {
                if (!iq2.d()) {
                    return false;
                }
                iq2 iq2VarA = iq2.a();
                if (iq2VarA.c() != 1 || iq2VarA.b(charSequence, i3) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean e(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return l59.d(Character.codePointBefore((CharSequence) this.d, i));
    }

    public boolean f(int i) {
        b(i);
        if (!((BreakIterator) this.e).isBoundary(i)) {
            return false;
        }
        if (h(i) && h(i - 1) && h(i + 1)) {
            return false;
        }
        return i <= 0 || i >= ((CharSequence) this.d).length() - 1 || !(g(i) || g(i + 1));
    }

    public boolean g(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = i - 1;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(charSequence.charAt(i2));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (oz3.d(unicodeBlockOf, unicodeBlock) && oz3.d(Character.UnicodeBlock.of(charSequence.charAt(i)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return oz3.d(Character.UnicodeBlock.of(charSequence.charAt(i)), unicodeBlock) && oz3.d(Character.UnicodeBlock.of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA);
    }

    public boolean h(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i)) && !Character.isSurrogate(charSequence.charAt(i))) {
            if (!iq2.d()) {
                return false;
            }
            iq2 iq2VarA = iq2.a();
            if (iq2VarA.c() != 1 || iq2VarA.b(charSequence, i) == -1) {
                return false;
            }
        }
        return true;
    }

    public boolean i(int i) {
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        return l59.d(Character.codePointAt((CharSequence) this.d, i));
    }

    public void j(int i, int i2, int i3, int i4) {
        int i5 = this.c;
        if (i < 0) {
            int i6 = this.b;
            i += i6;
            i2 += 4 - ((i6 + 4) % 8);
        }
        if (i2 < 0) {
            i2 += i5;
            i += 4 - ((i5 + 4) % 8);
        }
        ((byte[]) this.e)[(i * i5) + i2] = (byte) ((((String) this.d).charAt(i3) & (1 << (8 - i4))) == 0 ? 0 : 1);
    }

    public int k(int i) {
        b(i);
        int iFollowing = ((BreakIterator) this.e).following(i);
        return (h(iFollowing + (-1)) && h(iFollowing) && !g(iFollowing)) ? k(iFollowing) : iFollowing;
    }

    public void m(Typeface typeface) {
        int i = this.b;
        if (i != -1) {
            typeface = zp.a(typeface, i, (this.c & 2) != 0);
        }
        aq aqVar = (aq) this.e;
        WeakReference weakReference = (WeakReference) this.d;
        if (aqVar.m) {
            aqVar.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = aqVar.j;
                if (zIsAttachedToWindow) {
                    textView.post(new wp(textView, typeface, i2));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }

    public int n(int i) {
        b(i);
        int iPreceding = ((BreakIterator) this.e).preceding(i);
        return (h(iPreceding) && d(iPreceding) && !g(iPreceding)) ? n(iPreceding) : iPreceding;
    }

    public void o(int i, int i2, String str) {
        if (i > i2) {
            wv3.a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            wv3.a("start must be non-negative, but was " + i);
        }
        vz vzVar = (vz) this.e;
        if (vzVar == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(((String) this.d).length() - i2, 64);
            String str2 = (String) this.d;
            int i3 = i - iMin;
            str2.getClass();
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.d;
            int i4 = iMax - iMin2;
            int i5 = iMin2 + i2;
            str3.getClass();
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            vz vzVar2 = new vz();
            vzVar2.b = iMax;
            vzVar2.e = cArr;
            vzVar2.c = length;
            vzVar2.d = i4;
            this.e = vzVar2;
            this.b = i3;
            this.c = i5;
            return;
        }
        int i6 = this.b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > vzVar.b - vzVar.b()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            o(i, i2, str);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > vzVar.b()) {
            int iB = length2 - vzVar.b();
            int i9 = vzVar.b;
            do {
                i9 *= 2;
            } while (i9 - vzVar.b < iB);
            char[] cArr2 = new char[i9];
            System.arraycopy((char[]) vzVar.e, 0, cArr2, 0, vzVar.c);
            int i10 = vzVar.b;
            int i11 = vzVar.d;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            System.arraycopy((char[]) vzVar.e, i11, cArr2, i13, (i12 + i11) - i11);
            vzVar.e = cArr2;
            vzVar.b = i9;
            vzVar.d = i13;
        }
        int i14 = vzVar.c;
        if (i7 < i14 && i8 <= i14) {
            int i15 = i14 - i8;
            char[] cArr3 = (char[]) vzVar.e;
            System.arraycopy(cArr3, i8, cArr3, vzVar.d - i15, i15);
            vzVar.c = i7;
            vzVar.d -= i15;
        } else if (i7 >= i14 || i8 < i14) {
            int iB2 = vzVar.b() + i7;
            int iB3 = vzVar.b() + i8;
            int i16 = vzVar.d;
            int i17 = iB2 - i16;
            char[] cArr4 = (char[]) vzVar.e;
            System.arraycopy(cArr4, i16, cArr4, vzVar.c, i17);
            vzVar.c += i17;
            vzVar.d = iB3;
        } else {
            vzVar.d = vzVar.b() + i8;
            vzVar.c = i7;
        }
        str.getChars(0, str.length(), (char[]) vzVar.e, vzVar.c);
        vzVar.c = str.length() + vzVar.c;
    }

    public void p(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        j(i4, i5, i3, 1);
        int i6 = i2 - 1;
        j(i4, i6, i3, 2);
        int i7 = i - 1;
        j(i7, i5, i3, 3);
        j(i7, i6, i3, 4);
        j(i7, i2, i3, 5);
        j(i, i5, i3, 6);
        j(i, i6, i3, 7);
        j(i, i2, i3, 8);
    }

    public void q() {
        switch (this.a) {
            case 4:
                int i = this.b;
                int i2 = this.c;
                if (i - i2 > 0) {
                    ev2.r("Did not write as much data as expected.");
                    break;
                } else if (i - i2 < 0) {
                    ev2.r("Wrote more data than expected.");
                    break;
                }
                break;
            default:
                int i3 = this.b;
                int i4 = this.c;
                if (i3 - i4 > 0) {
                    ev2.r("Did not write as much data as expected.");
                    break;
                } else if (i3 - i4 < 0) {
                    ev2.r("Wrote more data than expected.");
                    break;
                }
                break;
        }
    }

    public void s(byte b) throws ae1 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i = this.c;
        try {
            int i2 = i + 1;
            try {
                ((byte[]) this.e)[i] = b;
                this.c = i2;
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                i = i2;
                throw new ae1(i, this.b, 1, indexOutOfBoundsException, 6);
            }
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
        }
    }

    public void t(int i, int i2) {
        I((i << 3) | i2);
    }

    public String toString() {
        switch (this.a) {
            case 2:
                vz vzVar = (vz) this.e;
                String str = (String) this.d;
                if (vzVar == null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, this.b);
                sb.append((char[]) vzVar.e, 0, vzVar.c);
                char[] cArr = (char[]) vzVar.e;
                int i = vzVar.d;
                sb.append(cArr, i, vzVar.b - i);
                String str2 = (String) this.d;
                sb.append((CharSequence) str2, this.c, str2.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(int i, int i2) throws ae1 {
        I(i << 3);
        H(i2);
    }

    public void v(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, (byte[]) this.e, this.c, i2);
            this.c += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(this.c, this.b, i2, e, 6);
        }
    }

    public void w(int i, int i2) {
        I(i << 3);
        I(i2);
    }

    public void x(int i, int i2) throws ae1 {
        I((i << 3) | 5);
        J(i2);
    }

    public void y(int i, long j) throws ae1 {
        I(i << 3);
        M(j);
    }

    public void z(int i, long j) throws ae1 {
        I((i << 3) | 1);
        O(j);
    }

    public vp(int i, byte[] bArr) {
        int length = bArr.length;
        if (((length - i) | i) >= 0) {
            this.e = bArr;
            this.c = 0;
            this.b = i;
        } else {
            Locale locale = Locale.US;
            ev2.o(hi0.i(length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
    }

    public vp(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            int i3 = i + i2;
            int length = bArr.length;
            if ((i | i2 | (length - i3)) >= 0) {
                this.e = bArr;
                this.c = i;
                this.b = i3;
                return;
            } else {
                Locale locale = Locale.US;
                StringBuilder sbN = hi0.n(length, i, "Array range is invalid. Buffer.length=", ", offset=", ", length=");
                sbN.append(i2);
                throw new IllegalArgumentException(sbN.toString());
            }
        }
        b66.d("buffer");
        throw null;
    }

    public vp(int i, int i2, String str) {
        this.d = str;
        this.c = i;
        this.b = i2;
        byte[] bArr = new byte[i * i2];
        this.e = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    public /* synthetic */ vp() {
    }

    public vp(aq aqVar, int i, int i2, WeakReference weakReference) {
        this.e = aqVar;
        this.b = i;
        this.c = i2;
        this.d = weakReference;
    }

    public void l(int i) {
    }
}
