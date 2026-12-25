package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hc0 implements Comparable {
    public static final hc0 W = new hc0(new byte[0]);
    public static final char[] X = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public final byte[] U;
    public int V;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hc0(byte[] bArr, int i, int i2) {
        this(bt.q(bArr, i, i2));
        bArr.getClass();
    }

    public final byte a(int i) {
        byte[] bArr = this.U;
        if (i >= 0 && i < bArr.length) {
            return bArr[i];
        }
        ev2.j(kq5.p(hi0.o(i, "index (", ") is out of byte string bounds: [0.."), bArr.length, ')'));
        return (byte) 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        hc0 hc0Var = (hc0) obj;
        hc0Var.getClass();
        byte[] bArr = hc0Var.U;
        if (hc0Var == this) {
            return 0;
        }
        byte[] bArr2 = this.U;
        int iMin = Math.min(bArr2.length, bArr.length);
        for (int i = 0; i < iMin; i++) {
            int iE = oz3.e(bArr2[i] & 255, bArr[i] & 255);
            if (iE != 0) {
                return iE;
            }
        }
        return oz3.e(bArr2.length, bArr.length);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || hc0.class != obj.getClass()) {
            return false;
        }
        hc0 hc0Var = (hc0) obj;
        byte[] bArr = hc0Var.U;
        int length = bArr.length;
        byte[] bArr2 = this.U;
        if (length != bArr2.length) {
            return false;
        }
        int i2 = hc0Var.V;
        if (i2 == 0 || (i = this.V) == 0 || i2 == i) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.V;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.U);
        this.V = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        byte[] bArr = this.U;
        if (bArr.length == 0) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(bArr.length);
        StringBuilder sb = new StringBuilder((bArr.length * 2) + strValueOf.length() + 22);
        sb.append("ByteString(size=");
        sb.append(strValueOf);
        sb.append(" hex=");
        for (byte b : bArr) {
            char[] cArr = X;
            sb.append(cArr[(b >>> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        sb.append(')');
        return sb.toString();
    }

    public hc0(byte[] bArr) {
        this.U = bArr;
    }
}
