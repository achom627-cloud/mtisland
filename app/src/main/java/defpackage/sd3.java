package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sd3 extends d1 {
    public static final Parcelable.Creator<sd3> CREATOR = new u28(26);
    public static final Scope[] i0 = new Scope[0];
    public static final my2[] j0 = new my2[0];
    public final int U;
    public final int V;
    public final int W;
    public String X;
    public IBinder Y;
    public Scope[] Z;
    public Bundle a0;
    public Account b0;
    public my2[] c0;
    public my2[] d0;
    public final boolean e0;
    public final int f0;
    public boolean g0;
    public final String h0;

    public sd3(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, my2[] my2VarArr, my2[] my2VarArr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? i0 : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        my2[] my2VarArr3 = j0;
        my2[] my2VarArr4 = my2VarArr == null ? my2VarArr3 : my2VarArr;
        my2VarArr3 = my2VarArr2 != null ? my2VarArr2 : my2VarArr3;
        this.U = i;
        this.V = i2;
        this.W = i3;
        if ("com.google.android.gms".equals(str)) {
            this.X = "com.google.android.gms";
        } else {
            this.X = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = u2.e;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                rp3 yz9Var = iInterfaceQueryLocalInterface instanceof rp3 ? (rp3) iInterfaceQueryLocalInterface : new yz9(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        yz9 yz9Var2 = (yz9) yz9Var;
                        Parcel parcelB = yz9Var2.b(yz9Var2.d(), 2);
                        Account account3 = (Account) rq8.a(parcelB, Account.CREATOR);
                        parcelB.recycle();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.Y = iBinder;
            account2 = account;
        }
        this.b0 = account2;
        this.Z = scopeArr2;
        this.a0 = bundle2;
        this.c0 = my2VarArr4;
        this.d0 = my2VarArr3;
        this.e0 = z;
        this.f0 = i4;
        this.g0 = z2;
        this.h0 = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        u28.a(this, parcel, i);
    }
}
