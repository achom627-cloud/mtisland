package defpackage;

import java.nio.charset.CharacterCodingException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g24 implements Iterator, h34 {
    public final i14 U;
    public final c06 V;
    public final p34 W;
    public boolean X = true;
    public boolean Y;

    public g24(i14 i14Var, c06 c06Var, p34 p34Var) {
        this.U = i14Var;
        this.V = c06Var;
        this.W = p34Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.Y) {
            return false;
        }
        c06 c06Var = this.V;
        if (c06Var.w() == 9) {
            this.Y = true;
            c06Var.h((byte) 9);
            if (c06Var.w() == 10) {
                return false;
            }
            if (c06Var.w() != 8) {
                c06Var.p();
                return false;
            }
            h0.r(c06Var, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6);
            throw null;
        }
        if (c06Var.w() != 10 || this.Y) {
            return true;
        }
        String strE = ny9.e((byte) 9);
        int i = c06Var.V;
        int i2 = i > 0 ? i - 1 : i;
        os osVar = c06Var.c0;
        h0.r(c06Var, j33.o("Expected ", strE, ", but had '", (i == osVar.V || i2 < 0) ? "EOF" : String.valueOf(osVar.U[i2]), "' instead"), i2, null, 4);
        throw null;
    }

    @Override // java.util.Iterator
    public final Object next() throws CharacterCodingException {
        boolean z = this.X;
        c06 c06Var = this.V;
        if (z) {
            this.X = false;
        } else {
            c06Var.i(',');
        }
        l08 l08Var = l08.OBJ;
        p34 p34Var = this.W;
        return new d27(this.U, l08Var, c06Var, p34Var.c()).a(p34Var);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
