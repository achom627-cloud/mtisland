package defpackage;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class im2 extends ac5 {
    public final /* synthetic */ int V;

    public /* synthetic */ im2(int i) {
        this.V = i;
    }

    @Override // defpackage.ac5
    public final boolean[] c(String str) {
        boolean[] zArr = null;
        switch (this.V) {
            case 0:
                int length = str.length();
                if (length != 12) {
                    if (length == 13) {
                        try {
                            if (!zk7.f(str)) {
                                throw new IllegalArgumentException("Contents do not pass checksum");
                            }
                        } catch (t63 unused) {
                            ev2.o("Illegal contents");
                        }
                    } else {
                        ev2.o(kq5.n("Requested contents should be 12 or 13 digits long, but got ", length));
                    }
                    return zArr;
                }
                try {
                    str = str + zk7.g(str);
                } catch (t63 e) {
                    throw new IllegalArgumentException(e);
                }
                ac5.b(str);
                int i = hm2.f[Character.digit(str.charAt(0), 10)];
                zArr = new boolean[95];
                int iA = ac5.a(zArr, 0, zk7.a, true);
                for (int i2 = 1; i2 <= 6; i2++) {
                    int iDigit = Character.digit(str.charAt(i2), 10);
                    if (((i >> (6 - i2)) & 1) == 1) {
                        iDigit += 10;
                    }
                    iA += ac5.a(zArr, iA, zk7.e[iDigit], false);
                }
                int iA2 = ac5.a(zArr, iA, zk7.b, false) + iA;
                for (int i3 = 7; i3 <= 12; i3++) {
                    iA2 += ac5.a(zArr, iA2, zk7.d[Character.digit(str.charAt(i3), 10)], true);
                }
                ac5.a(zArr, iA2, zk7.a, true);
                return zArr;
            case 1:
                int length2 = str.length();
                if (length2 != 7) {
                    if (length2 == 8) {
                        try {
                            if (!zk7.f(str)) {
                                throw new IllegalArgumentException("Contents do not pass checksum");
                            }
                        } catch (t63 unused2) {
                            ev2.o("Illegal contents");
                        }
                    } else {
                        ev2.o(kq5.n("Requested contents should be 7 or 8 digits long, but got ", length2));
                    }
                    return zArr;
                }
                try {
                    str = str + zk7.g(str);
                } catch (t63 e2) {
                    throw new IllegalArgumentException(e2);
                }
                ac5.b(str);
                zArr = new boolean[67];
                int iA3 = ac5.a(zArr, 0, zk7.a, true);
                for (int i4 = 0; i4 <= 3; i4++) {
                    iA3 += ac5.a(zArr, iA3, zk7.d[Character.digit(str.charAt(i4), 10)], false);
                }
                int iA4 = ac5.a(zArr, iA3, zk7.b, false) + iA3;
                for (int i5 = 4; i5 <= 7; i5++) {
                    iA4 += ac5.a(zArr, iA4, zk7.d[Character.digit(str.charAt(i5), 10)], true);
                }
                ac5.a(zArr, iA4, zk7.a, true);
                return zArr;
            default:
                int length3 = str.length();
                if (length3 != 7) {
                    if (length3 == 8) {
                        try {
                            if (!zk7.f(hm2.h(str))) {
                                throw new IllegalArgumentException("Contents do not pass checksum");
                            }
                        } catch (t63 unused3) {
                            ev2.o("Illegal contents");
                        }
                    } else {
                        ev2.o(kq5.n("Requested contents should be 7 or 8 digits long, but got ", length3));
                    }
                    return zArr;
                }
                try {
                    str = str + zk7.g(hm2.h(str));
                } catch (t63 e3) {
                    throw new IllegalArgumentException(e3);
                }
                ac5.b(str);
                int iDigit2 = Character.digit(str.charAt(0), 10);
                if (iDigit2 == 0 || iDigit2 == 1) {
                    int i6 = hm2.g[iDigit2][Character.digit(str.charAt(7), 10)];
                    zArr = new boolean[51];
                    int iA5 = ac5.a(zArr, 0, zk7.a, true);
                    for (int i7 = 1; i7 <= 6; i7++) {
                        int iDigit3 = Character.digit(str.charAt(i7), 10);
                        if (((i6 >> (6 - i7)) & 1) == 1) {
                            iDigit3 += 10;
                        }
                        iA5 += ac5.a(zArr, iA5, zk7.e[iDigit3], false);
                    }
                    ac5.a(zArr, iA5, zk7.c, false);
                } else {
                    ev2.o("Number system must be 0 or 1");
                }
                return zArr;
        }
    }

    @Override // defpackage.ac5
    public final int e() {
        return 9;
    }

    @Override // defpackage.ac5
    public final Set f() {
        switch (this.V) {
            case 0:
                return Collections.singleton(uz.b0);
            case 1:
                return Collections.singleton(uz.a0);
            default:
                return Collections.singleton(uz.g0);
        }
    }
}
