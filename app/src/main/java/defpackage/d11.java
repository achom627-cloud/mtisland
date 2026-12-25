package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.Surface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d11 implements s57, ws3, xr6, p96, je0, f77 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ d11(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    @Override // defpackage.xr6
    public boolean a() {
        ns5 ns5Var = (ns5) this.V;
        tx txVar = (tx) this.W;
        if (!ns5Var.q) {
            ns5Var.h();
            long jA = tx.a(ns5Var.o, txVar.a);
            txVar.a = jA;
            ns5Var.q = !ns5Var.g(ns5Var.n, jA + txVar.b);
        }
        return ns5Var.q;
    }

    @Override // defpackage.p96
    public Object apply(Object obj) {
        r96 r96Var = (r96) this.V;
        nx nxVar = (nx) this.W;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        pw pwVar = r96Var.X;
        ArrayList arrayListR = r96Var.r(sQLiteDatabase, nxVar, pwVar.b);
        for (mu5 mu5Var : mu5.values()) {
            if (mu5Var != nxVar.c) {
                int size = pwVar.b - arrayListR.size();
                if (size <= 0) {
                    break;
                }
                ic1 ic1VarA = nx.a();
                ic1VarA.D(nxVar.a);
                if (mu5Var == null) {
                    b66.d("Null priority");
                    return null;
                }
                ic1VarA.X = mu5Var;
                ic1VarA.W = nxVar.b;
                arrayListR.addAll(r96Var.r(sQLiteDatabase, ic1VarA.j(), size));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < arrayListR.size(); i++) {
            sb.append(((bx) arrayListR.get(i)).a);
            if (i < arrayListR.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j), hashSet);
                }
                hashSet.add(new q96(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListR.listIterator();
        while (listIterator.hasNext()) {
            bx bxVar = (bx) listIterator.next();
            long j2 = bxVar.a;
            if (map.containsKey(Long.valueOf(j2))) {
                xo xoVarC = bxVar.c.c();
                for (q96 q96Var : (Set) map.get(Long.valueOf(j2))) {
                    xoVarC.b(q96Var.a, q96Var.b);
                }
                listIterator.set(new bx(j2, bxVar.b, xoVarC.d()));
            }
        }
        return arrayListR;
    }

    @Override // defpackage.s57
    public void b(kx kxVar) {
        qa2 qa2Var = (qa2) this.V;
        fa3 fa3Var = (((t57) this.W).c.a() && kxVar.d) ? fa3.W : fa3.V;
        dc5 dc5Var = qa2Var.a;
        ia3.d((AtomicBoolean) dc5Var.W, true);
        ia3.c((Thread) dc5Var.Y);
        if (((fa3) dc5Var.g0) != fa3Var) {
            dc5Var.g0 = fa3Var;
            dc5Var.u(dc5Var.U);
        }
    }

    @Override // defpackage.f77
    public Object c() {
        int i = this.U;
        Object obj = this.W;
        io7 io7Var = (io7) this.V;
        switch (i) {
            case 8:
                Iterable iterable = (Iterable) obj;
                r96 r96Var = io7Var.c;
                r96Var.getClass();
                if (iterable.iterator().hasNext()) {
                    r96Var.g().compileStatement("DELETE FROM events WHERE _id in ".concat(r96.z(iterable))).execute();
                }
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    io7Var.i.v(((Integer) entry.getValue()).intValue(), wf4.a0, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // defpackage.ws3
    public void d(xs3 xs3Var) {
        int i = this.U;
        Object obj = this.W;
        Object obj2 = this.V;
        switch (i) {
            case 2:
                ((ws3) obj).d((o83) obj2);
                break;
            default:
                ((ws3) obj).d((a16) obj2);
                break;
        }
    }

    @Override // defpackage.je0
    public Object w(ie0 ie0Var) {
        int i = this.U;
        Object obj = this.W;
        Object obj2 = this.V;
        switch (i) {
            case 6:
                ((AtomicReference) obj).set(ie0Var);
                return "SurfaceRequest-surface-recreation(" + ((t57) obj2).hashCode() + ")";
            default:
                nd7 nd7Var = (nd7) obj2;
                Surface surface = (Surface) obj;
                cba.b("TextureViewImpl", "Surface set on Preview.");
                nd7Var.h.a(surface, faa.c(), new o57(2, ie0Var));
                return "provideSurface[request=" + nd7Var.h + " surface=" + surface + "]";
        }
    }
}
