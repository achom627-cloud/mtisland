package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a40 extends cg7 {
    public final int c;
    public final int d;

    public a40(cg7 cg7Var, int i, int i2) {
        super(cg7Var);
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.cg7
    public final void a(b40 b40Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                b40Var.b(31, 5);
                if (i2 > 62) {
                    b40Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    b40Var.b(Math.min(i2, 31), 5);
                } else {
                    b40Var.b(i2 - 31, 5);
                }
            }
            b40Var.b(bArr[this.c + i], 8);
            i++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        int i = this.c;
        sb.append(i);
        sb.append("::");
        sb.append((i + this.d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
