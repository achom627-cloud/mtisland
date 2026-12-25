package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {
    public final /* synthetic */ int U = 0;
    public int V;
    public final Object W;
    public final Object X;
    public Object Y;
    public Object Z;

    public h0(q14 q14Var) {
        q14Var.getClass();
        this.W = q14Var;
        this.X = new sf(q14Var);
        this.Z = new StringBuilder();
    }

    public static /* synthetic */ void r(h0 h0Var, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = h0Var.V;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        h0Var.q(i, str, str2);
        throw null;
    }

    public static boolean u(char c) {
        return (c == ',' || c == ':' || c == ']' || c == '}') ? false : true;
    }

    public String A(int i, int i2) {
        return t().subSequence(i, i2).toString();
    }

    public boolean B() {
        int iZ = z();
        CharSequence charSequenceT = t();
        if (iZ >= charSequenceT.length() || iZ == -1 || charSequenceT.charAt(iZ) != ',') {
            return false;
        }
        this.V++;
        return true;
    }

    public void C(char c) {
        int i = this.V;
        if (i > 0 && c == '\"') {
            try {
                this.V = i - 1;
                String strM = m();
                this.V = i;
                if (oz3.d(strM, "null")) {
                    q(this.V - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.V = i;
                throw th;
            }
        }
        String strE = ny9.e(ny9.c(c));
        int i2 = this.V;
        int i3 = i2 > 0 ? i2 - 1 : i2;
        r(this, j33.o("Expected ", strE, ", but had '", (i2 == t().length() || i3 < 0) ? "EOF" : String.valueOf(t().charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    public void a() {
        this.Y = (Map.Entry) this.Z;
        Iterator it = (Iterator) this.X;
        this.Z = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    public int b(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.Z).append((char) (s(charSequence, i + 3) + (s(charSequence, i) << 12) + (s(charSequence, i + 1) << 8) + (s(charSequence, i + 2) << 4)));
            return i2;
        }
        this.V = i;
        o();
        if (this.V + 4 < charSequence.length()) {
            return b(charSequence, this.V);
        }
        r(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void c(int i, int i2) {
        ((StringBuilder) this.Z).append(t(), i, i2);
    }

    public abstract boolean d();

    public void e(String str, int i) {
        if (t().length() - i < str.length()) {
            r(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (t().charAt(i + i2) | ' ')) {
                r(this, "Expected valid boolean literal prefix, but had '" + m() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.V = str.length() + i;
    }

    public abstract String f();

    public abstract byte g();

    public byte h(byte b) {
        byte bG = g();
        if (bG == b) {
            return bG;
        }
        String strE = ny9.e(b);
        int i = this.V;
        int i2 = i > 0 ? i - 1 : i;
        r(this, j33.o("Expected ", strE, ", but had '", (i == t().length() || i2 < 0) ? "EOF" : String.valueOf(t().charAt(i2)), "' instead"), i2, null, 4);
        throw null;
    }

    public boolean hasNext() {
        return ((Map.Entry) this.Z) != null;
    }

    public abstract void i(char c);

    public long j() {
        boolean z;
        boolean z2;
        boolean z3;
        double dPow;
        int iY = y(z());
        if (iY >= t().length() || iY == -1) {
            r(this, "EOF", 0, null, 6);
            throw null;
        }
        if (t().charAt(iY) == '\"') {
            iY++;
            if (iY == t().length()) {
                r(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i = iY;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        long j = 0;
        long j2 = 0;
        while (true) {
            if (i == t().length()) {
                z = z;
                z2 = z5;
                z3 = z6;
                break;
            }
            char cCharAt = t().charAt(i);
            z = z;
            if ((cCharAt != 'e' && cCharAt != 'E') || z5) {
                z2 = z5;
                if (cCharAt == '-' && z2) {
                    if (i == iY) {
                        r(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z5 = z2;
                    z4 = false;
                } else if (cCharAt != '+' || !z2) {
                    z3 = z6;
                    if (cCharAt != '-') {
                        if (ny9.c(cCharAt) != 0) {
                            break;
                        }
                        int i2 = i + 1;
                        int i3 = cCharAt - '0';
                        if (i3 < 0 || i3 >= 10) {
                            r(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                            throw null;
                        }
                        if (z2) {
                            j = (j * 10) + ((long) i3);
                        } else {
                            j2 = (j2 * 10) - ((long) i3);
                            if (j2 > 0) {
                                r(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        i = i2;
                        z5 = z2;
                        z6 = z3;
                    } else {
                        if (i != iY) {
                            r(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                            throw null;
                        }
                        i++;
                        z5 = z2;
                        z6 = true;
                    }
                } else {
                    if (i == iY) {
                        r(this, "Unexpected symbol '+' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z5 = z2;
                    z4 = true;
                }
            } else {
                if (i == iY) {
                    r(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                    throw null;
                }
                i++;
                z4 = true;
                z5 = true;
            }
        }
        boolean z7 = i != iY;
        if (iY == i || (z3 && iY == i - 1)) {
            r(this, "Expected numeric literal", i, null, 4);
            throw null;
        }
        if (z) {
            if (!z7) {
                r(this, "EOF", 0, null, 6);
                throw null;
            }
            if (t().charAt(i) != '\"') {
                r(this, "Expected closing quotation mark", i, null, 4);
                throw null;
            }
            i++;
        }
        this.V = i;
        if (z2) {
            double d = j2;
            if (!z4) {
                dPow = Math.pow(10.0d, -j);
            } else {
                if (!z4) {
                    ev2.m();
                    return 0L;
                }
                dPow = Math.pow(10.0d, j);
            }
            double d2 = d * dPow;
            if (d2 > 9.223372036854776E18d || d2 < -9.223372036854776E18d) {
                r(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d2) != d2) {
                r(this, "Can't convert " + d2 + " to Long", 0, null, 6);
                throw null;
            }
            j2 = (long) d2;
        }
        if (z3) {
            return j2;
        }
        if (j2 != Long.MIN_VALUE) {
            return -j2;
        }
        r(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public String k() {
        String str = (String) this.Y;
        if (str == null) {
            return f();
        }
        str.getClass();
        this.Y = null;
        return str;
    }

    public String l(CharSequence charSequence, int i, int i2) {
        String string;
        StringBuilder sb = (StringBuilder) this.Z;
        charSequence.getClass();
        char cCharAt = charSequence.charAt(i2);
        boolean z = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                c(i, i2);
                int iY = y(i2 + 1);
                if (iY == -1) {
                    r(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int iB = iY + 1;
                char cCharAt2 = t().charAt(iY);
                if (cCharAt2 == 'u') {
                    iB = b(t(), iB);
                } else {
                    char c = cCharAt2 < 'u' ? n91.a[cCharAt2] : (char) 0;
                    if (c == 0) {
                        r(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    sb.append(c);
                }
                i = y(iB);
                if (i == -1) {
                    r(this, "Unexpected EOF", i, null, 4);
                    throw null;
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    c(i, i2);
                    i = y(i2);
                    if (i == -1) {
                        r(this, "Unexpected EOF", i, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                }
                cCharAt = charSequence.charAt(i2);
            }
            i2 = i;
            z = true;
            cCharAt = charSequence.charAt(i2);
        }
        if (z) {
            c(i, i2);
            string = sb.toString();
            sb.setLength(0);
        } else {
            string = A(i, i2);
        }
        this.V = i2 + 1;
        return string;
    }

    public String m() {
        String strA;
        StringBuilder sb = (StringBuilder) this.Z;
        String str = (String) this.Y;
        if (str != null) {
            str.getClass();
            this.Y = null;
            return str;
        }
        int iZ = z();
        if (iZ >= t().length() || iZ == -1) {
            r(this, "EOF", iZ, null, 4);
            throw null;
        }
        byte bC = ny9.c(t().charAt(iZ));
        if (bC == 1) {
            return k();
        }
        if (bC != 0) {
            r(this, "Expected beginning of the string, but got " + t().charAt(iZ), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (ny9.c(t().charAt(iZ)) == 0) {
            iZ++;
            if (iZ >= t().length()) {
                c(this.V, iZ);
                int iY = y(iZ);
                if (iY == -1) {
                    this.V = iZ;
                    c(0, 0);
                    String string = sb.toString();
                    sb.setLength(0);
                    return string;
                }
                iZ = iY;
                z = true;
            }
        }
        int i = this.V;
        if (z) {
            c(i, iZ);
            String string2 = sb.toString();
            sb.setLength(0);
            strA = string2;
        } else {
            strA = A(i, iZ);
        }
        this.V = iZ;
        return strA;
    }

    public String n() {
        String strM = m();
        if (!oz3.d(strM, "null") || t().charAt(this.V - 1) == '\"') {
            return strM;
        }
        r(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    public void p() {
        if (g() == 10) {
            return;
        }
        r(this, "Expected EOF after parsing, but had " + t().charAt(this.V - 1) + " instead", 0, null, 6);
        throw null;
    }

    public void q(int i, String str, String str2) {
        String strA = ((sf) this.X).a();
        CharSequence charSequenceT = t();
        charSequenceT.getClass();
        throw new x14(w6a.a(i, str, strA, str2, ((q14) this.W).k ? w6a.d(charSequenceT, i).toString() : null));
    }

    public void remove() {
        vw6 vw6Var = (vw6) this.W;
        if (vw6Var.d().d != this.V) {
            ev2.b();
            return;
        }
        Map.Entry entry = (Map.Entry) this.Y;
        if (entry == null) {
            throw new IllegalStateException();
        }
        vw6Var.remove(entry.getKey());
        this.Y = null;
        this.V = vw6Var.d().d;
    }

    public int s(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        r(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public abstract CharSequence t();

    public String toString() {
        switch (this.U) {
            case 0:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append((Object) t());
                sb.append("', currentPosition=");
                return kq5.p(sb, this.V, ')');
            default:
                return super.toString();
        }
    }

    public abstract String v(String str, boolean z);

    public byte w() {
        CharSequence charSequenceT = t();
        int i = this.V;
        while (true) {
            int iY = y(i);
            if (iY == -1) {
                this.V = iY;
                return (byte) 10;
            }
            char cCharAt = charSequenceT.charAt(iY);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.V = iY;
                return ny9.c(cCharAt);
            }
            i = iY + 1;
        }
    }

    public String x(boolean z) {
        String strK;
        byte bW = w();
        if (z) {
            if (bW != 1 && bW != 0) {
                return null;
            }
            strK = m();
        } else {
            if (bW != 1) {
                return null;
            }
            strK = k();
        }
        this.Y = strK;
        return strK;
    }

    public abstract int y(int i);

    public abstract int z();

    public h0(vw6 vw6Var, Iterator it) {
        this.W = vw6Var;
        this.X = it;
        this.V = vw6Var.d().d;
        a();
    }

    public void o() {
    }
}
