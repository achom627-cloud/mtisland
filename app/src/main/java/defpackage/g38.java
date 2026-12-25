package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g38 extends f28 implements df3, ef3 {
    public static final r28 l = i38.a;
    public final Context e;
    public final Handler f;
    public final r28 g;
    public final Set h;
    public final xo i;
    public ps6 j;
    public ng5 k;

    public g38(Context context, z38 z38Var, xo xoVar) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 1);
        this.e = context;
        this.f = z38Var;
        this.i = xoVar;
        this.h = (Set) xoVar.a;
        this.g = l;
    }

    @Override // defpackage.df3
    public final void a(int i) {
        ng5 ng5Var = this.k;
        w28 w28Var = (w28) ((ff3) ng5Var.a0).j.get((dn) ng5Var.X);
        if (w28Var != null) {
            if (w28Var.l) {
                w28Var.p(new nm1(17, null, null));
            } else {
                w28Var.a(i);
            }
        }
    }

    @Override // defpackage.ef3
    public final void b(nm1 nm1Var) {
        this.k.a(nm1Var);
    }

    @Override // defpackage.df3
    public final void d() {
        GoogleSignInAccount googleSignInAccountA;
        ps6 ps6Var = this.j;
        ps6Var.getClass();
        try {
            ps6Var.z.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                Context context = ps6Var.c;
                ReentrantLock reentrantLock = i17.c;
                ni9.e(context);
                ReentrantLock reentrantLock2 = i17.c;
                reentrantLock2.lock();
                try {
                    if (i17.d == null) {
                        i17.d = new i17(context.getApplicationContext());
                    }
                    i17 i17Var = i17.d;
                    reentrantLock2.unlock();
                    String strA = i17Var.a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strA)) {
                        String strA2 = i17Var.a("googleSignInAccount:" + strA);
                        if (strA2 != null) {
                            try {
                                googleSignInAccountA = GoogleSignInAccount.a(strA2);
                            } catch (JSONException unused) {
                                googleSignInAccountA = null;
                            }
                        }
                    }
                    googleSignInAccountA = null;
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            } else {
                googleSignInAccountA = null;
            }
            Integer num = ps6Var.B;
            ni9.e(num);
            y38 y38Var = new y38(2, account, num.intValue(), googleSignInAccountA);
            l38 l38Var = (l38) ps6Var.p();
            s38 s38Var = new s38(1, y38Var);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(l38Var.f);
            a38.c(parcelObtain, s38Var);
            parcelObtain.writeStrongBinder(this);
            l38Var.a(parcelObtain, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f.post(new ca3(this, new t38(1, new nm1(8, null, null), null), false, 6));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // defpackage.f28
    public final boolean f(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        switch (i) {
            case 3:
                a38.b(parcel);
                break;
            case 4:
                a38.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                a38.b(parcel);
                break;
            case 7:
                a38.b(parcel);
                break;
            case 8:
                t38 t38Var = (t38) a38.a(parcel, t38.CREATOR);
                a38.b(parcel);
                this.f.post(new ca3(this, t38Var, z, 6));
                break;
            case 9:
                a38.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
