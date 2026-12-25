package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y3;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new y3(23);
    public final int U;
    public final float V;

    public RatingCompat(int i, float f) {
        this.U = i;
        this.V = f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.U;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.U);
        sb.append(" rating=");
        float f = this.V;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.U);
        parcel.writeFloat(this.V);
    }
}
