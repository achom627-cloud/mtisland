package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import java.io.IOException;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b66 implements pg2, p96 {
    public static final /* synthetic */ int V = 0;
    public final /* synthetic */ int U;

    public static /* synthetic */ void b() {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void c(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void d(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void e(String str, float f, Object obj, float f2, Object obj2) {
        throw new IllegalArgumentException(str + f + obj + f2 + obj2);
    }

    public static /* synthetic */ void f(String str, int i) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void g(String str, Object obj, Object obj2) {
        throw new ii1(str + obj + obj2);
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void i(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void j() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void k(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void l(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void n() throws k78 {
        throw new k78();
    }

    public static /* synthetic */ void o(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void p(String str) throws l78 {
        throw new l78(str);
    }

    public static /* synthetic */ void q(String str) throws d49 {
        throw new d49(str);
    }

    @Override // defpackage.p96
    public Object apply(Object obj) {
        Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (cursorRawQuery.moveToNext()) {
                ic1 ic1VarA = nx.a();
                ic1VarA.D(cursorRawQuery.getString(1));
                ic1VarA.X = nu5.b(cursorRawQuery.getInt(2));
                String string = cursorRawQuery.getString(3);
                ic1VarA.W = string == null ? null : Base64.decode(string, 0);
                arrayList.add(ic1VarA.j());
            }
            return arrayList;
        } finally {
            cursorRawQuery.close();
        }
    }

    public /* synthetic */ b66(int i) {
        this.U = i;
    }

    @Override // defpackage.pg2
    public double a(double d) {
        return d;
    }
}
