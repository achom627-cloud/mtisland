package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class su4 extends d1 {
    public static final Parcelable.Creator<su4> CREATOR = new y3(28);
    public final PendingIntent U;

    public su4(PendingIntent pendingIntent) {
        this.U = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.g(parcel, 1, this.U, i);
        lz9.n(parcel, iM);
    }
}
