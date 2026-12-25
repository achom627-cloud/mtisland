package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class os implements CharSequence {
    public final char[] U;
    public int V;

    public os(char[] cArr) {
        this.U = cArr;
        this.V = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.U[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.V;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return y27.k(this.U, i, Math.min(i2, this.V));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        int i = this.V;
        return y27.k(this.U, 0, Math.min(i, i));
    }
}
