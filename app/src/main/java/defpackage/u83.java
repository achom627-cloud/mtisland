package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class u83 implements j47 {
    public final SQLiteProgram U;

    public u83(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.U = sQLiteProgram;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.U.close();
    }

    @Override // defpackage.j47
    public final void f(double d, int i) {
        this.U.bindDouble(i, d);
    }

    @Override // defpackage.j47
    public final void i(int i) {
        this.U.bindNull(i);
    }

    @Override // defpackage.j47
    public final void i0(int i, byte[] bArr) {
        this.U.bindBlob(i, bArr);
    }

    @Override // defpackage.j47
    public final void k(int i, long j) {
        this.U.bindLong(i, j);
    }

    @Override // defpackage.j47
    public final void l() {
        this.U.clearBindings();
    }

    @Override // defpackage.j47
    public final void l0(String str, int i) {
        str.getClass();
        this.U.bindString(i, str);
    }
}
