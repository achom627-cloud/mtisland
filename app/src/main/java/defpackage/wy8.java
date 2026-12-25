package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wy8 extends yy8 {
    public wy8(String str, String str2) {
        this(new ry8(str, str2.toCharArray()), (Character) '=');
    }

    public final void a(Appendable appendable, byte[] bArr, int i) {
        ry8 ry8Var;
        int i2 = 0;
        c89.q(0, i, bArr.length);
        int i3 = i;
        int i4 = 0;
        while (true) {
            ry8Var = this.a;
            if (i3 < 3) {
                break;
            }
            int i5 = ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4] & 255) << 16) | (bArr[i4 + 2] & 255);
            char[] cArr = ry8Var.b;
            StringBuilder sb = (StringBuilder) appendable;
            sb.append(cArr[i5 >>> 18]);
            sb.append(cArr[(i5 >>> 12) & 63]);
            sb.append(cArr[(i5 >>> 6) & 63]);
            sb.append(cArr[i5 & 63]);
            i4 += 3;
            i3 -= 3;
        }
        if (i4 < i) {
            int i6 = i - i4;
            StringBuilder sb2 = (StringBuilder) appendable;
            c89.q(i4, i4 + i6, bArr.length);
            int i7 = ry8Var.f;
            if (i6 > i7) {
                b66.j();
                return;
            }
            long j = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                j = (j | ((long) (bArr[i4 + i8] & 255))) << 8;
            }
            int i9 = (i6 + 1) * 8;
            int i10 = ry8Var.d;
            while (i2 < i6 * 8) {
                sb2.append(ry8Var.b[((int) (j >>> ((i9 - i10) - i2))) & ry8Var.c]);
                i2 += i10;
            }
            if (this.b != null) {
                while (i2 < i7 * 8) {
                    sb2.append('=');
                    i2 += i10;
                }
            }
        }
    }

    public wy8(ry8 ry8Var, Character ch) {
        super(ry8Var, ch);
        if (ry8Var.b.length == 64) {
            return;
        }
        b66.j();
        throw null;
    }
}
