package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gp1 {
    public static final gp1 e = new gp1("*", "*", kr2.U);
    public final String a;
    public final List b;
    public final String c;
    public final String d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public gp1(String str, String str2, List list) {
        this(str + '/' + str2, list);
        str.getClass();
        str2.getClass();
        list.getClass();
        this.c = str;
        this.d = str2;
    }

    public final boolean a(gp1 gp1Var) {
        boolean zN;
        gp1Var.getClass();
        String str = gp1Var.d;
        String str2 = gp1Var.c;
        if (!oz3.d(str2, "*") && !y27.n(str2, this.c, true)) {
            return false;
        }
        if (!oz3.d(str, "*") && !y27.n(str, this.d, true)) {
            return false;
        }
        for (dj3 dj3Var : gp1Var.b) {
            String str3 = dj3Var.a;
            String str4 = dj3Var.b;
            if (!oz3.d(str3, "*")) {
                String strB = b(str3);
                zN = oz3.d(str4, "*") ? strB != null : y27.n(strB, str4, true);
            } else if (!oz3.d(str4, "*")) {
                List list = this.b;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (y27.n(((dj3) it.next()).b, str4, true)) {
                            }
                        }
                    }
                }
            }
            if (!zN) {
                return false;
            }
        }
        return true;
    }

    public final String b(String str) {
        str.getClass();
        List list = this.b;
        int i = qz8.i(list);
        if (i < 0) {
            return null;
        }
        int i2 = 0;
        while (true) {
            dj3 dj3Var = (dj3) list.get(i2);
            if (y27.n(dj3Var.a, str, true)) {
                return dj3Var.b;
            }
            if (i2 == i) {
                return null;
            }
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (defpackage.y27.n(r1.b, r7, true) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.gp1 c(java.lang.String r7) {
        /*
            r6 = this;
            java.util.List r0 = r6.b
            int r1 = r0.size()
            java.lang.String r2 = "charset"
            if (r1 == 0) goto L4d
            r3 = 1
            if (r1 == r3) goto L35
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L14
            goto L4d
        L14:
            java.util.Iterator r1 = r0.iterator()
        L18:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r1.next()
            dj3 r4 = (defpackage.dj3) r4
            java.lang.String r5 = r4.a
            boolean r5 = defpackage.y27.n(r5, r2, r3)
            if (r5 == 0) goto L18
            java.lang.String r4 = r4.b
            boolean r4 = defpackage.y27.n(r4, r7, r3)
            if (r4 == 0) goto L18
            goto L4c
        L35:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            dj3 r1 = (defpackage.dj3) r1
            java.lang.String r4 = r1.a
            boolean r4 = defpackage.y27.n(r4, r2, r3)
            if (r4 == 0) goto L4d
            java.lang.String r1 = r1.b
            boolean r1 = defpackage.y27.n(r1, r7, r3)
            if (r1 == 0) goto L4d
        L4c:
            return r6
        L4d:
            gp1 r1 = new gp1
            dj3 r3 = new dj3
            r3.<init>(r2, r7)
            java.util.ArrayList r7 = defpackage.df1.V(r0, r3)
            java.lang.String r0 = r6.c
            java.lang.String r2 = r6.d
            java.lang.String r6 = r6.a
            r1.<init>(r0, r2, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gp1.c(java.lang.String):gp1");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gp1)) {
            return false;
        }
        gp1 gp1Var = (gp1) obj;
        return y27.n(this.c, gp1Var.c, true) && y27.n(this.d, gp1Var.d, true) && oz3.d(this.b, gp1Var.b);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.c.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.d.toLowerCase(locale);
        lowerCase2.getClass();
        int iHashCode2 = lowerCase2.hashCode();
        return (this.b.hashCode() * 31) + iHashCode2 + (iHashCode * 31) + iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:58:0x0100  */
    /* JADX WARN: Code duplicated, block: B:61:0x0113 A[LOOP:4: B:40:0x00b4->B:61:0x0113, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00c2 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb;
        int length;
        int i;
        char cCharAt;
        int length2;
        int i2;
        List<dj3> list = this.b;
        boolean zIsEmpty = list.isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        int length3 = str.length();
        int length4 = 0;
        for (dj3 dj3Var : list) {
            length4 += dj3Var.b.length() + dj3Var.a.length() + 3;
        }
        StringBuilder sb2 = new StringBuilder(length3 + length4);
        sb2.append(str);
        int size = list.size() - 1;
        if (size >= 0) {
            int i3 = 0;
            while (true) {
                dj3 dj3Var2 = (dj3) list.get(i3);
                sb2.append("; ");
                sb2.append(dj3Var2.a);
                sb2.append("=");
                String str2 = dj3Var2.b;
                dt dtVar = ej3.a;
                if (str2.length() != 0) {
                    if (str2.length() < 2) {
                        length2 = str2.length();
                        i2 = 0;
                        while (true) {
                            if (i2 < length2) {
                                if (ej3.a.a(str2.charAt(i2))) {
                                    sb = new StringBuilder("\"");
                                    length = str2.length();
                                    for (i = 0; i < length; i++) {
                                        cCharAt = str2.charAt(i);
                                        if (cCharAt != '\t') {
                                            sb.append("\\t");
                                        } else if (cCharAt != '\n') {
                                            sb.append("\\n");
                                        } else if (cCharAt != '\r') {
                                            sb.append("\\r");
                                        } else if (cCharAt != '\"') {
                                            sb.append("\\\"");
                                        } else if (cCharAt != '\\') {
                                            sb.append(cCharAt);
                                        } else {
                                            sb.append("\\\\");
                                        }
                                    }
                                    sb.append("\"");
                                    sb2.append(sb.toString());
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        if (str2.length() == 0) {
                            b66.l("Char sequence is empty.");
                            return null;
                        }
                        if (str2.charAt(0) == '\"' && r27.H(str2) == '\"') {
                            int i4 = 1;
                            while (true) {
                                int iD = r27.D(str2, '\"', i4, 4);
                                if (iD != str2.length() - 1) {
                                    int i5 = 0;
                                    for (int i6 = iD - 1; str2.charAt(i6) == '\\'; i6--) {
                                        i5++;
                                    }
                                    if (i5 % 2 == 0) {
                                        length2 = str2.length();
                                        i2 = 0;
                                        while (true) {
                                            if (i2 < length2) {
                                                if (ej3.a.a(str2.charAt(i2))) {
                                                    sb = new StringBuilder("\"");
                                                    length = str2.length();
                                                    while (i < length) {
                                                        cCharAt = str2.charAt(i);
                                                        if (cCharAt != '\t') {
                                                            sb.append("\\t");
                                                        } else if (cCharAt != '\n') {
                                                            sb.append("\\n");
                                                        } else if (cCharAt != '\r') {
                                                            sb.append("\\r");
                                                        } else if (cCharAt != '\"') {
                                                            sb.append("\\\"");
                                                        } else if (cCharAt != '\\') {
                                                            sb.append(cCharAt);
                                                        } else {
                                                            sb.append("\\\\");
                                                        }
                                                    }
                                                    sb.append("\"");
                                                    sb2.append(sb.toString());
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    } else {
                                        i4 = iD + 1;
                                        if (i4 >= str2.length()) {
                                        }
                                    }
                                }
                            }
                        } else {
                            length2 = str2.length();
                            i2 = 0;
                            while (true) {
                                if (i2 < length2) {
                                    if (ej3.a.a(str2.charAt(i2))) {
                                        sb = new StringBuilder("\"");
                                        length = str2.length();
                                        while (i < length) {
                                            cCharAt = str2.charAt(i);
                                            if (cCharAt != '\t') {
                                                sb.append("\\t");
                                            } else if (cCharAt != '\n') {
                                                sb.append("\\n");
                                            } else if (cCharAt != '\r') {
                                                sb.append("\\r");
                                            } else if (cCharAt != '\"') {
                                                sb.append("\\\"");
                                            } else if (cCharAt != '\\') {
                                                sb.append(cCharAt);
                                            } else {
                                                sb.append("\\\\");
                                            }
                                        }
                                        sb.append("\"");
                                        sb2.append(sb.toString());
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                        }
                    }
                    sb2.append(str2);
                } else {
                    sb = new StringBuilder("\"");
                    length = str2.length();
                    while (i < length) {
                        cCharAt = str2.charAt(i);
                        if (cCharAt != '\t') {
                            sb.append("\\t");
                        } else if (cCharAt != '\n') {
                            sb.append("\\n");
                        } else if (cCharAt != '\r') {
                            sb.append("\\r");
                        } else if (cCharAt != '\"') {
                            sb.append("\\\"");
                        } else if (cCharAt != '\\') {
                            sb.append(cCharAt);
                        } else {
                            sb.append("\\\\");
                        }
                    }
                    sb.append("\"");
                    sb2.append(sb.toString());
                }
                if (i3 != size) {
                    i3++;
                }
            }
        }
        return sb2.toString();
    }

    public gp1(String str, List list) {
        list.getClass();
        this.a = str;
        this.b = list;
    }

    public gp1(String str, String str2, String str3, ArrayList arrayList) {
        this(str3, arrayList);
        this.c = str;
        this.d = str2;
    }
}
