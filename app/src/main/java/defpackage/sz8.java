package defpackage;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sz8 {
    public static final vt8 a = new vt8('.');
    public static final vt8 b = new vt8(':');

    static {
        v2 v2Var = new v2(4);
        byte[] bArrA = a("127.0.0.1", v2Var);
        if (bArrA == null) {
            Locale locale = Locale.ROOT;
            ev2.o("'127.0.0.1' is not an IP string literal.");
            return;
        }
        v2 v2Var2 = new v2(4);
        byte[] bArrA2 = a("0.0.0.0", v2Var2);
        if (bArrA2 != null) {
        } else {
            Locale locale2 = Locale.ROOT;
            ev2.o("'0.0.0.0' is not an IP string literal.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0175 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0099 A[PHI: r14
      0x0099: PHI (r14v2 java.lang.String) = (r14v0 java.lang.String), (r14v14 java.lang.String) binds: [B:20:0x0037, B:25:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0135  */
    /* JADX WARN: Code duplicated, block: B:76:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x013d A[Catch: NumberFormatException -> 0x018a, TryCatch #0 {NumberFormatException -> 0x018a, blocks: (B:73:0x012f, B:77:0x0137, B:79:0x013d, B:81:0x0143, B:82:0x0147, B:86:0x0150, B:95:0x0172, B:87:0x0156, B:93:0x0160, B:94:0x016e, B:96:0x0175, B:97:0x017a), top: B:107:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0143 A[Catch: NumberFormatException -> 0x018a, TryCatch #0 {NumberFormatException -> 0x018a, blocks: (B:73:0x012f, B:77:0x0137, B:79:0x013d, B:81:0x0143, B:82:0x0147, B:86:0x0150, B:95:0x0172, B:87:0x0156, B:93:0x0160, B:94:0x016e, B:96:0x0175, B:97:0x017a), top: B:107:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:84:0x014d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0150 A[Catch: NumberFormatException -> 0x018a, LOOP:4: B:85:0x014e->B:86:0x0150, LOOP_END, TryCatch #0 {NumberFormatException -> 0x018a, blocks: (B:73:0x012f, B:77:0x0137, B:79:0x013d, B:81:0x0143, B:82:0x0147, B:86:0x0150, B:95:0x0172, B:87:0x0156, B:93:0x0160, B:94:0x016e, B:96:0x0175, B:97:0x017a), top: B:107:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0156 A[Catch: NumberFormatException -> 0x018a, TryCatch #0 {NumberFormatException -> 0x018a, blocks: (B:73:0x012f, B:77:0x0137, B:79:0x013d, B:81:0x0143, B:82:0x0147, B:86:0x0150, B:95:0x0172, B:87:0x0156, B:93:0x0160, B:94:0x016e, B:96:0x0175, B:97:0x017a), top: B:107:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:89:0x015a  */
    public static byte[] a(String str, v2 v2Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ByteBuffer byteBufferAllocate;
        int iIndexOf;
        int i6;
        int i7;
        int i8 = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            i = 1;
            if (i8 >= str.length()) {
                i8 = -1;
                break;
            }
            char cCharAt = str.charAt(i8);
            if (cCharAt == '.') {
                z = true;
            } else {
                if (cCharAt != ':') {
                    if (cCharAt == '%') {
                        break;
                    }
                    if (Character.digit(cCharAt, 16) == -1) {
                    }
                    return null;
                }
                if (z) {
                    return null;
                }
                z = false;
                z2 = true;
            }
            i8++;
        }
        if (z2) {
            if (z) {
                int iLastIndexOf = str.lastIndexOf(58) + 1;
                String strSubstring = str.substring(0, iLastIndexOf);
                byte[] bArrB = b(str.substring(iLastIndexOf));
                if (bArrB == null) {
                    str = null;
                } else {
                    String hexString = Integer.toHexString(((bArrB[0] & 255) << 8) | (bArrB[1] & 255));
                    String hexString2 = Integer.toHexString((bArrB[3] & 255) | ((bArrB[2] & 255) << 8));
                    StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + strSubstring.length() + 1 + String.valueOf(hexString2).length());
                    sb.append(strSubstring);
                    sb.append(hexString);
                    sb.append(':');
                    sb.append(hexString2);
                    str = sb.toString();
                }
                if (str != null) {
                    if (i8 != -1) {
                        if (v2Var != null) {
                            v2Var.b = str.substring(i8 + 1);
                        }
                        str = str.substring(0, i8);
                    }
                    i3 = 0;
                    for (i2 = 0; i2 < str.length(); i2++) {
                        if (b.c(str.charAt(i2))) {
                            i3++;
                        }
                    }
                    if (i3 >= 2 && i3 <= 8) {
                        int i9 = i3 + 1;
                        i4 = 8 - i9;
                        i5 = 0;
                        boolean z3 = false;
                        while (i5 < str.length() - 1) {
                            if (str.charAt(i5) != ':' && str.charAt(i5 + 1) == ':') {
                                if (!z3) {
                                    int i10 = i4 + 1;
                                    if (i5 == 0) {
                                        i10 = i4 + 2;
                                        i5 = 0;
                                    }
                                    if (i5 == str.length() - 2) {
                                        i10++;
                                    }
                                    i4 = i10;
                                    z3 = true;
                                }
                            }
                            i5++;
                        }
                        if ((str.charAt(0) == ':' || str.charAt(1) == ':') && ((str.charAt(str.length() - 1) != ':' || str.charAt(str.length() - 2) == ':') && (!z3 ? i9 == 8 : i4 > 0))) {
                            byteBufferAllocate = ByteBuffer.allocate(16);
                            try {
                                if (str.charAt(0) != ':') {
                                    i = 0;
                                }
                                while (i < str.length()) {
                                    iIndexOf = str.indexOf(58, i);
                                    if (iIndexOf == -1) {
                                        iIndexOf = str.length();
                                    }
                                    if (str.charAt(i) == ':') {
                                        for (i7 = 0; i7 < i4; i7++) {
                                            byteBufferAllocate.putShort((short) 0);
                                        }
                                    } else {
                                        i6 = iIndexOf - i;
                                        if (i6 > 0 || i6 > 4) {
                                            throw new NumberFormatException();
                                        }
                                        int iDigit = 0;
                                        while (i < iIndexOf) {
                                            iDigit = (iDigit << 4) | Character.digit(str.charAt(i), 16);
                                            i++;
                                        }
                                        byteBufferAllocate.putShort((short) iDigit);
                                    }
                                    i = iIndexOf + 1;
                                }
                                return byteBufferAllocate.array();
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else {
                if (i8 != -1) {
                    if (v2Var != null) {
                        v2Var.b = str.substring(i8 + 1);
                    }
                    str = str.substring(0, i8);
                }
                i3 = 0;
                while (i2 < str.length()) {
                    if (b.c(str.charAt(i2))) {
                        i3++;
                    }
                }
                if (i3 >= 2) {
                    int i11 = i3 + 1;
                    i4 = 8 - i11;
                    i5 = 0;
                    boolean z4 = false;
                    while (i5 < str.length() - 1) {
                        if (str.charAt(i5) != ':') {
                        }
                        i5++;
                    }
                    if (str.charAt(0) == ':') {
                        byteBufferAllocate = ByteBuffer.allocate(16);
                        if (str.charAt(0) != ':') {
                            i = 0;
                        }
                        while (i < str.length()) {
                            iIndexOf = str.indexOf(58, i);
                            if (iIndexOf == -1) {
                                iIndexOf = str.length();
                            }
                            if (str.charAt(i) == ':') {
                                i6 = iIndexOf - i;
                                if (i6 > 0) {
                                }
                                throw new NumberFormatException();
                            }
                            while (i7 < i4) {
                                byteBufferAllocate.putShort((short) 0);
                            }
                            i = iIndexOf + 1;
                        }
                        return byteBufferAllocate.array();
                    }
                    byteBufferAllocate = ByteBuffer.allocate(16);
                    if (str.charAt(0) != ':') {
                        i = 0;
                    }
                    while (i < str.length()) {
                        iIndexOf = str.indexOf(58, i);
                        if (iIndexOf == -1) {
                            iIndexOf = str.length();
                        }
                        if (str.charAt(i) == ':') {
                            i6 = iIndexOf - i;
                            if (i6 > 0) {
                            }
                            throw new NumberFormatException();
                        }
                        while (i7 < i4) {
                            byteBufferAllocate.putShort((short) 0);
                        }
                        i = iIndexOf + 1;
                    }
                    return byteBufferAllocate.array();
                }
            }
        } else if (z && i8 == -1) {
            return b(str);
        }
        return null;
    }

    public static byte[] b(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (a.c(str.charAt(i2))) {
                i++;
            }
        }
        if (i + 1 != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            int iIndexOf = str.indexOf(46, i3);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int i5 = iIndexOf - i3;
            if (i5 <= 0 || i5 > 3) {
                throw new NumberFormatException();
            }
            if (i5 > 1) {
                try {
                    if (str.charAt(i3) == '0') {
                        throw new NumberFormatException();
                    }
                } catch (NumberFormatException unused) {
                    return null;
                }
            }
            int i6 = 0;
            while (i3 < iIndexOf) {
                int i7 = i6 * 10;
                int iDigit = Character.digit(str.charAt(i3), 10);
                if (iDigit < 0) {
                    throw new NumberFormatException();
                }
                i6 = i7 + iDigit;
                i3++;
            }
            if (i6 > 255) {
                throw new NumberFormatException();
            }
            bArr[i4] = (byte) i6;
            i3 = iIndexOf + 1;
        }
        return bArr;
    }

    public static InetAddress c(String str, byte[] bArr) {
        int i;
        try {
            InetAddress byAddress = InetAddress.getByAddress(bArr);
            if (str == null) {
                return byAddress;
            }
            c89.e("Unexpected state, scope should only appear for ipv6", byAddress instanceof Inet6Address);
            Inet6Address inet6Address = (Inet6Address) byAddress;
            int length = str.length();
            int i2 = 0;
            long j = 0;
            while (true) {
                if (i2 >= length) {
                    if (j <= 2147483647L) {
                        i = (int) j;
                        break;
                    }
                } else if (j <= 2147483647L) {
                    long j2 = j * 10;
                    int iDigit = Character.digit(str.charAt(i2), 10);
                    if (iDigit >= 0) {
                        j = j2 + ((long) iDigit);
                        i2++;
                    }
                }
                i = -1;
                break;
            }
            if (i != -1) {
                return Inet6Address.getByAddress(inet6Address.getHostAddress(), inet6Address.getAddress(), i);
            }
            try {
                NetworkInterface byName = NetworkInterface.getByName(str);
                if (byName != null) {
                    return Inet6Address.getByAddress(inet6Address.getHostAddress(), inet6Address.getAddress(), byName);
                }
                Locale locale = Locale.ROOT;
                throw new IllegalArgumentException("No such interface: '" + str + "'");
            } catch (SocketException | UnknownHostException e) {
                StringBuilder sb = new StringBuilder(str.length() + 19);
                sb.append("No such interface: ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString(), e);
            }
        } catch (UnknownHostException e2) {
            throw new AssertionError(e2);
        }
    }
}
