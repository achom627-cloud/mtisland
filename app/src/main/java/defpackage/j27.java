package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class j27 extends h0 {
    public final String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j27(String str, q14 q14Var) {
        super(q14Var);
        str.getClass();
        this.a0 = str;
    }

    @Override // defpackage.h0
    public boolean d() {
        int i = this.V;
        if (i == -1) {
            return false;
        }
        while (true) {
            String str = this.a0;
            if (i >= str.length()) {
                this.V = i;
                return false;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.V = i;
                return h0.u(cCharAt);
            }
            i++;
        }
    }

    @Override // defpackage.h0
    public final String f() {
        i('\"');
        int i = this.V;
        String str = this.a0;
        int iD = r27.D(str, '\"', i, 4);
        if (iD == -1) {
            m();
            int i2 = this.V;
            h0.r(this, kq5.o("Expected quotation mark '\"', but had '", (i2 == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, null, 4);
            throw null;
        }
        for (int i3 = i; i3 < iD; i3++) {
            if (str.charAt(i3) == '\\') {
                return l(str, this.V, i3);
            }
        }
        this.V = iD + 1;
        return str.substring(i, iD);
    }

    @Override // defpackage.h0
    public byte g() {
        String str;
        int i = this.V;
        while (true) {
            str = this.a0;
            if (i == -1 || i >= str.length()) {
                break;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.V = i2;
                return ny9.c(cCharAt);
            }
            i = i2;
        }
        this.V = str.length();
        return (byte) 10;
    }

    @Override // defpackage.h0
    public void i(char c) {
        int i = this.V;
        if (i == -1) {
            C(c);
            throw null;
        }
        while (true) {
            String str = this.a0;
            if (i >= str.length()) {
                this.V = -1;
                C(c);
                throw null;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.V = i2;
                if (cCharAt == c) {
                    return;
                }
                C(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // defpackage.h0
    public final CharSequence t() {
        return this.a0;
    }

    @Override // defpackage.h0
    public final String v(String str, boolean z) {
        str.getClass();
        int i = this.V;
        try {
            if (g() == 6 && oz3.d(x(z), str)) {
                this.Y = null;
                if (g() == 5) {
                    return x(z);
                }
            }
            return null;
        } finally {
            this.V = i;
            this.Y = null;
        }
    }

    @Override // defpackage.h0
    public final int y(int i) {
        if (i < this.a0.length()) {
            return i;
        }
        return -1;
    }

    @Override // defpackage.h0
    public int z() {
        char cCharAt;
        int i = this.V;
        if (i == -1) {
            return i;
        }
        while (true) {
            String str = this.a0;
            if (i >= str.length() || !((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i++;
        }
        this.V = i;
        return i;
    }
}
