package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h91 implements CharSequence, Appendable {
    public final c95 U;
    public ArrayList V;
    public char[] W;
    public String X;
    public boolean Y;
    public int Z;
    public int a0;

    public h91() {
        c95 c95Var = k91.a;
        c95Var.getClass();
        this.U = c95Var;
    }

    public final char[] a(int i) {
        ArrayList arrayList = this.V;
        if (arrayList != null) {
            char[] cArr = this.W;
            cArr.getClass();
            return (char[]) arrayList.get(i / cArr.length);
        }
        if (i >= 2048) {
            e(i);
            throw null;
        }
        char[] cArr2 = this.W;
        if (cArr2 != null) {
            return cArr2;
        }
        e(i);
        throw null;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            return this;
        }
        int i3 = i;
        while (i3 < i2) {
            char[] cArrD = d();
            int length = cArrD.length;
            int i4 = this.Z;
            int i5 = length - i4;
            int iMin = Math.min(i2 - i3, i4);
            for (int i6 = 0; i6 < iMin; i6++) {
                cArrD[i5 + i6] = charSequence.charAt(i3 + i6);
            }
            i3 += iMin;
            this.Z -= iMin;
        }
        this.X = null;
        this.a0 = (i2 - i) + this.a0;
        return this;
    }

    public final CharSequence b(int i, int i2) {
        if (i == i2) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i2 - i);
        for (int i3 = i - (i % 2048); i3 < i2; i3 += 2048) {
            char[] cArrA = a(i3);
            int iMin = Math.min(i2 - i3, 2048);
            for (int iMax = Math.max(0, i - i3); iMax < iMin; iMax++) {
                sb.append(cArrA[iMax]);
            }
        }
        return sb;
    }

    public final char c(int i) {
        char[] cArrA = a(i);
        char[] cArr = this.W;
        cArr.getClass();
        return cArrA[i % cArr.length];
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        if (i < 0) {
            ev2.g(kq5.n("index is negative: ", i));
            return (char) 0;
        }
        if (i < this.a0) {
            return c(i);
        }
        ev2.g(kq5.p(hi0.o(i, "index ", " is not in range [0, "), this.a0, ')'));
        return (char) 0;
    }

    public final char[] d() {
        if (this.Z != 0) {
            char[] cArr = this.W;
            cArr.getClass();
            return cArr;
        }
        char[] cArr2 = (char[]) this.U.D();
        char[] cArr3 = this.W;
        this.W = cArr2;
        this.Z = cArr2.length;
        this.Y = false;
        if (cArr3 != null) {
            ArrayList arrayList = this.V;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.V = arrayList;
                arrayList.add(cArr3);
            }
            arrayList.add(cArr2);
        }
        return cArr2;
    }

    public final void e(int i) {
        if (this.Y) {
            throw new IllegalStateException("Buffer is already released");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" is not in range [0; ");
        char[] cArr = this.W;
        cArr.getClass();
        sb.append(cArr.length - this.Z);
        sb.append(')');
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (this.a0 == charSequence.length()) {
                int i = this.a0;
                for (int i2 = 0; i2 < i; i2++) {
                    if (c(i2) != charSequence.charAt(i2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.X;
        if (str != null) {
            return str.hashCode();
        }
        int i = this.a0;
        int iC = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iC = (iC * 31) + c(i2);
        }
        return iC;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.a0;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(("startIndex (" + i + ") should be less or equal to endIndex (" + i2 + ')').toString());
        }
        if (i < 0) {
            ev2.g(kq5.n("startIndex is negative: ", i));
            return null;
        }
        if (i2 <= this.a0) {
            return new f91(this, i, i2);
        }
        ev2.g(kq5.p(hi0.o(i2, "endIndex (", ") is greater than length ("), this.a0, ')'));
        return null;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.X;
        if (str != null) {
            return str;
        }
        String string = b(0, this.a0).toString();
        this.X = string;
        return string;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        char[] cArrD = d();
        char[] cArr = this.W;
        cArr.getClass();
        int length = cArr.length;
        int i = this.Z;
        cArrD[length - i] = c;
        this.X = null;
        this.Z = i - 1;
        this.a0++;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }
}
