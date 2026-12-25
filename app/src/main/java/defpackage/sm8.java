package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.a;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sm8 extends z38 {
    public final /* synthetic */ a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm8(a aVar, Looper looper) {
        super(looper, 3);
        this.a = aVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        g48 g48Var;
        a aVar = this.a;
        int i = aVar.v.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (g48Var = (g48) message.obj) != null) {
                synchronized (g48Var) {
                    g48Var.a = null;
                }
                a aVar2 = g48Var.c;
                synchronized (aVar2.k) {
                    aVar2.k.remove(g48Var);
                }
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !aVar.d()) {
            g48 g48Var2 = (g48) message.obj;
            if (g48Var2 != null) {
                synchronized (g48Var2) {
                    g48Var2.a = null;
                }
                a aVar3 = g48Var2.c;
                synchronized (aVar3.k) {
                    aVar3.k.remove(g48Var2);
                }
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            aVar.s = new nm1(message.arg2, null, null);
            if (!aVar.t && !TextUtils.isEmpty(aVar.q()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(aVar.q());
                    if (!aVar.t) {
                        aVar.u(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            nm1 nm1Var = aVar.s;
            if (nm1Var == null) {
                nm1Var = new nm1(8, null, null);
            }
            aVar.i.c(nm1Var);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 5) {
            nm1 nm1Var2 = aVar.s;
            if (nm1Var2 == null) {
                nm1Var2 = new nm1(8, null, null);
            }
            aVar.i.c(nm1Var2);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            aVar.i.c(new nm1(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null));
            System.currentTimeMillis();
            return;
        }
        if (i4 == 6) {
            aVar.u(5, null);
            th7 th7Var = aVar.n;
            if (th7Var != null) {
                ((df3) th7Var.V).a(message.arg2);
            }
            System.currentTimeMillis();
            aVar.t(5, 1, null);
            return;
        }
        if (i4 == 2 && !aVar.isConnected()) {
            g48 g48Var3 = (g48) message.obj;
            if (g48Var3 != null) {
                synchronized (g48Var3) {
                    g48Var3.a = null;
                }
                a aVar4 = g48Var3.c;
                synchronized (aVar4.k) {
                    aVar4.k.remove(g48Var3);
                }
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            Log.wtf("GmsClient", kq5.l(i5, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i5).length() + 34)), new Exception());
            return;
        }
        g48 g48Var4 = (g48) message.obj;
        synchronized (g48Var4) {
            try {
                bool = g48Var4.a;
                if (g48Var4.b) {
                    String string = g48Var4.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(string);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            a aVar5 = g48Var4.f;
            int i6 = g48Var4.d;
            if (i6 != 0) {
                aVar5.u(1, null);
                Bundle bundle = g48Var4.e;
                g48Var4.b(new nm1(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!g48Var4.a()) {
                aVar5.u(1, null);
                g48Var4.b(new nm1(8, null, null));
            }
        }
        synchronized (g48Var4) {
            g48Var4.b = true;
        }
        synchronized (g48Var4) {
            g48Var4.a = null;
        }
        a aVar6 = g48Var4.c;
        synchronized (aVar6.k) {
            aVar6.k.remove(g48Var4);
        }
    }
}
