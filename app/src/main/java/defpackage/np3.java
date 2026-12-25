package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class np3 {
    public String a;
    public String d;
    public ArrayList g;
    public String h;
    public String b = "";
    public String c = "";
    public int e = -1;
    public final ArrayList f = qz8.m("");

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iD = r27.D(str, '&', i, 4);
            if (iD == -1) {
                iD = str.length();
            }
            int iD2 = r27.D(str, '=', i, 4);
            if (iD2 == -1 || iD2 > iD) {
                arrayList.add(str.substring(i, iD));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iD2));
                arrayList.add(str.substring(iD2 + 1, iD));
            }
            i = iD + 1;
        }
        return arrayList;
    }

    public final op3 a() {
        ArrayList arrayList;
        String str = this.a;
        if (str == null) {
            ev2.r("scheme == null");
            return null;
        }
        String strE = kw9.e(0, 0, 7, this.b);
        String strE2 = kw9.e(0, 0, 7, this.c);
        String str2 = this.d;
        if (str2 == null) {
            ev2.r("host == null");
            return null;
        }
        int iB = b();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(ye1.r(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList3.add(kw9.e(0, 0, 7, (String) obj));
        }
        ArrayList arrayList4 = this.g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(ye1.r(arrayList4, 10));
            int size2 = arrayList4.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList4.get(i2);
                i2++;
                String str3 = (String) obj2;
                arrayList.add(str3 != null ? kw9.e(0, 0, 3, str3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.h;
        return new op3(str, strE, strE2, str2, iB, arrayList, str4 != null ? kw9.e(0, 0, 7, str4) : null, toString());
    }

    public final int b() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        String str = this.a;
        str.getClass();
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0025  */
    public final void c(op3 op3Var, String str) {
        int i;
        int i2;
        int iC;
        int i3;
        int i4;
        char cCharAt;
        byte[] bArr = l18.a;
        int iH = l18.h(0, str.length(), str);
        int i5 = l18.i(iH, str.length(), str);
        byte b = -1;
        if (i5 - iH >= 2) {
            char cCharAt2 = str.charAt(iH);
            if ((oz3.e(cCharAt2, 97) >= 0 && oz3.e(cCharAt2, 122) <= 0) || (oz3.e(cCharAt2, 65) >= 0 && oz3.e(cCharAt2, 90) <= 0)) {
                i = iH + 1;
                while (true) {
                    if (i < i5) {
                        char cCharAt3 = str.charAt(i);
                        if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                            if (cCharAt3 == ':') {
                                break;
                            } else {
                                break;
                            }
                        }
                        i++;
                    }
                    i = -1;
                    break;
                }
            } else {
                i = -1;
                break;
            }
        } else {
            i = -1;
            break;
        }
        int i6 = 1;
        if (i != -1) {
            if (y27.s(iH, str, "https:", true)) {
                this.a = "https";
                iH += 6;
            } else {
                if (!y27.s(iH, str, "http:", true)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i) + '\'');
                }
                this.a = "http";
                iH += 5;
            }
        } else {
            if (op3Var == null) {
                ev2.o("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str.length() > 6 ? r27.Y(str, 6).concat("...") : str));
                return;
            }
            this.a = op3Var.a;
        }
        int i7 = iH;
        int i8 = 0;
        while (true) {
            i2 = i6;
            if (i7 >= i5 || !((cCharAt = str.charAt(i7)) == '/' || cCharAt == '\\')) {
                break;
            }
            i8++;
            i7++;
            i6 = i2;
        }
        ArrayList arrayList = this.f;
        byte b2 = 35;
        if (i8 >= 2 || op3Var == null || !oz3.d(op3Var.a, this.a)) {
            int i9 = iH + i8;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                iC = l18.c(i9, i5, str, "@/\\?#");
                byte bCharAt = iC != i5 ? str.charAt(iC) : b;
                if (bCharAt == b || bCharAt == b2 || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (i10 == 0) {
                        int iD = l18.d(str, ':', i9, iC);
                        String strB = kw9.b(str, i9, iD, " \"':;<=>@[]^`{}|/\\?#", 112);
                        if (i11 != 0) {
                            strB = kq5.r(new StringBuilder(), this.b, "%40", strB);
                        }
                        this.b = strB;
                        if (iD != iC) {
                            this.c = kw9.b(str, iD + 1, iC, " \"':;<=>@[]^`{}|/\\?#", 112);
                            i10 = i2;
                        }
                        i11 = i2;
                    } else {
                        this.c += "%40" + kw9.b(str, i9, iC, " \"':;<=>@[]^`{}|/\\?#", 112);
                    }
                    i9 = iC + 1;
                    b2 = 35;
                    b = -1;
                }
            }
            int i12 = i9;
            while (true) {
                if (i12 < iC) {
                    char cCharAt4 = str.charAt(i12);
                    if (cCharAt4 == ':') {
                        break;
                    }
                    if (cCharAt4 == '[') {
                        do {
                            i12++;
                            if (i12 >= iC) {
                                break;
                            }
                        } while (str.charAt(i12) != ']');
                    }
                    i12++;
                } else {
                    i12 = iC;
                    break;
                }
            }
            int i13 = i12 + 1;
            if (i13 < iC) {
                this.d = j18.b(kw9.e(i9, i12, 4, str));
                try {
                    i4 = Integer.parseInt(kw9.b(str, i13, iC, "", 120));
                    if (i2 > i4 || i4 >= 65536) {
                        i4 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.e = i4;
                if (i4 == -1) {
                    e83.k("Invalid URL port: \"", str.substring(i13, iC), 34);
                    return;
                }
            } else {
                this.d = j18.b(kw9.e(i9, i12, 4, str));
                String str2 = this.a;
                str2.getClass();
                if (str2.equals("http")) {
                    i3 = 80;
                } else {
                    i3 = str2.equals("https") ? 443 : -1;
                }
                this.e = i3;
            }
            if (this.d == null) {
                e83.k("Invalid URL host: \"", str.substring(i9, i12), 34);
                return;
            }
            iH = iC;
        } else {
            this.b = op3Var.e();
            this.c = op3Var.a();
            this.d = op3Var.d;
            this.e = op3Var.e;
            arrayList.clear();
            arrayList.addAll(op3Var.c());
            if (iH == i5 || str.charAt(iH) == '#') {
                String strD = op3Var.d();
                this.g = strD != null ? d(kw9.b(strD, 0, 0, " \"'<>#", 83)) : null;
            }
        }
        int iC2 = l18.c(iH, i5, str, "?#");
        if (iH != iC2) {
            char cCharAt5 = str.charAt(iH);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList.clear();
                arrayList.add("");
                iH++;
            } else {
                arrayList.set(arrayList.size() - 1, "");
            }
            while (iH < iC2) {
                int iC3 = l18.c(iH, iC2, str, "/\\");
                boolean z = iC3 < iC2;
                String strB2 = kw9.b(str, iH, iC3, " \"<>^`{}|/\\?#", 112);
                if (!strB2.equals(".") && !strB2.equalsIgnoreCase("%2e")) {
                    if (!strB2.equals("..") && !strB2.equalsIgnoreCase("%2e.") && !strB2.equalsIgnoreCase(".%2e") && !strB2.equalsIgnoreCase("%2e%2e")) {
                        if (((CharSequence) arrayList.get(arrayList.size() - 1)).length() == 0) {
                            arrayList.set(arrayList.size() - 1, strB2);
                        } else {
                            arrayList.add(strB2);
                        }
                        if (z) {
                            arrayList.add("");
                        }
                    } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                        arrayList.add("");
                    } else {
                        arrayList.set(arrayList.size() - 1, "");
                    }
                }
                iH = z ? iC3 + 1 : iC3;
            }
        }
        if (iC2 < i5 && str.charAt(iC2) == '?') {
            int iD2 = l18.d(str, '#', iC2, i5);
            this.g = d(kw9.b(str, iC2 + 1, iD2, " \"'<>#", 80));
            iC2 = iD2;
        }
        if (iC2 >= i5 || str.charAt(iC2) != '#') {
            return;
        }
        this.h = kw9.b(str, iC2 + 1, i5, "", 48);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (r27.x(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        int i = -1;
        if (this.e != -1 || this.a != null) {
            int iB = b();
            String str3 = this.a;
            if (str3 == null) {
                sb.append(':');
                sb.append(iB);
            } else {
                if (str3.equals("http")) {
                    i = 80;
                } else if (str3.equals("https")) {
                    i = 443;
                }
                if (iB != i) {
                    sb.append(':');
                    sb.append(iB);
                }
            }
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append((String) arrayList.get(i2));
        }
        if (this.g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.g;
            arrayList2.getClass();
            mx3 mx3VarH = xu9.h(xu9.i(0, arrayList2.size()), 2);
            int i3 = mx3VarH.U;
            int i4 = mx3VarH.V;
            int i5 = mx3VarH.W;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    String str4 = (String) arrayList2.get(i3);
                    String str5 = (String) arrayList2.get(i3 + 1);
                    if (i3 > 0) {
                        sb.append('&');
                    }
                    sb.append(str4);
                    if (str5 != null) {
                        sb.append('=');
                        sb.append(str5);
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        return sb.toString();
    }
}
