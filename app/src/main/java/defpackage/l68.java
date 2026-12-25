package defpackage;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l68 implements Iterable, Serializable {
    public static final m68 V = new m68(i78.a);
    public int U = 0;

    static {
        int i = j68.a;
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length());
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static /* synthetic */ boolean l(byte[] bArr, byte[] bArr2, int i) {
        k(0, i, bArr.length);
        k(0, i, bArr2.length);
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            if (bArr[i2] != bArr2[i3]) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }

    public abstract int b();

    public abstract l68 c(int i);

    public abstract void e(int i, byte[] bArr);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l68)) {
            return false;
        }
        l68 l68Var = (l68) obj;
        int iB = b();
        if (iB != l68Var.b()) {
            return false;
        }
        if (iB == 0) {
            return true;
        }
        int i = this.U;
        int i2 = l68Var.U;
        if (i == 0 || i2 == 0 || i == i2) {
            return i(l68Var);
        }
        return false;
    }

    public abstract void h(vp vpVar);

    public final int hashCode() {
        int iJ = this.U;
        if (iJ == 0) {
            int iB = b();
            iJ = j(iB, iB);
            if (iJ == 0) {
                iJ = 1;
            }
            this.U = iJ;
        }
        return iJ;
    }

    public abstract boolean i(l68 l68Var);

    public abstract int j(int i, int i2);

    public final String toString() {
        byte[] bArr;
        String strConcat;
        byte[] bArr2;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iB = b();
        if (b() <= 50) {
            String[] strArr = d88.a;
            int iB2 = b();
            if (iB2 == 0) {
                bArr2 = i78.a;
            } else {
                byte[] bArr3 = new byte[iB2];
                e(iB2, bArr3);
                bArr2 = bArr3;
            }
            strConcat = d88.a(bArr2);
        } else {
            l68 l68VarC = c(47);
            String[] strArr2 = d88.a;
            int iB3 = l68VarC.b();
            if (iB3 == 0) {
                bArr = i78.a;
            } else {
                byte[] bArr4 = new byte[iB3];
                l68VarC.e(iB3, bArr4);
                bArr = bArr4;
            }
            strConcat = d88.a(bArr).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iB);
        sb.append(" contents=\"");
        return kq5.q(sb, strConcat, "\">");
    }
}
