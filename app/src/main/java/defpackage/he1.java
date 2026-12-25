package defpackage;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class he1 extends ac5 {
    public static final char[] V;
    public static final char[] W = {'T', 'N', '*', 'E'};
    public static final char[] X = {'/', ':', '+', '.'};
    public static final char Y;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        V = cArr;
        Y = cArr[0];
    }

    @Override // defpackage.ac5
    public final boolean[] c(String str) {
        int i;
        int length = str.length();
        char c = Y;
        if (length < 2) {
            str = c + str + c;
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = V;
            boolean zF = ge1.f(cArr, upperCase);
            boolean zF2 = ge1.f(cArr, upperCase2);
            char[] cArr2 = W;
            boolean zF3 = ge1.f(cArr2, upperCase);
            boolean zF4 = ge1.f(cArr2, upperCase2);
            if (zF) {
                if (!zF2) {
                    ev2.o("Invalid start/end guards: ".concat(str));
                    return null;
                }
            } else if (!zF3) {
                if (zF2 || zF4) {
                    ev2.o("Invalid start/end guards: ".concat(str));
                    return null;
                }
                str = c + str + c;
            } else if (!zF4) {
                ev2.o("Invalid start/end guards: ".concat(str));
                return null;
            }
        }
        int i2 = 20;
        for (int i3 = 1; i3 < str.length() - 1; i3++) {
            if (Character.isDigit(str.charAt(i3)) || str.charAt(i3) == '-' || str.charAt(i3) == '$') {
                i2 += 9;
            } else {
                if (!ge1.f(X, str.charAt(i3))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i3) + '\'');
                }
                i2 += 10;
            }
        }
        boolean[] zArr = new boolean[(str.length() - 1) + i2];
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i5));
            if (i5 == 0 || i5 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i6 = 0;
            while (true) {
                char[] cArr3 = ge1.a;
                if (i6 >= 20) {
                    i = 0;
                    break;
                }
                if (upperCase3 == cArr3[i6]) {
                    i = ge1.b[i6];
                    break;
                }
                i6++;
            }
            int i7 = 0;
            int i8 = 0;
            boolean z = true;
            while (i7 < 7) {
                zArr[i4] = z;
                i4++;
                if (((i >> (6 - i7)) & 1) == 0 || i8 == 1) {
                    z = !z;
                    i7++;
                    i8 = 0;
                } else {
                    i8++;
                }
            }
            if (i5 < str.length() - 1) {
                zArr[i4] = false;
                i4++;
            }
        }
        return zArr;
    }

    @Override // defpackage.ac5
    public final Set f() {
        return Collections.singleton(uz.V);
    }
}
