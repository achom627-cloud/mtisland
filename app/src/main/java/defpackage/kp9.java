package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kp9 implements ServiceConnection {
    public final HashMap a = new HashMap();
    public int b = 2;
    public boolean c;
    public IBinder d;
    public final bn9 e;
    public ComponentName f;
    public final /* synthetic */ au9 g;

    public kp9(au9 au9Var, bn9 bn9Var) {
        this.g = au9Var;
        this.e = bn9Var;
    }

    public final nm1 a(String str, Executor executor) {
        try {
            Intent intentA = f98.a(this.g.b, this.e);
            this.b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            StrictMode.setVmPolicy(qq8.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            try {
                au9 au9Var = this.g;
                cn2 cn2Var = au9Var.d;
                Context context = au9Var.b;
                bn9 bn9Var = this.e;
                boolean zY = cn2Var.y(context, str, intentA, this, executor);
                this.c = zY;
                if (zY) {
                    au9Var.c.sendMessageDelayed(au9Var.c.obtainMessage(1, bn9Var), au9Var.f);
                    return nm1.Z;
                }
                this.b = 2;
                try {
                    au9Var.d.x(au9Var.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new nm1(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (p78 e) {
            return e.U;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        au9 au9Var = this.g;
        synchronized (au9Var.a) {
            try {
                au9Var.c.removeMessages(1, this.e);
                this.d = iBinder;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        au9 au9Var = this.g;
        synchronized (au9Var.a) {
            try {
                au9Var.c.removeMessages(1, this.e);
                this.d = null;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
