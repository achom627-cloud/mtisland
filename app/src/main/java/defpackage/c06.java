package defpackage;

import java.nio.charset.CharacterCodingException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class c06 extends h0 {
    public final o83 a0;
    public int b0;
    public final os c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c06(o83 o83Var, char[] cArr, q14 q14Var) throws CharacterCodingException {
        super(q14Var);
        q14Var.getClass();
        this.a0 = o83Var;
        this.b0 = 128;
        this.c0 = new os(cArr);
        D(0);
    }

    @Override // defpackage.h0
    public final String A(int i, int i2) {
        os osVar = this.c0;
        return y27.k(osVar.U, i, Math.min(i2, osVar.V));
    }

    public final void D(int i) throws CharacterCodingException {
        os osVar = this.c0;
        char[] cArr = osVar.U;
        if (i != 0) {
            int i2 = this.V;
            System.arraycopy(cArr, i2, cArr, 0, (i2 + i) - i2);
        }
        int i3 = osVar.V;
        while (i != i3) {
            o83 o83Var = this.a0;
            o83Var.getClass();
            int iA = ((ea1) o83Var.U).a(cArr, i, i3 - i);
            if (iA == -1) {
                osVar.V = Math.min(osVar.U.length, i);
                this.b0 = -1;
                break;
            }
            i += iA;
        }
        this.V = 0;
    }

    @Override // defpackage.h0
    public final void c(int i, int i2) {
        ((StringBuilder) this.Z).append(this.c0.U, i, i2 - i);
    }

    @Override // defpackage.h0
    public boolean d() throws CharacterCodingException {
        o();
        int i = this.V;
        while (true) {
            int iY = y(i);
            if (iY == -1) {
                this.V = iY;
                return false;
            }
            char c = this.c0.U[iY];
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t') {
                this.V = iY;
                return h0.u(c);
            }
            i = iY + 1;
        }
    }

    @Override // defpackage.h0
    public final String f() throws CharacterCodingException {
        i('\"');
        int i = this.V;
        os osVar = this.c0;
        int i2 = osVar.V;
        char[] cArr = osVar.U;
        int i3 = i;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (cArr[i3] == '\"') {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            int iY = y(i);
            int i4 = this.V;
            if (iY != -1) {
                return l(osVar, i4, iY);
            }
            int i5 = i4 > 0 ? i4 - 1 : i4;
            h0.r(this, kq5.o("Expected quotation mark '\"', but had '", (i4 == osVar.V || i5 < 0) ? "EOF" : String.valueOf(osVar.U[i5]), "' instead"), i5, null, 4);
            throw null;
        }
        for (int i6 = i; i6 < i3; i6++) {
            if (cArr[i6] == '\\') {
                return l(osVar, this.V, i6);
            }
        }
        this.V = i3 + 1;
        return y27.k(cArr, i, Math.min(i3, osVar.V));
    }

    @Override // defpackage.h0
    public byte g() throws CharacterCodingException {
        o();
        int i = this.V;
        while (true) {
            int iY = y(i);
            if (iY == -1) {
                this.V = iY;
                return (byte) 10;
            }
            int i2 = iY + 1;
            byte bC = ny9.c(this.c0.U[iY]);
            if (bC != 3) {
                this.V = i2;
                return bC;
            }
            i = i2;
        }
    }

    @Override // defpackage.h0
    public void i(char c) throws CharacterCodingException {
        o();
        int i = this.V;
        while (true) {
            int iY = y(i);
            if (iY == -1) {
                this.V = iY;
                C(c);
                throw null;
            }
            int i2 = iY + 1;
            char c2 = this.c0.U[iY];
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t') {
                this.V = i2;
                if (c2 == c) {
                    return;
                }
                C(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // defpackage.h0
    public final void o() throws CharacterCodingException {
        int i = this.c0.V - this.V;
        if (i > this.b0) {
            return;
        }
        D(i);
    }

    @Override // defpackage.h0
    public final CharSequence t() {
        return this.c0;
    }

    @Override // defpackage.h0
    public final String v(String str, boolean z) {
        str.getClass();
        return null;
    }

    @Override // defpackage.h0
    public final int y(int i) throws CharacterCodingException {
        os osVar = this.c0;
        if (i < osVar.V) {
            return i;
        }
        this.V = i;
        o();
        return (this.V != 0 || osVar.length() == 0) ? -1 : 0;
    }

    @Override // defpackage.h0
    public int z() throws CharacterCodingException {
        int iY;
        char c;
        int i = this.V;
        while (true) {
            iY = y(i);
            if (iY == -1 || !((c = this.c0.U[iY]) == ' ' || c == '\n' || c == '\r' || c == '\t')) {
                break;
            }
            i = iY + 1;
        }
        this.V = iY;
        return iY;
    }
}
