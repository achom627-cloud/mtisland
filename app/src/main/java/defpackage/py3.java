package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class py3 implements Parcelable {
    public static final Parcelable.Creator<py3> CREATOR = new y3(9);
    public final IntentSender U;
    public final Intent V;
    public final int W;
    public final int X;

    public py3(IntentSender intentSender, Intent intent, int i, int i2) {
        intentSender.getClass();
        this.U = intentSender;
        this.V = intent;
        this.W = i;
        this.X = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.U, i);
        parcel.writeParcelable(this.V, i);
        parcel.writeInt(this.W);
        parcel.writeInt(this.X);
    }
}
