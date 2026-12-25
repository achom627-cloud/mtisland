package defpackage;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rg8 implements ServiceConnection {
    public static final Logger i = Logger.getLogger(rg8.class.getName());
    public final Intent a;
    public final UserHandle b;
    public final int c;
    public final qf8 d;
    public final Executor e;
    public Context f;
    public int g;
    public int h;

    public rg8(Executor executor, Context context, Intent intent, UserHandle userHandle, int i2, qf8 qf8Var) {
        synchronized (this) {
            this.a = intent;
            this.c = i2;
            this.d = qf8Var;
            this.f = context;
            this.e = executor;
            this.b = userHandle;
            this.g = 1;
            this.h = 1;
        }
    }

    public final ServiceInfo a() throws qe8 {
        c89.k("Already unbound!", this.f != null);
        Context contextA = this.f;
        UserHandle userHandle = this.b;
        if (userHandle != null) {
            try {
                contextA = sg8.a(contextA, userHandle);
            } catch (ReflectiveOperationException unused) {
                throw new qe8(pe8.m.e("Cross-user pre-auth".concat(" requires SDK_INT >= R and @SystemApi visibility")));
            }
        }
        PackageManager packageManager = contextA.getPackageManager();
        Intent intent = this.a;
        ResolveInfo resolveInfoResolveService = packageManager.resolveService(intent, 268435456);
        if (resolveInfoResolveService != null) {
            return resolveInfoResolveService.serviceInfo;
        }
        pe8 pe8Var = pe8.l;
        String strValueOf = String.valueOf(intent);
        String strValueOf2 = String.valueOf(userHandle);
        StringBuilder sb = new StringBuilder(strValueOf2.length() + strValueOf.length() + 18 + 10);
        hi0.w(sb, "resolveService(", strValueOf, " / ", strValueOf2);
        sb.append(") was null");
        throw new qe8(pe8Var.e(sb.toString()));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b8 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #2 {all -> 0x0034, blocks: (B:33:0x0057, B:37:0x00b2, B:39:0x00b8, B:40:0x00ba, B:45:0x00cd, B:44:0x00c0, B:16:0x002f, B:32:0x0054, B:51:0x00e1, B:35:0x0089, B:36:0x009e, B:29:0x0047, B:30:0x004d), top: B:53:0x0001, inners: #4 }] */
    public final synchronized void b() throws Throwable {
        rg8 rg8Var;
        pe8 pe8VarE;
        boolean zBindService;
        try {
            try {
                if (this.g == 1) {
                    this.g = 2;
                    Context context = this.f;
                    Intent intent = this.a;
                    int i2 = this.c;
                    UserHandle userHandle = this.b;
                    int i3 = userHandle != null ? 2 : 1;
                    try {
                        int iD = uq1.D(i3);
                        try {
                            if (iD == 0) {
                                rg8Var = this;
                                zBindService = context.bindService(intent, rg8Var, i2);
                            } else if (iD != 1) {
                                if (iD != 2) {
                                    rg8Var = this;
                                } else {
                                    rg8Var = this;
                                    zBindService = ((DevicePolicyManager) context.getSystemService("device_policy")).bindDeviceAdminServiceAsUser((ComponentName) null, intent, rg8Var, i2, userHandle);
                                }
                                pe8 pe8Var = pe8.l;
                                String strA = kq5.a(i3);
                                String strValueOf = String.valueOf(intent);
                                StringBuilder sb = new StringBuilder(strA.length() + 1 + strValueOf.length() + 16);
                                sb.append(strA);
                                sb.append('(');
                                sb.append(strValueOf);
                                sb.append(") returned false");
                                pe8VarE = pe8Var.e(sb.toString());
                                if (!pe8VarE.f()) {
                                    try {
                                        rg8Var.f.unbindService(rg8Var);
                                    } catch (RuntimeException e) {
                                        i.logp(Level.FINE, "io.grpc.binder.internal.ServiceBinding", "handleBindServiceFailure", "Could not clean up after bindService() failure.", (Throwable) e);
                                    }
                                    rg8Var.g = 4;
                                    rg8Var.e.execute(new ju8(8, rg8Var, pe8VarE));
                                    return;
                                }
                            } else {
                                rg8Var = this;
                                zBindService = context.bindServiceAsUser(intent, rg8Var, i2, userHandle);
                            }
                            if (zBindService) {
                                pe8VarE = pe8.e;
                            } else {
                                pe8 pe8Var2 = pe8.l;
                                String strA2 = kq5.a(i3);
                                String strValueOf2 = String.valueOf(intent);
                                StringBuilder sb2 = new StringBuilder(strA2.length() + 1 + strValueOf2.length() + 16);
                                sb2.append(strA2);
                                sb2.append('(');
                                sb2.append(strValueOf2);
                                sb2.append(") returned false");
                                pe8VarE = pe8Var2.e(sb2.toString());
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            pe8VarE = pe8.i.d(e).e("SecurityException from ".concat(kq5.a(i3)));
                        } catch (RuntimeException e3) {
                            e = e3;
                            pe8VarE = pe8.m.d(e).e("RuntimeException from ".concat(kq5.a(i3)));
                        }
                    } catch (SecurityException e4) {
                        e = e4;
                        rg8Var = this;
                    } catch (RuntimeException e5) {
                        e = e5;
                        rg8Var = this;
                    }
                    if (!pe8VarE.f()) {
                        rg8Var.f.unbindService(rg8Var);
                        rg8Var.g = 4;
                        rg8Var.e.execute(new ju8(8, rg8Var, pe8VarE));
                        return;
                    }
                } else {
                    rg8Var = this;
                }
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            rg8Var = this;
            Throwable th4 = th;
            throw th4;
        }
    }

    public final void c(pe8 pe8Var) {
        Context context;
        synchronized (this) {
            int i2 = this.g;
            context = (i2 == 2 || i2 == 3) ? this.f : null;
            this.g = 4;
        }
        this.e.execute(new ca3(8, this, pe8Var));
        if (context != null) {
            context.unbindService(this);
        }
    }

    public final void d(pe8 pe8Var) {
        Logger logger = i;
        Level level = Level.FINEST;
        logger.logp(level, "io.grpc.binder.internal.ServiceBinding", "notifyUnbound", "notify unbound ", pe8Var);
        this.f = null;
        if (this.h != 4) {
            this.h = 4;
            logger.logp(level, "io.grpc.binder.internal.ServiceBinding", "notifyUnbound", "notify unbound - notifying");
            qf8 qf8Var = this.d;
            synchronized (qf8Var) {
                qf8Var.f(pe8Var, true);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        pe8 pe8Var = pe8.n;
        String className = componentName.getClassName();
        String packageName = componentName.getPackageName();
        StringBuilder sb = new StringBuilder(String.valueOf(className).length() + 55 + String.valueOf(packageName).length() + 70);
        hi0.w(sb, "Remote Service component ", className, " was disabled, or its package ", packageName);
        sb.append(" was disabled, force-stopped, replaced or uninstalled (onBindingDied).");
        c(pe8Var.e(sb.toString()));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        pe8 pe8Var = pe8.l;
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(componentName);
        c(pe8Var.e(hi0.m(new StringBuilder(strValueOf.length() + 65 + strValueOf2.length()), "Remote Service returned null from onBind() for ", strValueOf, " (onNullBinding): ", strValueOf2)));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean z;
        synchronized (this) {
            try {
                if (this.g == 2) {
                    this.g = 3;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z && this.h == 1) {
            this.h = 3;
            i.logp(Level.FINEST, "io.grpc.binder.internal.ServiceBinding", "notifyBound", "notify bound - notifying");
            qf8 qf8Var = this.d;
            synchronized (qf8Var) {
                Executor executor = qf8Var.s;
                qf8 qf8Var2 = qf8Var.C.U;
                kg8 kg8Var = ng8.a;
                ng8 jg8Var = iBinder instanceof Binder ? new jg8(iBinder, executor) : new lg8(iBinder);
                qf8Var2.getClass();
                try {
                    pg8 pg8VarG = pg8.g();
                    try {
                        pg8VarG.h().writeInt(1);
                        pg8VarG.h().writeStrongBinder(qf8Var2.d);
                        jg8Var.a(1, pg8VarG);
                        pg8VarG.close();
                    } catch (Throwable th2) {
                        try {
                            pg8VarG.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (RemoteException e) {
                    qf8Var2.f(tf8.j(e), true);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        c(pe8.n.e("Server process crashed, exited or was killed (onServiceDisconnected): ".concat(String.valueOf(componentName))));
    }
}
