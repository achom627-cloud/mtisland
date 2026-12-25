package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y38 extends d1 {
    public static final Parcelable.Creator<y38> CREATOR = new u28(7);
    public final int U;
    public final Account V;
    public final int W;
    public final GoogleSignInAccount X;

    public y38(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.U = i;
        this.V = account;
        this.W = i2;
        this.X = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.g(parcel, 2, this.V, i);
        lz9.l(parcel, 3, 4);
        parcel.writeInt(this.W);
        lz9.g(parcel, 4, this.X, i);
        lz9.n(parcel, iM);
    }
}
