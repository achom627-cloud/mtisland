package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class je1 {
    public static final dt a;
    public static final dt b;
    public static final dt c;
    public static final dt d;
    public static final dt e;

    static {
        ArrayList arrayListU;
        ArrayList arrayListU2;
        Iterable p91Var = new p91('a', 'z');
        p91 p91Var2 = new p91('A', 'Z');
        if (p91Var instanceof Collection) {
            arrayListU = df1.U((Collection) p91Var, p91Var2);
        } else {
            ArrayList arrayList = new ArrayList();
            df1.w(arrayList, p91Var);
            df1.w(arrayList, p91Var2);
            arrayListU = arrayList;
        }
        dt dtVarC = c4a.c(df1.U(arrayListU, new p91('0', '9')));
        a = dtVarC;
        Iterable p91Var3 = new p91('a', 'f');
        p91 p91Var4 = new p91('A', 'F');
        if (p91Var3 instanceof Collection) {
            arrayListU2 = df1.U((Collection) p91Var3, p91Var4);
        } else {
            ArrayList arrayList2 = new ArrayList();
            df1.w(arrayList2, p91Var3);
            df1.w(arrayList2, p91Var4);
            arrayListU2 = arrayList2;
        }
        b = c4a.c(df1.U(arrayListU2, new p91('0', '9')));
        c = c4a.d(":/?#[]@!$&'()*,;=-._~+");
        d = c4a.d(":@!$&'()*+,;=-._~");
        c4a.d("!#$&+-.^_`|~");
        e = dtVarC.b(c4a.d("-._~"));
    }

    public static final void a(StringBuilder sb, byte b2) {
        sb.append('%');
        int i = (b2 & 255) >> 4;
        sb.append((char) ((i < 0 || i >= 10) ? ((char) (i + 65)) - '\n' : i + 48));
        int i2 = b2 & 15;
        sb.append((char) ((i2 < 0 || i2 >= 10) ? ((char) (i2 + 65)) - '\n' : i2 + 48));
    }

    public static final int b(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        if ('a' > c2 || c2 >= 'g') {
            return -1;
        }
        return c2 - 'W';
    }

    public static final String c(String str, int i, int i2, boolean z) throws k30 {
        int i3 = i;
        while (i3 < i2) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (z && cCharAt == '+')) {
                int i4 = i2 - i;
                if (i4 > 255) {
                    i4 /= 3;
                }
                StringBuilder sb = new StringBuilder(i4);
                if (i3 > i) {
                    sb.append((CharSequence) str, i, i3);
                }
                byte[] bArr = null;
                while (i3 < i2) {
                    char cCharAt2 = str.charAt(i3);
                    if (z && cCharAt2 == '+') {
                        sb.append(' ');
                    } else if (cCharAt2 == '%') {
                        if (bArr == null) {
                            bArr = new byte[(i2 - i3) / 3];
                        }
                        int i5 = 0;
                        while (i3 < i2 && str.charAt(i3) == '%') {
                            int i6 = i3 + 2;
                            if (i6 >= i2) {
                                StringBuilder sb2 = new StringBuilder("Incomplete trailing HEX escape: ");
                                sb2.append(str.subSequence(i3, str.length()).toString());
                                sb2.append(", in ");
                                sb2.append((Object) str);
                                throw new k30(kq5.l(i3, " at ", sb2));
                            }
                            int i7 = i3 + 1;
                            int iB = b(str.charAt(i7));
                            int iB2 = b(str.charAt(i6));
                            if (iB == -1 || iB2 == -1) {
                                throw new k30("Wrong HEX escape: %" + str.charAt(i7) + str.charAt(i6) + ", in " + ((Object) str) + ", at " + i3);
                            }
                            bArr[i5] = (byte) ((iB * 16) + iB2);
                            i3 += 3;
                            i5++;
                        }
                        sb.append(y27.l(bArr, i5, 4));
                    } else {
                        sb.append(cCharAt2);
                    }
                    i3++;
                }
                return sb.toString();
            }
            i3++;
        }
        return (i == 0 && i2 == str.length()) ? str.toString() : str.substring(i, i2);
    }

    public static String d(String str) {
        int length = str.length();
        Charset charset = fa1.a;
        str.getClass();
        charset.getClass();
        return c(str, 0, length, false);
    }

    public static String e(int i, int i2, int i3, String str) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        Charset charset = fa1.a;
        str.getClass();
        charset.getClass();
        return c(str, i, i2, z);
    }

    public static final String f(String str, boolean z) {
        str.getClass();
        byte[] bArrI = u6a.i(str, fa1.a);
        StringBuilder sb = new StringBuilder(bArrI.length);
        for (byte b2 : bArrI) {
            if (e.a(b2)) {
                sb.append((char) b2);
            } else if (z && b2 == 32) {
                sb.append('+');
            } else {
                a(sb, b2);
            }
        }
        return sb.toString();
    }

    public static String g(String str, int i) {
        int i2;
        int i3 = 0;
        boolean z = (i & 1) == 0;
        boolean z2 = (i & 2) != 0;
        StringBuilder sb = new StringBuilder();
        Charset charset = fa1.a;
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if ((!z && cCharAt == '/') || a.a(cCharAt) || d.a(cCharAt)) {
                sb.append(cCharAt);
                i3++;
            } else {
                if (!z2 && cCharAt == '%' && (i2 = i3 + 2) < str.length()) {
                    int i4 = i3 + 1;
                    char cCharAt2 = str.charAt(i4);
                    dt dtVar = b;
                    if (dtVar.a(cCharAt2) && dtVar.a(str.charAt(i2))) {
                        sb.append(cCharAt);
                        sb.append(str.charAt(i4));
                        sb.append(str.charAt(i2));
                        i3 += 3;
                    }
                }
                if (cCharAt < 128) {
                    a(sb, (byte) cCharAt);
                    i3++;
                } else {
                    int i5 = (55296 > cCharAt || cCharAt >= 57344) ? 1 : 2;
                    CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
                    charsetEncoderNewEncoder.getClass();
                    int i6 = i5 + i3;
                    d90 d90Var = new d90();
                    if (i3 < i6) {
                        do {
                            byte[] bArrN = o58.n(charsetEncoderNewEncoder, str, i3, i6);
                            d90Var.F(bArrN.length, bArrN);
                            int length = bArrN.length;
                            if (length < 0) {
                                ev2.r("Check failed.");
                                return null;
                            }
                            i3 += length;
                        } while (i3 < i6);
                    }
                    while (!d90Var.J()) {
                        while (!d90Var.J()) {
                            a(sb, d90Var.readByte());
                        }
                    }
                    i3 = i6;
                }
            }
        }
        return sb.toString();
    }
}
