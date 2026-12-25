package defpackage;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ze8 {
    public static final BitSet h = BitSet.valueOf(new long[]{287948901175001088L});
    public static final BitSet i = BitSet.valueOf(new long[]{0, 576460743847706622L});
    public static final BitSet j = BitSet.valueOf(new long[]{288063250384289792L, 576460743847706622L});
    public static final BitSet k = BitSet.valueOf(new long[]{288054454291267584L, 5188146764422578174L});
    public static final BitSet l;
    public static final BitSet m;
    public static final BitSet n;
    public static final BitSet o;
    public static final BitSet p;
    public static final BitSet q;
    public static final char[] r;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    static {
        BitSet.valueOf(new long[]{-8935000888854970368L, 671088641});
        BitSet.valueOf(new long[]{2882338748320710656L});
        BitSet.valueOf(new long[]{-6052662140534259712L, 671088641});
        l = BitSet.valueOf(new long[]{3170393202611978240L, 5188146764422578174L});
        m = BitSet.valueOf(new long[]{3458623578763689984L, 5188146764422578174L});
        n = BitSet.valueOf(new long[]{3458623578763689984L, 5188146764422578175L});
        o = BitSet.valueOf(new long[]{3458764316252045312L, 5188146764422578175L});
        BitSet bitSetValueOf = BitSet.valueOf(new long[]{-5764607720602730496L, 5188146764422578175L});
        p = bitSetValueOf;
        q = bitSetValueOf;
        r = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public ze8(ye8 ye8Var) {
        String str = ye8Var.a;
        c89.n(str, "scheme");
        this.a = str;
        this.b = ye8Var.e;
        String str2 = ye8Var.f;
        this.c = str2;
        this.d = ye8Var.g;
        String str3 = ye8Var.b;
        this.e = str3;
        this.f = ye8Var.c;
        this.g = ye8Var.d;
        if (str2 == null) {
            if (str3.startsWith("//")) {
                ev2.o("No authority -- Path cannot start with '//'");
                throw null;
            }
        } else {
            if (str3.isEmpty() || str3.startsWith("/")) {
                return;
            }
            ev2.o("Has authority -- Non-empty path must start with '/'");
            throw null;
        }
    }

    public static ze8 a(String str) {
        int i2;
        ye8 ye8Var = new ye8(0);
        int length = str.length();
        int i3 = 0;
        while (true) {
            i2 = -1;
            if (i3 < length) {
                char cCharAt = str.charAt(i3);
                if (cCharAt == ':') {
                    break;
                }
                if (cCharAt != '/' && cCharAt != '?' && cCharAt != '#') {
                    i3++;
                }
            }
            i3 = -1;
            break;
        }
        if (i3 < 0) {
            ev2.o("Missing required scheme.");
            return null;
        }
        ye8Var.a(str.substring(0, i3));
        int i4 = i3 + 1;
        int i5 = i3 + 2;
        if (i5 < length && str.charAt(i4) == '/' && str.charAt(i5) == '/') {
            int i6 = i3 + 3;
            i4 = i6;
            while (i4 < length) {
                char cCharAt2 = str.charAt(i4);
                if (cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '#') {
                    break;
                }
                i4++;
            }
            String strSubstring = str.substring(i6, i4);
            int iIndexOf = strSubstring.indexOf(64);
            if (iIndexOf >= 0) {
                String strSubstring2 = strSubstring.substring(0, iIndexOf);
                e(strSubstring2, "userInfo", m, null);
                ye8Var.e = strSubstring2;
            } else {
                ye8Var.e = null;
            }
            int i7 = iIndexOf >= 0 ? iIndexOf + 1 : 0;
            for (int length2 = strSubstring.length() - 1; length2 >= i7; length2--) {
                char cCharAt3 = strSubstring.charAt(length2);
                if (cCharAt3 == ':') {
                    i2 = length2;
                    break;
                }
                if (cCharAt3 == ']' || !h.get(cCharAt3)) {
                    break;
                }
            }
            if (i2 < 0) {
                ye8Var.b(strSubstring.substring(i7));
                ye8Var.g = null;
            } else {
                ye8Var.b(strSubstring.substring(i7, i2));
                String strSubstring3 = strSubstring.substring(i2 + 1);
                if (!strSubstring3.isEmpty()) {
                    try {
                        Integer.parseInt(strSubstring3);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid port", e);
                    }
                }
                ye8Var.g = strSubstring3;
            }
        }
        int i8 = i4;
        while (i8 < length) {
            char cCharAt4 = str.charAt(i8);
            if (cCharAt4 == '?' || cCharAt4 == '#') {
                break;
            }
            i8++;
        }
        String strSubstring4 = str.substring(i4, i8);
        c(strSubstring4, null);
        ye8Var.b = strSubstring4;
        if (i8 < length && str.charAt(i8) == '?') {
            int i9 = i8 + 1;
            int i10 = i9;
            while (i10 < length && str.charAt(i10) != '#') {
                i10++;
            }
            String strSubstring5 = str.substring(i9, i10);
            e(strSubstring5, "query", p, null);
            ye8Var.c = strSubstring5;
            i8 = i10;
        }
        if (i8 < length && str.charAt(i8) == '#') {
            String strSubstring6 = str.substring(i8 + 1);
            e(strSubstring6, "fragment", q, null);
            ye8Var.d = strSubstring6;
        }
        return ye8Var.c();
    }

    public static String b(String str, BitSet bitSet) {
        if (str == null) {
            return null;
        }
        CharsetEncoder charsetEncoderNewEncoder = StandardCharsets.UTF_8.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        try {
            ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str));
            StringBuilder sb = new StringBuilder();
            while (byteBufferEncode.hasRemaining()) {
                byte b = byteBufferEncode.get();
                int i2 = b & 255;
                if (bitSet.get(i2)) {
                    sb.append((char) i2);
                } else {
                    sb.append('%');
                    char[] cArr = r;
                    sb.append(cArr[(b & 240) >> 4]);
                    sb.append(cArr[b & 15]);
                }
            }
            return sb.toString();
        } catch (MalformedInputException e) {
            throw new IllegalArgumentException("Malformed input", e);
        } catch (CharacterCodingException e2) {
            throw new ii1(e2);
        }
    }

    public static void c(String str, js8 js8Var) {
        String strSubstring;
        int length;
        int iStartsWith = str.startsWith("/");
        while (iStartsWith < str.length()) {
            int iIndexOf = str.indexOf(47, iStartsWith);
            if (iIndexOf >= 0) {
                strSubstring = str.substring(iStartsWith, iIndexOf);
                length = iIndexOf + 1;
            } else {
                strSubstring = str.substring(iStartsWith);
                length = str.length();
            }
            if (js8Var != null) {
                js8Var.c(f(strSubstring));
            } else {
                e(strSubstring, "path segment", n, null);
            }
            iStartsWith = length;
        }
        if (!str.endsWith("/") || js8Var == null) {
            return;
        }
        js8Var.c("");
    }

    public static void e(String str, String str2, BitSet bitSet, ByteBuffer byteBuffer) {
        int i2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '%') {
                int i3 = i2 + 2;
                if (i3 >= str.length()) {
                    StringBuilder sb = new StringBuilder(str2.length() + String.valueOf(i2).length() + 38 + 2 + str.length());
                    sb.append("Invalid percent-encoding at index ");
                    sb.append(i2);
                    sb.append(" of ");
                    sb.append(str2);
                    ev2.o(kq5.q(sb, ": ", str));
                    return;
                }
                int iDigit = Character.digit(str.charAt(i2 + 1), 16);
                int iDigit2 = Character.digit(str.charAt(i3), 16);
                if (iDigit == -1 || iDigit2 == -1) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + str2.length() + 31 + 5 + str.length());
                    sb2.append("Invalid hex digit in ");
                    sb2.append(str2);
                    sb2.append(" at index ");
                    sb2.append(i2);
                    ev2.o(kq5.q(sb2, " of: ", str));
                    return;
                }
                if (byteBuffer != null) {
                    byteBuffer.put((byte) ((iDigit << 4) | iDigit2));
                }
                i2 = i3;
            } else {
                if (bitSet != null && !bitSet.get(cCharAt)) {
                    StringBuilder sb3 = new StringBuilder(str2.length() + 31 + String.valueOf(i2).length());
                    sb3.append("Invalid character in ");
                    sb3.append(str2);
                    sb3.append(" at index ");
                    sb3.append(i2);
                    throw new IllegalArgumentException(sb3.toString());
                }
                if (byteBuffer != null) {
                    byteBuffer.put((byte) cCharAt);
                }
            }
            i2++;
        }
    }

    public static String f(String str) {
        if (str == null || str.indexOf(37) == -1) {
            return str;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length());
        e(str, "input", null, byteBufferAllocate);
        byteBufferAllocate.flip();
        try {
            CharsetDecoder charsetDecoderNewDecoder = StandardCharsets.UTF_8.newDecoder();
            CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
            return charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(byteBufferAllocate).toString();
        } catch (CharacterCodingException e) {
            throw new ii1(e);
        }
    }

    public final void d(StringBuilder sb) {
        String str = this.b;
        if (str != null) {
            sb.append(str);
            sb.append('@');
        }
        String str2 = this.c;
        if (str2 != null) {
            sb.append(str2);
        }
        String str3 = this.d;
        if (str3 != null) {
            sb.append(':');
            sb.append(str3);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ze8)) {
            return false;
        }
        ze8 ze8Var = (ze8) obj;
        return Objects.equals(this.a, ze8Var.a) && Objects.equals(this.b, ze8Var.b) && Objects.equals(this.c, ze8Var.c) && Objects.equals(this.d, ze8Var.d) && Objects.equals(this.e, ze8Var.e) && Objects.equals(this.f, ze8Var.f) && Objects.equals(this.g, ze8Var.g);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(':');
        if (this.c != null) {
            sb.append("//");
            d(sb);
        }
        sb.append(this.e);
        String str = this.f;
        if (str != null) {
            sb.append('?');
            sb.append(str);
        }
        String str2 = this.g;
        if (str2 != null) {
            sb.append('#');
            sb.append(str2);
        }
        return sb.toString();
    }
}
