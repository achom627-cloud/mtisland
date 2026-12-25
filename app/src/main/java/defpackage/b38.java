package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b38 {
    public final int a;

    public b38(int i) {
        this.a = i;
    }

    public static Status g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract boolean a(w28 w28Var);

    public abstract my2[] b(w28 w28Var);

    public abstract void c(Status status);

    public abstract void d(Exception exc);

    public abstract void e(w28 w28Var);

    public abstract void f(e26 e26Var, boolean z);
}
