package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zf8 {
    public final byte[] a;
    public final int b;
    public final boolean c;

    public zf8(int i, boolean z, byte[] bArr) {
        this.a = bArr;
        this.b = i;
        this.c = z;
    }

    public final String toString() {
        int i = this.b;
        int length = String.valueOf(i).length();
        String str = true != this.c ? "]" : "(last)]";
        StringBuilder sb = new StringBuilder(str.length() + length + 23);
        sb.append("TransactionData[");
        sb.append(i);
        sb.append("b array");
        sb.append(str);
        return sb.toString();
    }
}
