package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class un3 {
    public final h91 a;
    public int b;
    public int c;
    public kj3 d;

    public un3(h91 h91Var) {
        h91Var.getClass();
        this.a = h91Var;
        this.d = (kj3) vn3.b.D();
    }

    public final f91 a(String str) {
        if (this.b == 0) {
            return null;
        }
        int i = da1.a;
        int iAbs = Math.abs(da1.a(str, 0, str.length()));
        int i2 = this.c;
        while (true) {
            int i3 = iAbs % i2;
            int i4 = i3 * 6;
            if (this.d.a(i4) == -1) {
                return null;
            }
            if (b(str, i4)) {
                return (f91) this.a.subSequence(this.d.a(i4 + 3), this.d.a(i4 + 4));
            }
            iAbs = i3 + 1;
            i2 = this.c;
        }
    }

    public final boolean b(CharSequence charSequence, int i) {
        int iA = this.d.a(i + 1);
        int iA2 = this.d.a(i + 2);
        int i2 = da1.a;
        h91 h91Var = this.a;
        h91Var.getClass();
        if (iA2 - iA != charSequence.length()) {
            return false;
        }
        for (int i3 = iA; i3 < iA2; i3++) {
            int iCharAt = h91Var.charAt(i3);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            int iCharAt2 = charSequence.charAt(i3 - iA);
            if (65 <= iCharAt2 && iCharAt2 < 91) {
                iCharAt2 += 32;
            }
            if (iCharAt != iCharAt2) {
                return false;
            }
        }
        return true;
    }

    public final void c(int i, int i2, int i3, int i4) {
        int i5;
        int i6 = this.b;
        double d = i6;
        int i7 = this.c;
        if (d >= ((double) i7) * 0.75d) {
            kj3 kj3Var = this.d;
            this.b = 0;
            this.c = (i7 * 2) | 128;
            kj3 kj3Var2 = (kj3) vn3.b.D();
            int size = (kj3Var.a.size() * 2) | 1;
            for (int i8 = 0; i8 < size; i8++) {
                kj3Var2.a.add(vn3.a.D());
            }
            this.d = kj3Var2;
            ml6 ml6VarA = ol6.a(new jj3(kj3Var, null));
            while (ml6VarA.hasNext()) {
                int iIntValue = ((Number) ml6VarA.next()).intValue();
                c(kj3Var.a(iIntValue + 1), kj3Var.a(iIntValue + 2), kj3Var.a(iIntValue + 3), kj3Var.a(iIntValue + 4));
            }
            vn3.b.X(kj3Var);
            if (i6 != this.b) {
                ev2.o("Failed requirement.");
                return;
            }
        }
        h91 h91Var = this.a;
        int iAbs = Math.abs(da1.a(h91Var, i, i2));
        CharSequence charSequenceSubSequence = h91Var.subSequence(i, i2);
        int i9 = iAbs % this.c;
        int i10 = -1;
        while (true) {
            i5 = i9 * 6;
            if (this.d.a(i5) == -1) {
                break;
            }
            if (b(charSequenceSubSequence, i5)) {
                i10 = i9;
            }
            i9 = (i9 + 1) % this.c;
        }
        this.d.b(i5, iAbs);
        this.d.b(i5 + 1, i);
        this.d.b(i5 + 2, i2);
        this.d.b(i5 + 3, i3);
        this.d.b(i5 + 4, i4);
        this.d.b(i5 + 5, -1);
        if (i10 != -1) {
            this.d.b((i10 * 6) + 5, i9);
        }
        this.b++;
    }

    public final void d() {
        this.b = 0;
        this.c = 0;
        qa0 qa0Var = vn3.b;
        qa0Var.X(this.d);
        this.d = (kj3) qa0Var.D();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        qa0 qa0Var = vn3.a;
        kj3 kj3Var = this.d;
        kj3Var.getClass();
        ml6 ml6VarA = ol6.a(new jj3(kj3Var, null));
        while (ml6VarA.hasNext()) {
            int iIntValue = ((Number) ml6VarA.next()).intValue();
            sb.append((CharSequence) "");
            int iA = this.d.a(iIntValue + 1);
            int iA2 = this.d.a(iIntValue + 2);
            h91 h91Var = this.a;
            sb.append(h91Var.subSequence(iA, iA2));
            sb.append((CharSequence) " => ");
            sb.append(h91Var.subSequence(this.d.a(iIntValue + 3), this.d.a(iIntValue + 4)));
            sb.append((CharSequence) "\n");
        }
        return sb.toString();
    }
}
