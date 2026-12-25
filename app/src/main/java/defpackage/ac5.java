package defpackage;

import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ac5 implements n08 {
    public static final Pattern U = Pattern.compile("[0-9]+");

    public static int a(boolean[] zArr, int i, int[] iArr, boolean z) {
        int i2 = 0;
        for (int i3 : iArr) {
            int i4 = 0;
            while (i4 < i3) {
                zArr[i] = z;
                i4++;
                i++;
            }
            i2 += i3;
            z = !z;
        }
        return i2;
    }

    public static void b(String str) {
        if (U.matcher(str).matches()) {
            return;
        }
        ev2.o("Input should only contain digits 0-9");
    }

    public abstract boolean[] c(String str);

    public boolean[] d(String str) {
        return c(str);
    }

    public int e() {
        return 10;
    }

    public abstract Set f();

    @Override // defpackage.n08
    public final c40 l(int i, int i2, uz uzVar, String str) {
        if (str.isEmpty()) {
            ev2.o("Found empty contents");
            return null;
        }
        if (i < 0 || i2 < 0) {
            e83.c(i, i2, "Negative size is not allowed. Input: ");
            return null;
        }
        Set setF = f();
        if (setF != null && !setF.contains(uzVar)) {
            e83.w("Can only encode ", setF, ", but got ", uzVar);
            return null;
        }
        int iE = e();
        boolean[] zArrD = d(str);
        int length = zArrD.length;
        int i3 = iE + length;
        int iMax = Math.max(i, i3);
        int iMax2 = Math.max(1, i2);
        int i4 = iMax / i3;
        int i5 = (iMax - (length * i4)) / 2;
        c40 c40Var = new c40(iMax, iMax2);
        int i6 = 0;
        while (i6 < length) {
            if (zArrD[i6]) {
                c40Var.c(i5, 0, i4, iMax2);
            }
            i6++;
            i5 += i4;
        }
        return c40Var;
    }
}
