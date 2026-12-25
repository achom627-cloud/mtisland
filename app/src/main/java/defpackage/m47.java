package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m47 extends o47 {
    public final /* synthetic */ int X = 1;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m47(n83 n83Var, String str) {
        super(n83Var, str);
        n83Var.getClass();
        str.getClass();
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = n83Var.U.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        this.Y = new v83(sQLiteStatementCompileStatement);
    }

    @Override // defpackage.s96
    public boolean Y() {
        switch (this.X) {
            case 0:
                return ((n47) this.Y).Y();
            default:
                return super.Y();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.X;
        Object obj = this.Y;
        switch (i) {
            case 0:
                ((n47) obj).close();
                break;
            case 1:
                ((v83) obj).close();
                this.W = true;
                break;
            default:
                this.W = true;
                break;
        }
    }

    @Override // defpackage.s96
    public final void f(double d, int i) {
        int i2 = this.X;
        Object obj = this.Y;
        switch (i2) {
            case 0:
                ((n47) obj).f(d, i);
                return;
            case 1:
                g();
                ((v83) obj).f(d, i);
                return;
            default:
                g();
                dz9.d("column index out of range", 25);
                throw null;
        }
    }

    @Override // defpackage.s96
    public final int getColumnCount() {
        switch (this.X) {
            case 0:
                return ((n47) this.Y).getColumnCount();
            case 1:
                g();
                return 0;
            default:
                g();
                return 0;
        }
    }

    @Override // defpackage.s96
    public final String getColumnName(int i) {
        switch (this.X) {
            case 0:
                return ((n47) this.Y).getColumnName(i);
            case 1:
                g();
                dz9.d("no row", 21);
                throw null;
            default:
                g();
                dz9.d("no row", 21);
                throw null;
        }
    }

    @Override // defpackage.s96
    public final double getDouble(int i) {
        switch (this.X) {
            case 0:
                return ((n47) this.Y).getDouble(i);
            case 1:
                g();
                dz9.d("no row", 21);
                throw null;
            default:
                g();
                dz9.d("no row", 21);
                throw null;
        }
    }

    @Override // defpackage.s96
    public final long getLong(int i) {
        switch (this.X) {
            case 0:
                return ((n47) this.Y).getLong(i);
            case 1:
                g();
                dz9.d("no row", 21);
                throw null;
            default:
                g();
                dz9.d("no row", 21);
                throw null;
        }
    }

    @Override // defpackage.s96
    public final void i(int i) {
        int i2 = this.X;
        Object obj = this.Y;
        switch (i2) {
            case 0:
                ((n47) obj).i(i);
                return;
            case 1:
                g();
                ((v83) obj).i(i);
                return;
            default:
                g();
                dz9.d("column index out of range", 25);
                throw null;
        }
    }

    @Override // defpackage.s96
    public final boolean isNull(int i) {
        switch (this.X) {
            case 0:
                return ((n47) this.Y).isNull(i);
            case 1:
                g();
                dz9.d("no row", 21);
                throw null;
            default:
                g();
                dz9.d("no row", 21);
                throw null;
        }
    }

    @Override // defpackage.s96
    public final void k(int i, long j) {
        int i2 = this.X;
        Object obj = this.Y;
        switch (i2) {
            case 0:
                ((n47) obj).k(i, j);
                return;
            case 1:
                g();
                ((v83) obj).k(i, j);
                return;
            default:
                g();
                dz9.d("column index out of range", 25);
                throw null;
        }
    }

    @Override // defpackage.o47, defpackage.s96
    public void l() {
        int i = this.X;
        Object obj = this.Y;
        switch (i) {
            case 0:
                ((n47) obj).l();
                break;
            case 1:
                g();
                ((v83) obj).l();
                break;
            default:
                super.l();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    @Override // defpackage.s96
    public final boolean m0() throws IllegalAccessException, InvocationTargetException {
        int i = this.X;
        n83 n83Var = this.U;
        Object obj = this.Y;
        switch (i) {
            case 0:
                n47 n47Var = (n47) obj;
                boolean zM0 = n47Var.m0();
                if (n47Var.t(0).equalsIgnoreCase("wal")) {
                    n83Var.U.enableWriteAheadLogging();
                } else {
                    n83Var.U.disableWriteAheadLogging();
                }
                return zM0;
            case 1:
                g();
                ((v83) obj).V.execute();
                return false;
            default:
                int iOrdinal = ((l47) obj).ordinal();
                if (iOrdinal == 0) {
                    n83Var.z();
                    n83Var.h();
                } else if (iOrdinal == 1) {
                    n83Var.h();
                } else if (iOrdinal == 2) {
                    n83Var.g();
                } else if (iOrdinal == 3) {
                    n83Var.U.beginTransactionNonExclusive();
                } else if (iOrdinal == 4) {
                    SQLiteDatabase sQLiteDatabase = n83Var.U;
                    m74 m74Var = n83.X;
                    if (((Method) m74Var.getValue()) != null) {
                        m74 m74Var2 = n83.W;
                        if (((Method) m74Var2.getValue()) != null) {
                            Method method = (Method) m74Var.getValue();
                            method.getClass();
                            Method method2 = (Method) m74Var2.getValue();
                            method2.getClass();
                            Object objInvoke = method2.invoke(sQLiteDatabase, null);
                            if (objInvoke != null) {
                                method.invoke(objInvoke, 0, null, 0, null);
                            } else {
                                ev2.r("Required value was null.");
                            }
                        } else {
                            n83Var.g();
                        }
                    } else {
                        n83Var.g();
                    }
                } else {
                    ev2.m();
                }
                return false;
        }
    }

    @Override // defpackage.o47, defpackage.s96
    public void reset() {
        switch (this.X) {
            case 0:
                ((n47) this.Y).reset();
                break;
            default:
                super.reset();
                break;
        }
    }

    @Override // defpackage.s96
    public final void s(String str, int i) {
        int i2 = this.X;
        Object obj = this.Y;
        switch (i2) {
            case 0:
                str.getClass();
                ((n47) obj).s(str, i);
                return;
            case 1:
                str.getClass();
                g();
                ((v83) obj).l0(str, i);
                return;
            default:
                str.getClass();
                g();
                dz9.d("column index out of range", 25);
                throw null;
        }
    }

    @Override // defpackage.s96
    public final String t(int i) {
        switch (this.X) {
            case 0:
                return ((n47) this.Y).t(i);
            case 1:
                g();
                dz9.d("no row", 21);
                throw null;
            default:
                g();
                dz9.d("no row", 21);
                throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m47(n83 n83Var, String str, n47 n47Var) {
        super(n83Var, str);
        n83Var.getClass();
        str.getClass();
        this.Y = n47Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m47(n83 n83Var, String str, l47 l47Var) {
        super(n83Var, str);
        n83Var.getClass();
        str.getClass();
        this.Y = l47Var;
    }
}
