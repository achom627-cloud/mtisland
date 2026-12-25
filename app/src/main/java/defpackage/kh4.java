package defpackage;

import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kh4 extends o87 {
    public final cg2 e;
    public final bg2 f;
    public final AtomicReference g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh4(t87 t87Var, cg2 cg2Var, bg2 bg2Var) {
        super(kq5.q(new StringBuilder(), bg2Var.a, " dns"), false);
        t87Var.getClass();
        this.e = cg2Var;
        this.f = bg2Var;
        this.g = new AtomicReference(hh4.b);
    }

    @Override // defpackage.o87
    public final long a() {
        Object obj;
        hh4 hh4Var = hh4.a;
        AtomicReference atomicReference = this.g;
        try {
            this.e.a(this.f.a);
            atomicReference.getClass();
            loop0: while (true) {
                obj = atomicReference.get();
                jh4 jh4Var = (jh4) obj;
                jh4Var.getClass();
                if (!(jh4Var instanceof ih4)) {
                    break;
                }
                do {
                    if (atomicReference.compareAndSet(obj, hh4Var)) {
                        break loop0;
                    }
                } while (atomicReference.get() == obj);
            }
            return -1L;
        } catch (UnknownHostException unused) {
            atomicReference.getClass();
            while (true) {
                Object obj2 = atomicReference.get();
                jh4 jh4Var2 = (jh4) obj2;
                jh4Var2.getClass();
                if (!(jh4Var2 instanceof ih4)) {
                    return -1L;
                }
                while (!atomicReference.compareAndSet(obj2, hh4Var)) {
                    if (atomicReference.get() != obj2) {
                    }
                }
                return -1L;
            }
        }
    }
}
