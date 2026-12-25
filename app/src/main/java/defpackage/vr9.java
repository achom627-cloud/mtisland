package defpackage;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vr9 implements Handler.Callback {
    public final /* synthetic */ au9 a;

    public /* synthetic */ vr9(au9 au9Var) {
        this.a = au9Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            au9 au9Var = this.a;
            synchronized (au9Var.a) {
                try {
                    bn9 bn9Var = (bn9) message.obj;
                    kp9 kp9Var = (kp9) au9Var.a.get(bn9Var);
                    if (kp9Var != null && kp9Var.a.isEmpty()) {
                        if (kp9Var.c) {
                            bn9 bn9Var2 = kp9Var.e;
                            au9 au9Var2 = kp9Var.g;
                            au9Var2.c.removeMessages(1, bn9Var2);
                            au9Var2.d.x(au9Var2.b, kp9Var);
                            kp9Var.c = false;
                            kp9Var.b = 2;
                        }
                        au9Var.a.remove(bn9Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        au9 au9Var3 = this.a;
        synchronized (au9Var3.a) {
            try {
                bn9 bn9Var3 = (bn9) message.obj;
                kp9 kp9Var2 = (kp9) au9Var3.a.get(bn9Var3);
                if (kp9Var2 != null && kp9Var2.b == 3) {
                    String strValueOf = String.valueOf(bn9Var3);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentName = kp9Var2.f;
                    if (componentName == null) {
                        bn9Var3.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = bn9Var3.b;
                        ni9.e(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    kp9Var2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
