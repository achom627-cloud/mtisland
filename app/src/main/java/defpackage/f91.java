package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f91 implements CharSequence {
    public final int U;
    public final int V;
    public String W;
    public final /* synthetic */ h91 X;

    public f91(h91 h91Var, int i, int i2) {
        this.X = h91Var;
        this.U = i;
        this.V = i2;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        int i2 = this.U + i;
        if (i < 0) {
            ev2.g(kq5.n("index is negative: ", i));
            return (char) 0;
        }
        if (i2 < this.V) {
            return this.X.c(i2);
        }
        StringBuilder sbO = hi0.o(i, "index (", ") should be less than length (");
        sbO.append(length());
        sbO.append(')');
        throw new IllegalArgumentException(sbO.toString().toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence.length() == length()) {
                int length = length();
                for (int i = 0; i < length; i++) {
                    if (this.X.c(this.U + i) != charSequence.charAt(i)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.W;
        if (str != null) {
            return str.hashCode();
        }
        int iC = 0;
        for (int i = this.U; i < this.V; i++) {
            iC = (iC * 31) + this.X.c(i);
        }
        return iC;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.V - this.U;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0) {
            ev2.g(kq5.n("start is negative: ", i));
            return null;
        }
        if (i > i2) {
            throw new IllegalArgumentException(("start (" + i + ") should be less or equal to end (" + i2 + ')').toString());
        }
        int i3 = this.V;
        int i4 = this.U;
        if (i2 > i3 - i4) {
            ev2.e(length(), 41, "end should be less than length (");
            return null;
        }
        if (i == i2) {
            return "";
        }
        return new f91(this.X, i + i4, i4 + i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.W;
        if (str != null) {
            return str;
        }
        String string = this.X.b(this.U, this.V).toString();
        this.W = string;
        return string;
    }
}
