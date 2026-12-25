package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yn6 implements ServiceConnection {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yn6(r18 r18Var) {
        this.a = 1;
        Objects.requireNonNull(r18Var);
        this.b = r18Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        xm8 dl8Var = null;
        switch (this.a) {
            case 0:
                Log.i("ShadeBlockController", "service connected, alive=" + (iBinder != null ? Boolean.valueOf(iBinder.pingBinder()) : null));
                bo6 bo6Var = (bo6) this.b;
                bo6Var.f.post(new yc6(1, bo6Var, iBinder));
                break;
            case 1:
                r18 r18Var = (r18) this.b;
                r18Var.b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                r18Var.a().post(new p18(this, iBinder));
                break;
            default:
                uq8.g("BillingClientTesting", "Billing Override Service connected.");
                cu8 cu8Var = (cu8) this.b;
                int i = yl8.e;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    dl8Var = iInterfaceQueryLocalInterface instanceof xm8 ? (xm8) iInterfaceQueryLocalInterface : new dl8(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", 3);
                }
                cu8Var.F = dl8Var;
                cu8Var.E = 2;
                cu8Var.O(26);
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                Log.i("ShadeBlockController", "service disconnected");
                bo6 bo6Var = (bo6) this.b;
                bo6Var.f.post(new xn6(bo6Var, 3));
                break;
            case 1:
                r18 r18Var = (r18) this.b;
                r18Var.b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                r18Var.a().post(new q18(this));
                break;
            default:
                uq8.h("BillingClientTesting", "Billing Override Service disconnected.");
                cu8 cu8Var = (cu8) this.b;
                cu8Var.F = null;
                cu8Var.E = 0;
                break;
        }
    }

    public /* synthetic */ yn6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
