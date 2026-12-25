package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y3;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new y3(12);
    public final String U;
    public final CharSequence V;
    public final CharSequence W;
    public final CharSequence X;
    public final Bitmap Y;
    public final Uri Z;
    public final Bundle a0;
    public final Uri b0;
    public MediaDescription c0;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.U = str;
        this.V = charSequence;
        this.W = charSequence2;
        this.X = charSequence3;
        this.Y = bitmap;
        this.Z = uri;
        this.a0 = bundle;
        this.b0 = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.V) + ", " + ((Object) this.W) + ", " + ((Object) this.X);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        MediaDescription mediaDescriptionBuild = this.c0;
        if (mediaDescriptionBuild == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.U);
            builder.setTitle(this.V);
            builder.setSubtitle(this.W);
            builder.setDescription(this.X);
            builder.setIconBitmap(this.Y);
            builder.setIconUri(this.Z);
            builder.setExtras(this.a0);
            builder.setMediaUri(this.b0);
            mediaDescriptionBuild = builder.build();
            this.c0 = mediaDescriptionBuild;
        }
        mediaDescriptionBuild.writeToParcel(parcel, i);
    }
}
