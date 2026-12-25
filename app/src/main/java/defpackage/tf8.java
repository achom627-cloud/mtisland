package defpackage;

import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tf8 implements IBinder.DeathRecipient {
    public static final Logger o = Logger.getLogger(tf8.class.getName());
    public static final nn1 p = new nn1("internal:remote-uid", 4);
    public static final nn1 q = new nn1("internal:inbound-parcelable-policy", 4);
    public final hl8 a;
    public final ScheduledExecutorService b;
    public final ic8 c;
    public final hg8 d;
    public final ConcurrentHashMap e;
    public fa8 h;
    public pe8 i;
    public mg8 j;
    public final wf8 k;
    public long l;
    public long m;
    public final LinkedHashSet f = new LinkedHashSet();
    public final ArrayList g = new ArrayList();
    public int n = 1;

    public tf8(th7 th7Var, fa8 fa8Var, ic8 ic8Var) {
        this.a = th7Var;
        this.h = fa8Var;
        this.c = ic8Var;
        this.b = (ScheduledExecutorService) th7Var.zza();
        th7 th7Var2 = new th7(11, this);
        hg8 hg8Var = new hg8();
        hg8Var.d = th7Var2;
        this.d = hg8Var;
        this.e = new ConcurrentHashMap();
        this.k = new wf8();
    }

    public static pe8 j(RemoteException remoteException) {
        return ((remoteException instanceof DeadObjectException) || (remoteException instanceof TransactionTooLargeException)) ? pe8.n.d(remoteException) : pe8.m.d(remoteException);
    }

    public final ic8 a() {
        return this.c;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final synchronized void binderDied() {
        f(pe8.n.e("Peer process crashed, exited or was killed (binderDied)"), true);
    }

    public final synchronized fa8 d() {
        return this.h;
    }

    public final void f(pe8 pe8Var, boolean z) {
        if (!m()) {
            this.i = pe8Var;
            i(4);
            ((qf8) this).z.e(pe8Var, 6);
        }
        if (h(5)) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.e;
        if (z || concurrentHashMap.isEmpty()) {
            this.d.d = null;
            i(5);
            mg8 mg8Var = this.j;
            if (mg8Var != null) {
                try {
                    mg8Var.b.unlinkToDeath(this, 0);
                } catch (NoSuchElementException unused) {
                }
                try {
                    pg8 pg8VarG = pg8.g();
                    try {
                        pg8VarG.h().writeInt(0);
                        this.j.a(2, pg8VarG);
                        pg8VarG.close();
                    } catch (Throwable th) {
                        try {
                            pg8VarG.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (RemoteException unused2) {
                }
            }
            ArrayList arrayList = new ArrayList(concurrentHashMap.values());
            concurrentHashMap.clear();
            ArrayList arrayList2 = this.g;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            this.b.execute(new s51((Object) this, (Object) arrayList, (Object) pe8Var, (Serializable) arrayList3, 2));
        }
    }

    public final void g(int i, pg8 pg8Var) throws qe8 {
        int iDataSize = pg8Var.h().dataSize();
        try {
            this.j.a(i, pg8Var);
            wf8 wf8Var = this.k;
            long j = iDataSize;
            synchronized (wf8Var) {
                long j2 = wf8Var.a + j;
                wf8Var.a = j2;
                if (j2 - wf8Var.b < 131072 || wf8Var.c) {
                    return;
                }
                wf8Var.c = true;
                o.logp(Level.FINE, "io.grpc.binder.internal.BinderTransport", "sendTransaction", "transmit window now full ".concat(toString()));
            }
        } catch (RemoteException e) {
            throw new qe8(j(e));
        }
    }

    public final boolean h(int i) {
        return this.n == i;
    }

    public final void i(int i) {
        int i2 = this.n;
        int i3 = i - 1;
        if (i3 == 1) {
            c89.j(i2 == 1);
        } else if (i3 == 2) {
            c89.j(i2 == 1 || i2 == 2);
        } else if (i3 != 3) {
            c89.j(i2 == 4);
        } else {
            c89.j(i2 == 1 || i2 == 2 || i2 == 3);
        }
        this.n = i;
    }

    public abstract void k(Parcel parcel);

    public final boolean l() {
        return !this.k.c;
    }

    public final boolean m() {
        return h(4) || h(5);
    }
}
