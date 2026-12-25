package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c86 {
    public lc0 a;
    public xq1 b;
    public Executor c;
    public ho d;
    public kz2 e;
    public f04 f;
    public boolean h;
    public final ic1 g = new ic1(new pc(0, this, c86.class, "onClosed", "onClosed()V", 0, 0, 4));
    public final ThreadLocal i = new ThreadLocal();
    public final LinkedHashMap j = new LinkedHashMap();
    public boolean k = true;

    public List a(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(xl4.d(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(a7a.b((pb1) entry.getKey()), entry.getValue());
        }
        return kr2.U;
    }

    public abstract f04 b();

    public fq2 c() {
        throw new q45(0);
    }

    public final f04 d() {
        f04 f04Var = this.f;
        if (f04Var != null) {
            return f04Var;
        }
        oz3.i("internalTracker");
        throw null;
    }

    public final i47 e() {
        kz2 kz2Var = this.e;
        if (kz2Var == null) {
            oz3.i("connectionManager");
            throw null;
        }
        i47 i47Var = (i47) kz2Var.h;
        if (i47Var != null) {
            return i47Var;
        }
        ev2.r("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public Set f() {
        return df1.r0(new ArrayList(ye1.r(qr2.U, 10)));
    }

    public LinkedHashMap g() {
        int iD = xl4.d(ye1.r(qr2.U, 10));
        if (iD < 16) {
            iD = 16;
        }
        return new LinkedHashMap(iD);
    }

    public final boolean h() {
        kz2 kz2Var = this.e;
        if (kz2Var != null) {
            return ((i47) kz2Var.h) != null;
        }
        oz3.i("connectionManager");
        throw null;
    }

    public final boolean i() {
        return j() && e().p0().M();
    }

    public final boolean j() {
        kz2 kz2Var = this.e;
        if (kz2Var == null) {
            oz3.i("connectionManager");
            throw null;
        }
        n83 n83Var = (n83) kz2Var.i;
        if (n83Var != null) {
            return n83Var.isOpen();
        }
        return false;
    }

    public final Object k(boolean z, n93 n93Var, sp1 sp1Var) {
        ly9.G(this);
        kz2 kz2Var = this.e;
        if (kz2Var != null) {
            return ((jm1) kz2Var.g).H(z, n93Var, sp1Var);
        }
        oz3.i("connectionManager");
        throw null;
    }
}
