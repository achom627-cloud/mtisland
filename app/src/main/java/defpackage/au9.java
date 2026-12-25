package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class au9 {
    public static final Object g = new Object();
    public static au9 h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile z38 c;
    public final cn2 d;
    public final long e;
    public final long f;

    public au9(Context context, Looper looper) {
        vr9 vr9Var = new vr9(this);
        this.b = context.getApplicationContext();
        z38 z38Var = new z38(looper, vr9Var);
        Looper.getMainLooper();
        this.c = z38Var;
        if (cn2.X == null) {
            synchronized (cn2.W) {
                try {
                    if (cn2.X == null) {
                        cn2.X = new cn2();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        cn2 cn2Var = cn2.X;
        ni9.e(cn2Var);
        this.d = cn2Var;
        this.e = 5000L;
        this.f = 300000L;
    }

    public final nm1 a(bn9 bn9Var, yv8 yv8Var, String str) {
        nm1 nm1VarA;
        HashMap map = this.a;
        synchronized (map) {
            try {
                kp9 kp9Var = (kp9) map.get(bn9Var);
                if (kp9Var == null) {
                    kp9Var = new kp9(this, bn9Var);
                    kp9Var.a.put(yv8Var, yv8Var);
                    nm1VarA = kp9Var.a(str, null);
                    map.put(bn9Var, kp9Var);
                } else {
                    this.c.removeMessages(0, bn9Var);
                    if (kp9Var.a.containsKey(yv8Var)) {
                        String string = bn9Var.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    kp9Var.a.put(yv8Var, yv8Var);
                    int i2 = kp9Var.b;
                    if (i2 == 1) {
                        yv8Var.onServiceConnected(kp9Var.f, kp9Var.d);
                    } else if (i2 == 2) {
                        nm1VarA = kp9Var.a(str, null);
                    }
                    nm1VarA = null;
                }
                if (kp9Var.c) {
                    return nm1.Z;
                }
                if (nm1VarA == null) {
                    nm1VarA = new nm1(-1, null, null);
                }
                return nm1VarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(String str, ServiceConnection serviceConnection, boolean z) {
        bn9 bn9Var = new bn9(str, z);
        ni9.f(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.a;
        synchronized (map) {
            try {
                kp9 kp9Var = (kp9) map.get(bn9Var);
                if (kp9Var == null) {
                    String string = bn9Var.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!kp9Var.a.containsKey(serviceConnection)) {
                    String string2 = bn9Var.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                kp9Var.a.remove(serviceConnection);
                if (kp9Var.a.isEmpty()) {
                    this.c.sendMessageDelayed(this.c.obtainMessage(0, bn9Var), this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
