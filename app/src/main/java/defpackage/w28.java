package defpackage;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w28 implements df3, ef3 {
    public final sm e;
    public final dn f;
    public final e26 g;
    public final int j;
    public final g38 k;
    public boolean l;
    public final /* synthetic */ ff3 p;
    public final LinkedList d = new LinkedList();
    public final HashSet h = new HashSet();
    public final HashMap i = new HashMap();
    public final ArrayList m = new ArrayList();
    public nm1 n = null;
    public int o = 0;

    public w28(ff3 ff3Var, v38 v38Var) {
        this.p = ff3Var;
        Looper looper = ff3Var.m.getLooper();
        ic1 ic1VarB = v38Var.b();
        xo xoVar = new xo((String) ic1VarB.W, (String) ic1VarB.X, (at) ic1VarB.V);
        r28 r28Var = (r28) v38Var.c.V;
        ni9.e(r28Var);
        sm smVarA = r28Var.a(v38Var.a, looper, xoVar, v38Var.d, this, this);
        String str = v38Var.b;
        if (str != null && (smVarA instanceof a)) {
            ((a) smVarA).r = str;
        }
        if (str != null && (smVarA instanceof h45)) {
            kq5.z(smVarA);
            throw null;
        }
        this.e = smVarA;
        this.f = v38Var.e;
        this.g = new e26(26);
        this.j = v38Var.f;
        if (!smVarA.j()) {
            this.k = null;
            return;
        }
        Context context = ff3Var.e;
        z38 z38Var = ff3Var.m;
        ic1 ic1VarB2 = v38Var.b();
        this.k = new g38(context, z38Var, new xo((String) ic1VarB2.W, (String) ic1VarB2.X, (at) ic1VarB2.V));
    }

    @Override // defpackage.df3
    public final void a(int i) {
        Looper looperMyLooper = Looper.myLooper();
        z38 z38Var = this.p.m;
        if (looperMyLooper == z38Var.getLooper()) {
            i(i);
        } else {
            z38Var.post(new me0(this, i, 2));
        }
    }

    @Override // defpackage.ef3
    public final void b(nm1 nm1Var) {
        o(nm1Var, null);
    }

    public final void c(nm1 nm1Var) {
        HashSet hashSet = this.h;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else if (it.next() != null) {
            e83.s();
        } else {
            if (u69.c(nm1Var, nm1.Z)) {
                this.e.f();
            }
            throw null;
        }
    }

    @Override // defpackage.df3
    public final void d() {
        Looper looperMyLooper = Looper.myLooper();
        z38 z38Var = this.p.m;
        if (looperMyLooper == z38Var.getLooper()) {
            h();
        } else {
            z38Var.post(new rc(15, this));
        }
    }

    public final void e(Status status) {
        ni9.b(this.p.m);
        f(status, null, false);
    }

    public final void f(Status status, Exception exc, boolean z) {
        ni9.b(this.p.m);
        if ((status == null) == (exc == null)) {
            ev2.o("Status XOR exception should be null");
            return;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            b38 b38Var = (b38) it.next();
            if (!z || b38Var.a == 2) {
                if (status != null) {
                    b38Var.c(status);
                } else {
                    b38Var.d(exc);
                }
                it.remove();
            }
        }
    }

    public final void g() {
        LinkedList linkedList = this.d;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            b38 b38Var = (b38) arrayList.get(i);
            if (!this.e.isConnected()) {
                return;
            }
            if (k(b38Var)) {
                linkedList.remove(b38Var);
            }
        }
    }

    public final void h() {
        ff3 ff3Var = this.p;
        ni9.b(ff3Var.m);
        this.n = null;
        c(nm1.Z);
        z38 z38Var = ff3Var.m;
        if (this.l) {
            dn dnVar = this.f;
            z38Var.removeMessages(11, dnVar);
            z38Var.removeMessages(9, dnVar);
            this.l = false;
        }
        Iterator it = this.i.values().iterator();
        if (it.hasNext()) {
            throw null;
        }
        g();
        j();
    }

    public final void i(int i) {
        ff3 ff3Var = this.p;
        z38 z38Var = ff3Var.m;
        ni9.b(ff3Var.m);
        this.n = null;
        this.l = true;
        String strI = this.e.i();
        e26 e26Var = this.g;
        e26Var.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strI != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strI);
        }
        e26Var.y(true, new Status(20, sb.toString(), null, null));
        dn dnVar = this.f;
        z38Var.sendMessageDelayed(Message.obtain(z38Var, 9, dnVar), 5000L);
        z38Var.sendMessageDelayed(Message.obtain(z38Var, 11, dnVar), 120000L);
        ((SparseIntArray) ff3Var.g.V).clear();
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((f38) it.next()).getClass();
        }
    }

    public final void j() {
        ff3 ff3Var = this.p;
        z38 z38Var = ff3Var.m;
        dn dnVar = this.f;
        z38Var.removeMessages(12, dnVar);
        z38Var.sendMessageDelayed(z38Var.obtainMessage(12, dnVar), ff3Var.a);
    }

    public final boolean k(b38 b38Var) {
        my2 my2Var;
        if (b38Var == null) {
            e26 e26Var = this.g;
            sm smVar = this.e;
            b38Var.f(e26Var, smVar.j());
            try {
                b38Var.e(this);
                return true;
            } catch (DeadObjectException unused) {
                a(1);
                smVar.b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        my2[] my2VarArrB = b38Var.b(this);
        if (my2VarArrB == null || my2VarArrB.length == 0) {
            my2Var = null;
            break;
        }
        my2[] my2VarArrE = this.e.e();
        if (my2VarArrE == null) {
            my2VarArrE = new my2[0];
        }
        ys ysVar = new ys(my2VarArrE.length);
        for (my2 my2Var2 : my2VarArrE) {
            ysVar.put(my2Var2.U, Long.valueOf(my2Var2.a()));
        }
        int length = my2VarArrB.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                my2Var = null;
                break;
            }
            my2Var = my2VarArrB[i];
            Long l = (Long) ysVar.get(my2Var.U);
            if (l == null || l.longValue() < my2Var.a()) {
                break;
            }
            i++;
        }
        if (my2Var == null) {
            e26 e26Var2 = this.g;
            sm smVar2 = this.e;
            b38Var.f(e26Var2, smVar2.j());
            try {
                b38Var.e(this);
                return true;
            } catch (DeadObjectException unused2) {
                a(1);
                smVar2.b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Log.w("GoogleApiManager", this.e.getClass().getName() + " could not execute call because it requires feature (" + my2Var.U + ", " + my2Var.a() + ").");
        if (!this.p.n || !b38Var.a(this)) {
            b38Var.d(new s35(my2Var));
            return true;
        }
        x28 x28Var = new x28(this.f, my2Var);
        int iIndexOf = this.m.indexOf(x28Var);
        ArrayList arrayList = this.m;
        if (iIndexOf >= 0) {
            x28 x28Var2 = (x28) arrayList.get(iIndexOf);
            this.p.m.removeMessages(15, x28Var2);
            z38 z38Var = this.p.m;
            z38Var.sendMessageDelayed(Message.obtain(z38Var, 15, x28Var2), 5000L);
        } else {
            arrayList.add(x28Var);
            z38 z38Var2 = this.p.m;
            z38Var2.sendMessageDelayed(Message.obtain(z38Var2, 15, x28Var), 5000L);
            z38 z38Var3 = this.p.m;
            z38Var3.sendMessageDelayed(Message.obtain(z38Var3, 16, x28Var), 120000L);
            nm1 nm1Var = new nm1(2, null, null);
            if (!l(nm1Var)) {
                this.p.b(nm1Var, this.j);
            }
        }
        return false;
    }

    public final boolean l(nm1 nm1Var) {
        synchronized (ff3.q) {
        }
        return false;
    }

    public final void m() {
        ff3 ff3Var = this.p;
        ni9.b(ff3Var.m);
        sm smVar = this.e;
        if (smVar.isConnected() || smVar.d()) {
            return;
        }
        try {
            e26 e26Var = ff3Var.g;
            Context context = ff3Var.e;
            SparseIntArray sparseIntArray = (SparseIntArray) e26Var.V;
            ni9.e(context);
            int iC = smVar.c();
            int iC2 = ((SparseIntArray) e26Var.V).get(iC, -1);
            if (iC2 == -1) {
                iC2 = 0;
                int i = 0;
                while (true) {
                    if (i >= sparseIntArray.size()) {
                        iC2 = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i);
                    if (iKeyAt > iC && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (iC2 == -1) {
                    iC2 = ((bf3) e26Var.W).c(context, iC);
                }
                sparseIntArray.put(iC, iC2);
            }
            if (iC2 != 0) {
                nm1 nm1Var = new nm1(iC2, null, null);
                Log.w("GoogleApiManager", "The service for " + smVar.getClass().getName() + " is not available: " + nm1Var.toString());
                o(nm1Var, null);
                return;
            }
            ng5 ng5Var = new ng5(ff3Var, smVar, this.f);
            if (smVar.j()) {
                g38 g38Var = this.k;
                ni9.e(g38Var);
                Handler handler = g38Var.f;
                xo xoVar = g38Var.i;
                ps6 ps6Var = g38Var.j;
                if (ps6Var != null) {
                    ps6Var.m();
                }
                xoVar.f = Integer.valueOf(System.identityHashCode(g38Var));
                g38Var.j = (ps6) g38Var.g.a(g38Var.e, handler.getLooper(), xoVar, (qs6) xoVar.e, g38Var, g38Var);
                g38Var.k = ng5Var;
                Set set = g38Var.h;
                if (set == null || set.isEmpty()) {
                    handler.post(new rc(17, g38Var));
                } else {
                    ps6 ps6Var2 = g38Var.j;
                    ps6Var2.getClass();
                    ps6Var2.g(new i86(ps6Var2));
                }
            }
            try {
                smVar.g(ng5Var);
            } catch (SecurityException e) {
                o(new nm1(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            o(new nm1(10, null, null), e2);
        }
    }

    public final void n(b38 b38Var) {
        ni9.b(this.p.m);
        boolean zIsConnected = this.e.isConnected();
        LinkedList linkedList = this.d;
        if (zIsConnected) {
            if (k(b38Var)) {
                j();
                return;
            } else {
                linkedList.add(b38Var);
                return;
            }
        }
        linkedList.add(b38Var);
        nm1 nm1Var = this.n;
        if (nm1Var == null || nm1Var.V == 0 || nm1Var.W == null) {
            m();
        } else {
            o(nm1Var, null);
        }
    }

    public final void o(nm1 nm1Var, RuntimeException runtimeException) {
        ps6 ps6Var;
        ni9.b(this.p.m);
        g38 g38Var = this.k;
        if (g38Var != null && (ps6Var = g38Var.j) != null) {
            ps6Var.m();
        }
        ni9.b(this.p.m);
        this.n = null;
        ((SparseIntArray) this.p.g.V).clear();
        c(nm1Var);
        if ((this.e instanceof w38) && nm1Var.V != 24) {
            ff3 ff3Var = this.p;
            ff3Var.b = true;
            z38 z38Var = ff3Var.m;
            z38Var.sendMessageDelayed(z38Var.obtainMessage(19), 300000L);
        }
        if (nm1Var.V == 4) {
            e(ff3.p);
            return;
        }
        if (this.d.isEmpty()) {
            this.n = nm1Var;
            return;
        }
        ff3 ff3Var2 = this.p;
        if (runtimeException != null) {
            ni9.b(ff3Var2.m);
            f(null, runtimeException, false);
            return;
        }
        boolean z = ff3Var2.n;
        dn dnVar = this.f;
        if (!z) {
            e(ff3.c(dnVar, nm1Var));
            return;
        }
        f(ff3.c(dnVar, nm1Var), null, true);
        if (this.d.isEmpty() || l(nm1Var) || this.p.b(nm1Var, this.j)) {
            return;
        }
        if (nm1Var.V == 18) {
            this.l = true;
        }
        if (!this.l) {
            e(ff3.c(this.f, nm1Var));
            return;
        }
        ff3 ff3Var3 = this.p;
        dn dnVar2 = this.f;
        z38 z38Var2 = ff3Var3.m;
        z38Var2.sendMessageDelayed(Message.obtain(z38Var2, 9, dnVar2), 5000L);
    }

    public final void p(nm1 nm1Var) {
        ni9.b(this.p.m);
        sm smVar = this.e;
        smVar.b("onSignInFailed for " + smVar.getClass().getName() + " with " + String.valueOf(nm1Var));
        o(nm1Var, null);
    }

    public final void q() {
        ni9.b(this.p.m);
        Status status = ff3.o;
        e(status);
        this.g.y(false, status);
        for (ne4 ne4Var : (ne4[]) this.i.keySet().toArray(new ne4[0])) {
            n(new q38(null, new p87()));
        }
        c(new nm1(4, null, null));
        sm smVar = this.e;
        if (smVar.isConnected()) {
            smVar.h(new zw7(2, this));
        }
    }
}
