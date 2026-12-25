package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w14 extends ly9 {
    public final h0 b;
    public final sv4 c;

    public w14(h0 h0Var, i14 i14Var) {
        i14Var.getClass();
        this.b = h0Var;
        this.c = i14Var.b;
    }

    @Override // defpackage.ly9, defpackage.v82
    public final long b() {
        h0 h0Var = this.b;
        String strM = h0Var.m();
        try {
            strM.getClass();
            uk7 uk7VarW = e58.w(strM);
            if (uk7VarW != null) {
                return uk7VarW.U;
            }
            y27.o(strM);
            throw null;
        } catch (IllegalArgumentException unused) {
            h0.r(h0Var, uq1.i('\'', "Failed to parse type 'ULong' for input '", strM), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.bl1
    public final int i(rl6 rl6Var) {
        rl6Var.getClass();
        throw new IllegalStateException("unsupported");
    }

    @Override // defpackage.ly9, defpackage.v82
    public final int n() {
        h0 h0Var = this.b;
        String strM = h0Var.m();
        try {
            strM.getClass();
            pk7 pk7VarV = e58.v(strM);
            if (pk7VarV != null) {
                return pk7VarV.U;
            }
            y27.o(strM);
            throw null;
        } catch (IllegalArgumentException unused) {
            h0.r(h0Var, uq1.i('\'', "Failed to parse type 'UInt' for input '", strM), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.bl1
    public final sv4 q() {
        return this.c;
    }

    @Override // defpackage.ly9, defpackage.v82
    public final byte s() {
        ek7 ek7Var;
        h0 h0Var = this.b;
        String strM = h0Var.m();
        try {
            strM.getClass();
            pk7 pk7VarV = e58.v(strM);
            if (pk7VarV != null) {
                int i = pk7VarV.U;
                ek7Var = Integer.compareUnsigned(i, 255) > 0 ? null : new ek7((byte) i);
            }
            if (ek7Var != null) {
                return ek7Var.U;
            }
            y27.o(strM);
            throw null;
        } catch (IllegalArgumentException unused) {
            h0.r(h0Var, uq1.i('\'', "Failed to parse type 'UByte' for input '", strM), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.ly9, defpackage.v82
    public final short w() {
        dl7 dl7Var;
        h0 h0Var = this.b;
        String strM = h0Var.m();
        try {
            strM.getClass();
            pk7 pk7VarV = e58.v(strM);
            if (pk7VarV != null) {
                int i = pk7VarV.U;
                dl7Var = Integer.compareUnsigned(i, 65535) > 0 ? null : new dl7((short) i);
            }
            if (dl7Var != null) {
                return dl7Var.U;
            }
            y27.o(strM);
            throw null;
        } catch (IllegalArgumentException unused) {
            h0.r(h0Var, uq1.i('\'', "Failed to parse type 'UShort' for input '", strM), 0, null, 6);
            throw null;
        }
    }
}
