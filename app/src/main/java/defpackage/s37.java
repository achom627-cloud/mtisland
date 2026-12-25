package defpackage;

import java.lang.reflect.Method;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s37 implements eg4 {
    public final String U;
    public volatile eg4 V;
    public Boolean W;
    public Method X;
    public mv2 Y;
    public final Queue Z;
    public final boolean a0;

    public s37(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z) {
        this.U = str;
        this.Z = linkedBlockingQueue;
        this.a0 = z;
    }

    @Override // defpackage.eg4
    public final boolean a() {
        return k().a();
    }

    @Override // defpackage.eg4
    public final boolean b() {
        return k().b();
    }

    @Override // defpackage.eg4
    public final void c(String str, Throwable th) {
        k().c(str, th);
    }

    @Override // defpackage.eg4
    public final void d(String str, Throwable th) {
        k().d(str, th);
    }

    @Override // defpackage.eg4
    public final void e(String str) {
        k().e(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && s37.class == obj.getClass() && this.U.equals(((s37) obj).U);
    }

    @Override // defpackage.eg4
    public final void f(String str) {
        k().f(str);
    }

    @Override // defpackage.eg4
    public final boolean g() {
        return k().g();
    }

    @Override // defpackage.eg4
    public final boolean h(int i) {
        return k().h(i);
    }

    public final int hashCode() {
        return this.U.hashCode();
    }

    @Override // defpackage.eg4
    public final boolean i() {
        return k().i();
    }

    @Override // defpackage.eg4
    public final boolean j() {
        return k().j();
    }

    public final eg4 k() {
        if (this.V != null) {
            return this.V;
        }
        if (this.a0) {
            return nz4.U;
        }
        if (this.Y == null) {
            Queue queue = this.Z;
            mv2 mv2Var = new mv2();
            mv2Var.U = this;
            mv2Var.V = queue;
            this.Y = mv2Var;
        }
        return this.Y;
    }

    public final boolean l() {
        Boolean bool = this.W;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.X = this.V.getClass().getMethod("log", u37.class);
            this.W = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.W = Boolean.FALSE;
        }
        return this.W.booleanValue();
    }
}
