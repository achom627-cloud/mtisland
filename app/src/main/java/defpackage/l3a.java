package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l3a {
    public static kt3 a;

    public static int a(float[] fArr, int[] iArr, byte[] bArr) {
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < 6; i2++) {
            int iCeil = (int) Math.ceil(fArr[i2]);
            iArr[i2] = iCeil;
            if (i > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i = iCeil;
            }
            if (i == iCeil) {
                bArr[i2] = (byte) (bArr[i2] + 1);
            }
        }
        return i;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.ShareLocation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(13.02f, 19.93f));
        arrayList.add(new xj5(2.02f));
        arrayList.add(new qj5(2.01f, -0.2f, 3.84f, -1.0f, 5.32f, -2.21f));
        arrayList.add(new sj5(-1.42f, -1.43f));
        arrayList.add(new ij5(15.81f, 19.17f, 14.48f, 19.75f, 13.02f, 19.93f));
        hj5 hj5Var = hj5.c;
        arrayList.add(hj5Var);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(4.03f, 12.0f));
        arrayList2.add(new qj5(0.0f, -4.05f, 3.03f, -7.41f, 6.95f, -7.93f));
        arrayList2.add(new yj5(2.05f));
        arrayList2.add(new ij5(5.95f, 2.58f, 2.03f, 6.84f, 2.03f, 12.0f));
        arrayList2.add(new qj5(0.0f, 5.16f, 3.92f, 9.42f, 8.95f, 9.95f));
        arrayList2.add(new xj5(-2.02f));
        arrayList2.add(new ij5(7.06f, 19.41f, 4.03f, 16.05f, 4.03f, 12.0f));
        arrayList2.add(hj5Var);
        jt3.a(jt3Var, arrayList2, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new lj5(19.95f, 11.0f));
        arrayList3.add(new rj5(2.02f));
        arrayList3.add(new qj5(-0.2f, -2.01f, -1.0f, -3.84f, -2.21f, -5.32f));
        arrayList3.add(new sj5(-1.43f, 1.43f));
        arrayList3.add(new ij5(19.19f, 8.21f, 19.77f, 9.54f, 19.95f, 11.0f));
        arrayList3.add(hj5Var);
        jt3.a(jt3Var, arrayList3, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new lj5(18.34f, 4.26f));
        arrayList4.add(new qj5(-1.48f, -1.21f, -3.32f, -2.01f, -5.32f, -2.21f));
        arrayList4.add(new xj5(2.02f));
        arrayList4.add(new qj5(1.46f, 0.18f, 2.79f, 0.76f, 3.9f, 1.62f));
        arrayList4.add(new kj5(18.34f, 4.26f));
        arrayList4.add(hj5Var);
        jt3.a(jt3Var, arrayList4, 0, ex6Var4);
        ex6 ex6Var5 = new ex6(j);
        ArrayList arrayList5 = new ArrayList(32);
        arrayList5.add(new lj5(18.33f, 16.9f));
        arrayList5.add(new sj5(1.43f, 1.42f));
        arrayList5.add(new qj5(1.21f, -1.48f, 2.01f, -3.31f, 2.21f, -5.32f));
        arrayList5.add(new rj5(-2.02f));
        arrayList5.add(new ij5(19.77f, 14.46f, 19.19f, 15.79f, 18.33f, 16.9f));
        arrayList5.add(hj5Var);
        jt3.a(jt3Var, arrayList5, 0, ex6Var5);
        ex6 ex6Var6 = new ex6(j);
        bj5 bj5VarI = j33.i(16.0f, 11.1f);
        bj5VarI.d(16.0f, 8.61f, 14.1f, 7.0f, 12.0f, 7.0f);
        bj5VarI.m(-4.0f, 1.61f, -4.0f, 4.1f);
        bj5VarI.e(0.0f, 1.66f, 1.33f, 3.63f, 4.0f, 5.9f);
        bj5VarI.d(14.67f, 14.73f, 16.0f, 12.76f, 16.0f, 11.1f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 12.0f);
        bj5VarI.e(-0.59f, 0.0f, -1.07f, -0.48f, -1.07f, -1.07f);
        bj5VarI.e(0.0f, -0.59f, 0.48f, -1.07f, 1.07f, -1.07f);
        bj5VarI.m(1.07f, 0.48f, 1.07f, 1.07f);
        bj5VarI.d(13.07f, 11.52f, 12.59f, 12.0f, 12.0f, 12.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var6);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static void c(char c) {
        String hexString = Integer.toHexString(c);
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + "0000".substring(0, 4 - hexString.length()).concat(hexString) + ')');
    }

    public static boolean d(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean e(char c) {
        return c >= 128 && c <= 255;
    }

    public static boolean f(char c) {
        return c >= ' ' && c <= '^';
    }

    public static boolean g(char c) {
        if (c == '\r' || c == '*' || c == '>' || c == ' ') {
            return true;
        }
        if (c < '0' || c > '9') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:146:0x02c1 A[LOOP:1: B:142:0x02b4->B:146:0x02c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:148:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:152:0x02c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:59:0x0101  */
    /* JADX WARN: Code duplicated, block: B:60:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x011f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0122  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX WARN: Code duplicated, block: B:75:0x012f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x0142  */
    /* JADX WARN: Code duplicated, block: B:80:0x0149  */
    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0158  */
    /* JADX WARN: Code duplicated, block: B:86:0x0166  */
    /* JADX WARN: Code duplicated, block: B:87:0x016e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0174  */
    /* JADX WARN: Code duplicated, block: B:90:0x017c  */
    /* JADX WARN: Code duplicated, block: B:93:0x018b  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b8  */
    /* JADX WARN: Multi-variable type inference failed */
    public static int h(CharSequence charSequence, int i, int i2) {
        int i3;
        float[] fArr;
        int i4;
        char c;
        Object[] objArr;
        Object[] objArr2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iMin;
        int i11 = i;
        int i12 = 0;
        i12 = 0;
        if (i11 < charSequence.length()) {
            char c2 = 6;
            float f = 1.0f;
            i3 = 5;
            char c3 = 2;
            if (i2 == 0) {
                fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
            } else {
                fArr = new float[6];
                fArr[0] = 1.0f;
                fArr[1] = 2.0f;
                fArr[2] = 2.0f;
                fArr[3] = 2.0f;
                fArr[4] = 2.0f;
                fArr[5] = 2.25f;
                fArr[i2] = 0.0f;
            }
            byte[] bArr = new byte[6];
            int[] iArr = new int[6];
            int i13 = 0;
            while (true) {
                int i14 = i11 + i13;
                float f2 = f;
                if (i14 == charSequence.length()) {
                    Arrays.fill(bArr, i12 == true ? (byte) 1 : (byte) 0);
                    Arrays.fill(iArr, i12 == true ? 1 : 0);
                    int iA = a(fArr, iArr, bArr);
                    int i15 = i12 == true ? 1 : 0;
                    int i16 = i15;
                    while (i15 < c2) {
                        i16 += bArr[i15];
                        i15++;
                    }
                    if (iArr[i12 == true ? 1 : 0] != iA) {
                        if (i16 == 1) {
                            if (bArr[i3 == true ? 1 : 0] <= 0) {
                                if (bArr[4] > 0) {
                                    i3 = 4;
                                } else {
                                    if (bArr[c3] > 0) {
                                        i4 = i12 == true ? 1 : 0;
                                        i3 = c3;
                                        break;
                                    }
                                    if (bArr[3] > 0) {
                                        i3 = 3;
                                    }
                                }
                            }
                        }
                        i4 = i12 == true ? 1 : 0;
                        i3 = 1;
                        break;
                    }
                    i3 = i12 == true ? 1 : 0;
                    i4 = i3 == true ? 1 : 0;
                    break;
                }
                char cCharAt = charSequence.charAt(i14);
                i13++;
                if (d(cCharAt)) {
                    fArr[i12 == true ? 1 : 0] = fArr[i12 == true ? 1 : 0] + 0.5f;
                } else if (e(cCharAt)) {
                    float fCeil = (float) Math.ceil(fArr[i12 == true ? 1 : 0]);
                    fArr[i12 == true ? 1 : 0] = fCeil;
                    fArr[i12 == true ? 1 : 0] = fCeil + 2.0f;
                } else {
                    float fCeil2 = (float) Math.ceil(fArr[i12 == true ? 1 : 0]);
                    fArr[i12 == true ? 1 : 0] = fCeil2;
                    fArr[i12 == true ? 1 : 0] = fCeil2 + f2;
                }
                Object[] objArr3 = i3 == true ? 1 : 0;
                if (cCharAt == ' ' || (cCharAt >= '0' && cCharAt <= '9')) {
                    c = c3;
                } else {
                    c = c3;
                    if (cCharAt < 'A' || cCharAt > 'Z') {
                        objArr = i12 == true ? 1 : 0;
                    }
                    if (objArr != 0) {
                        fArr[1] = fArr[1] + 0.6666667f;
                    } else if (e(cCharAt)) {
                        fArr[1] = fArr[1] + 2.6666667f;
                    } else {
                        fArr[1] = fArr[1] + 1.3333334f;
                    }
                    if (cCharAt != ' ' || ((cCharAt >= '0' && cCharAt <= '9') || (cCharAt >= 'a' && cCharAt <= 'z'))) {
                        objArr2 = 1;
                    } else {
                        objArr2 = i12 == true ? 1 : 0;
                    }
                    if (objArr2 != 0) {
                        fArr[c] = fArr[c] + 0.6666667f;
                    } else if (e(cCharAt)) {
                        fArr[c] = fArr[c] + 2.6666667f;
                    } else {
                        fArr[c] = fArr[c] + 1.3333334f;
                    }
                    if (g(cCharAt)) {
                        fArr[3] = fArr[3] + 0.6666667f;
                    } else if (e(cCharAt)) {
                        fArr[3] = fArr[3] + 4.3333335f;
                    } else {
                        fArr[3] = fArr[3] + 3.3333333f;
                    }
                    if (f(cCharAt)) {
                        fArr[4] = fArr[4] + 0.75f;
                    } else if (e(cCharAt)) {
                        fArr[4] = fArr[4] + 4.25f;
                    } else {
                        fArr[4] = fArr[4] + 3.25f;
                    }
                    fArr[objArr3 == true ? 1 : 0] = fArr[objArr3 == true ? 1 : 0] + f2;
                    if (i13 >= 4) {
                        Arrays.fill(bArr, i12 == true ? (byte) 1 : (byte) 0);
                        Arrays.fill(iArr, i12 == true ? 1 : 0);
                        a(fArr, iArr, bArr);
                        i5 = iArr[i12 == true ? 1 : 0];
                        i6 = iArr[objArr3 == true ? 1 : 0];
                        i7 = iArr[1];
                        i8 = iArr[c];
                        i9 = iArr[3];
                        i4 = i12 == true ? 1 : 0;
                        if (i5 < Math.min(Math.min(i6, Math.min(i7, Math.min(i8, i9))), iArr[4])) {
                            i10 = iArr[objArr3 == true ? 1 : 0];
                            if (i10 < iArr[i4 == true ? 1 : 0] && i10 + 1 >= Math.min(iArr[1], Math.min(iArr[c], Math.min(iArr[3], iArr[4])))) {
                                if (iArr[4] + 1 >= Math.min(Math.min(iArr[objArr3 == true ? 1 : 0], Math.min(iArr[1], Math.min(iArr[c], iArr[3]))), iArr[i4 == true ? 1 : 0])) {
                                    if (iArr[c] + 1 >= Math.min(Math.min(iArr[objArr3 == true ? 1 : 0], Math.min(iArr[1], Math.min(iArr[4], iArr[3]))), iArr[i4 == true ? 1 : 0])) {
                                        if (iArr[3] + 1 >= Math.min(Math.min(iArr[objArr3 == true ? 1 : 0], Math.min(iArr[1], Math.min(iArr[4], iArr[c]))), iArr[i4 == true ? 1 : 0])) {
                                            if (iArr[1] + 1 < Math.min(iArr[i4 == true ? 1 : 0], Math.min(iArr[objArr3 == true ? 1 : 0], Math.min(iArr[4], iArr[c])))) {
                                                int i17 = iArr[1];
                                                int i18 = iArr[3];
                                                if (i17 >= i18) {
                                                    if (i17 == i18) {
                                                        int i19 = i11 + i13 + 1;
                                                        while (true) {
                                                            if (i19 < charSequence.length()) {
                                                                char cCharAt2 = charSequence.charAt(i19);
                                                                if (cCharAt2 != '\r' && cCharAt2 != '*' && cCharAt2 != '>') {
                                                                    if (g(cCharAt2)) {
                                                                        i19++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                i3 = 1;
                                                break;
                                            }
                                            continue;
                                        }
                                        i3 = 3;
                                        break;
                                    }
                                    i3 = c;
                                    break;
                                }
                                i3 = 4;
                                break;
                            }
                            i3 = objArr3 == true ? 1 : 0;
                            break;
                        }
                        i3 = i4 == true ? 1 : 0;
                        break;
                    }
                    i4 = i12 == true ? 1 : 0;
                    f = f2;
                    i3 = objArr3 == true ? 1 : 0;
                    c3 = c;
                    i12 = i4;
                    c2 = 6;
                }
                objArr = 1;
                if (objArr != 0) {
                    fArr[1] = fArr[1] + 0.6666667f;
                } else if (e(cCharAt)) {
                    fArr[1] = fArr[1] + 2.6666667f;
                } else {
                    fArr[1] = fArr[1] + 1.3333334f;
                }
                if (cCharAt != ' ') {
                    objArr2 = 1;
                } else {
                    objArr2 = 1;
                }
                if (objArr2 != 0) {
                    fArr[c] = fArr[c] + 0.6666667f;
                } else if (e(cCharAt)) {
                    fArr[c] = fArr[c] + 2.6666667f;
                } else {
                    fArr[c] = fArr[c] + 1.3333334f;
                }
                if (g(cCharAt)) {
                    fArr[3] = fArr[3] + 0.6666667f;
                } else if (e(cCharAt)) {
                    fArr[3] = fArr[3] + 4.3333335f;
                } else {
                    fArr[3] = fArr[3] + 3.3333333f;
                }
                if (f(cCharAt)) {
                    fArr[4] = fArr[4] + 0.75f;
                } else if (e(cCharAt)) {
                    fArr[4] = fArr[4] + 4.25f;
                } else {
                    fArr[4] = fArr[4] + 3.25f;
                }
                fArr[objArr3 == true ? 1 : 0] = fArr[objArr3 == true ? 1 : 0] + f2;
                if (i13 >= 4) {
                    Arrays.fill(bArr, i12 == true ? (byte) 1 : (byte) 0);
                    Arrays.fill(iArr, i12 == true ? 1 : 0);
                    a(fArr, iArr, bArr);
                    i5 = iArr[i12 == true ? 1 : 0];
                    i6 = iArr[objArr3 == true ? 1 : 0];
                    i7 = iArr[1];
                    i8 = iArr[c];
                    i9 = iArr[3];
                    i4 = i12 == true ? 1 : 0;
                    if (i5 < Math.min(Math.min(i6, Math.min(i7, Math.min(i8, i9))), iArr[4])) {
                        i10 = iArr[objArr3 == true ? 1 : 0];
                        if (i10 < iArr[i4 == true ? 1 : 0]) {
                        }
                        i3 = objArr3 == true ? 1 : 0;
                        break;
                    }
                    i3 = i4 == true ? 1 : 0;
                    break;
                }
                i4 = i12 == true ? 1 : 0;
                f = f2;
                i3 = objArr3 == true ? 1 : 0;
                c3 = c;
                i12 = i4;
                c2 = 6;
            }
            if (i2 != 3 && i3 == 3) {
                int iMin2 = Math.min(i11 + 3, charSequence.length());
                while (i11 < iMin2) {
                    if (!g(charSequence.charAt(i11))) {
                        return i4;
                    }
                    i11++;
                }
                return i3;
            }
            if (i2 == 4 && i3 == 4) {
                iMin = Math.min(i11 + 4, charSequence.length());
                while (i11 < iMin) {
                    if (!f(charSequence.charAt(i11))) {
                        return i4;
                    }
                    i11++;
                }
            }
            return i3;
        }
        i3 = i2;
        i4 = i12;
        if (i2 != 3) {
        }
        if (i2 == 4) {
            iMin = Math.min(i11 + 4, charSequence.length());
            while (i11 < iMin) {
                if (!f(charSequence.charAt(i11))) {
                    return i4;
                }
                i11++;
            }
        }
        return i3;
    }
}
