package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import java.util.IdentityHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eg8 extends ce8 {
    public static final fa8 n;
    public final Intent b;
    public final UserHandle c;
    public final Context d;
    public final Executor e;
    public final c29 f;
    public final we8 g;
    public final hn8 h;
    public so i;
    public boolean j;
    public boolean k;
    public fn8 l;
    public o29 m;

    static {
        fa8 fa8Var = fa8.b;
        Boolean bool = Boolean.TRUE;
        IdentityHashMap identityHashMap = new IdentityHashMap(fa8Var.a.size() + 1);
        identityHashMap.putAll(fa8Var.a);
        identityHashMap.put(ox9.c, bool);
        n = new fa8(identityHashMap, 0);
    }

    public eg8(Intent intent, g84 g84Var) {
        this.b = intent;
        IdentityHashMap identityHashMap = (IdentityHashMap) g84Var.k;
        UserHandle userHandle = (UserHandle) (identityHashMap != null ? identityHashMap.get(ox9.b) : null);
        this.c = userHandle;
        IdentityHashMap identityHashMap2 = (IdentityHashMap) g84Var.k;
        Context context = (Context) (identityHashMap2 != null ? identityHashMap2.get(ox9.a) : null);
        c89.n(context, "SOURCE_ANDROID_CONTEXT");
        Context applicationContext = context.getApplicationContext();
        if (userHandle != null) {
            try {
                applicationContext = sg8.a(applicationContext, userHandle);
            } catch (ReflectiveOperationException unused) {
                ev2.o("TARGET_ANDROID_USER NameResolver.Arg requires SDK_INT >= R and @SystemApi visibility");
                throw null;
            }
        }
        this.d = applicationContext;
        Executor executor = (Executor) g84Var.h;
        c89.n(executor, "NameResolver.Args.getOffloadExecutor()");
        this.e = executor;
        this.f = new c29(executor);
        this.g = (we8) g84Var.d;
        this.h = (hn8) g84Var.e;
    }

    @Override // defpackage.ce8
    public final String a() {
        return "localhost";
    }

    @Override // defpackage.ce8
    public final void b(yd8 yd8Var) {
        c89.k("Already started!", this.l == null);
        c89.k("Resolver is shutdown", !this.j);
        this.l = (fn8) yd8Var;
        this.f.execute(new ag8(this, 2));
        e();
    }

    @Override // defpackage.ce8
    public final void c() {
        this.g.c();
        if (this.j) {
            return;
        }
        this.j = true;
        this.f.execute(new ag8(this, 1));
    }

    @Override // defpackage.ce8
    public final void d() {
        c89.k("Not started!", this.l != null);
        e();
    }

    public final void e() {
        we8 we8Var = this.g;
        we8Var.c();
        if (this.j) {
            return;
        }
        if (this.m != null) {
            this.k = true;
            return;
        }
        gi3 gi3Var = new gi3(2, this);
        c29 c29Var = this.f;
        o29 o29Var = new o29();
        o29Var.b0 = new k29(o29Var, gi3Var);
        c29Var.execute(o29Var);
        this.m = o29Var;
        o29Var.a(new ag8(this, 0), we8Var);
    }
}
