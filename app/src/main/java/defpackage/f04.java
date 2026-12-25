package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository_Impl;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f04 {
    public final MIRepository_Impl a;
    public final gj7 b;
    public final LinkedHashMap c;
    public final ReentrantLock d;
    public final AtomicInteger e;
    public final tj2 f;
    public final e04 g;
    public final Object h;

    public f04(MIRepository_Impl mIRepository_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.a = mIRepository_Impl;
        gj7 gj7Var = new gj7(mIRepository_Impl, linkedHashMap, linkedHashMap2, strArr, mIRepository_Impl.k, new p(1, this, f04.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, 0, 3));
        this.b = gj7Var;
        this.c = new LinkedHashMap();
        this.d = new ReentrantLock();
        this.e = new AtomicInteger(0);
        this.f = new tj2(this);
        this.g = new e04(0, this);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.h = new Object();
        gj7Var.k = new nz2(12, this);
    }
}
