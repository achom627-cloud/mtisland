package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class da1 {
    public static final /* synthetic */ int a = 0;

    static {
        long j;
        long j2;
        long j3;
        d4a.b(yn3.g, new c60(28), new z4(21));
        int i = 0;
        ox3 ox3Var = new ox3(0, 255, 1);
        ArrayList arrayList = new ArrayList(ye1.r(ox3Var, 10));
        Iterator it = ox3Var.iterator();
        while (((nx3) it).X) {
            int iNextInt = ((m91) it).nextInt();
            if (48 > iNextInt || iNextInt >= 58) {
                j = iNextInt;
                if (j < 97 || j > 102) {
                    if (j < 65 || j > 70) {
                        j2 = -1;
                    } else {
                        j3 = 55;
                    }
                    arrayList.add(Long.valueOf(j2));
                } else {
                    j3 = 87;
                }
            } else {
                j = iNextInt;
                j3 = 48;
            }
            j2 = j - j3;
            arrayList.add(Long.valueOf(j2));
        }
        df1.n0(arrayList);
        ox3 ox3Var2 = new ox3(0, 15, 1);
        ArrayList arrayList2 = new ArrayList(ye1.r(ox3Var2, 10));
        Iterator it2 = ox3Var2.iterator();
        while (((nx3) it2).X) {
            int iNextInt2 = ((m91) it2).nextInt();
            arrayList2.add(Byte.valueOf((byte) (iNextInt2 < 10 ? iNextInt2 + 48 : (char) (((char) (iNextInt2 + 97)) - '\n'))));
        }
        byte[] bArr = new byte[arrayList2.size()];
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            bArr[i] = ((Number) obj).byteValue();
            i++;
        }
    }

    public static final int a(CharSequence charSequence, int i, int i2) {
        charSequence.getClass();
        int i3 = 0;
        while (i < i2) {
            int iCharAt = charSequence.charAt(i);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            i3 = (i3 * 31) + iCharAt;
            i++;
        }
        return i3;
    }

    public static final void b(f91 f91Var, int i) {
        throw new NumberFormatException("Invalid number: " + ((Object) f91Var) + ", wrong digit: " + f91Var.charAt(i) + " at position " + i);
    }
}
