package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s73 implements Parcelable {
    public static final Parcelable.Creator<s73> CREATOR = new y3(7);
    public ArrayList U;
    public ArrayList V;
    public sy[] W;
    public int X;
    public String Y;
    public ArrayList Z;
    public ArrayList a0;
    public ArrayList b0;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.U);
        parcel.writeStringList(this.V);
        parcel.writeTypedArray(this.W, i);
        parcel.writeInt(this.X);
        parcel.writeString(this.Y);
        parcel.writeStringList(this.Z);
        parcel.writeTypedList(this.a0);
        parcel.writeTypedList(this.b0);
    }
}
