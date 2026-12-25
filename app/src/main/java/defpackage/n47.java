package defpackage;

import android.database.Cursor;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n47 extends o47 {
    public int[] X;
    public long[] Y;
    public double[] Z;
    public String[] a0;
    public byte[][] b0;
    public Cursor c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n47(n83 n83Var, String str) {
        super(n83Var, str);
        n83Var.getClass();
        str.getClass();
        this.X = new int[0];
        this.Y = new long[0];
        this.Z = new double[0];
        this.a0 = new String[0];
        this.b0 = new byte[0][];
    }

    public static void r(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            dz9.d("column index out of range", 25);
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.W) {
            l();
            reset();
        }
        this.W = true;
    }

    @Override // defpackage.s96
    public final void f(double d, int i) {
        g();
        h(2, i);
        this.X[i] = 2;
        this.Z[i] = d;
    }

    @Override // defpackage.s96
    public final int getColumnCount() {
        g();
        m();
        Cursor cursor = this.c0;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // defpackage.s96
    public final String getColumnName(int i) {
        g();
        m();
        Cursor cursor = this.c0;
        if (cursor == null) {
            ev2.r("Required value was null.");
            return null;
        }
        r(cursor, i);
        String columnName = cursor.getColumnName(i);
        columnName.getClass();
        return columnName;
    }

    @Override // defpackage.s96
    public final double getDouble(int i) {
        g();
        Cursor cursorV = v();
        r(cursorV, i);
        return cursorV.getDouble(i);
    }

    @Override // defpackage.s96
    public final long getLong(int i) {
        g();
        Cursor cursorV = v();
        r(cursorV, i);
        return cursorV.getLong(i);
    }

    public final void h(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.X;
        if (iArr.length < i3) {
            this.X = Arrays.copyOf(iArr, i3);
        }
        if (i == 1) {
            long[] jArr = this.Y;
            if (jArr.length < i3) {
                this.Y = Arrays.copyOf(jArr, i3);
                return;
            }
            return;
        }
        if (i == 2) {
            double[] dArr = this.Z;
            if (dArr.length < i3) {
                this.Z = Arrays.copyOf(dArr, i3);
                return;
            }
            return;
        }
        if (i == 3) {
            String[] strArr = this.a0;
            if (strArr.length < i3) {
                this.a0 = (String[]) Arrays.copyOf(strArr, i3);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        byte[][] bArr = this.b0;
        if (bArr.length < i3) {
            this.b0 = (byte[][]) Arrays.copyOf(bArr, i3);
        }
    }

    @Override // defpackage.s96
    public final void i(int i) {
        g();
        h(5, i);
        this.X[i] = 5;
    }

    @Override // defpackage.s96
    public final boolean isNull(int i) {
        g();
        Cursor cursorV = v();
        r(cursorV, i);
        return cursorV.isNull(i);
    }

    @Override // defpackage.s96
    public final void k(int i, long j) {
        g();
        h(1, i);
        this.X[i] = 1;
        this.Y[i] = j;
    }

    @Override // defpackage.o47, defpackage.s96
    public final void l() {
        g();
        this.X = new int[0];
        this.Y = new long[0];
        this.Z = new double[0];
        this.a0 = new String[0];
        this.b0 = new byte[0][];
    }

    public final void m() {
        if (this.c0 == null) {
            this.c0 = this.U.v(new o83(this));
        }
    }

    @Override // defpackage.s96
    public final boolean m0() {
        g();
        m();
        Cursor cursor = this.c0;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        ev2.r("Required value was null.");
        return false;
    }

    @Override // defpackage.o47, defpackage.s96
    public final void reset() {
        g();
        Cursor cursor = this.c0;
        if (cursor != null) {
            cursor.close();
        }
        this.c0 = null;
    }

    @Override // defpackage.s96
    public final void s(String str, int i) {
        str.getClass();
        g();
        h(3, i);
        this.X[i] = 3;
        this.a0[i] = str;
    }

    @Override // defpackage.s96
    public final String t(int i) {
        g();
        Cursor cursorV = v();
        r(cursorV, i);
        String string = cursorV.getString(i);
        string.getClass();
        return string;
    }

    public final Cursor v() {
        Cursor cursor = this.c0;
        if (cursor != null) {
            return cursor;
        }
        dz9.d("no row", 21);
        throw null;
    }
}
