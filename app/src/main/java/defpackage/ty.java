package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ty implements Parcelable {
    public static final Parcelable.Creator<ty> CREATOR = new y3(3);
    public final ArrayList U;
    public final ArrayList V;

    public ty(Parcel parcel) {
        this.U = parcel.createStringArrayList();
        this.V = parcel.createTypedArrayList(sy.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.U);
        parcel.writeTypedList(this.V);
    }
}
