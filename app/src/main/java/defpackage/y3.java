package defpackage;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import defpackage.j33;
import defpackage.y3;
import java.util.ArrayList;
import moe.shizuku.api.BinderContainer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y3 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ y3(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        int iL = 0;
        int iL2 = 0;
        boolean zJ = false;
        PendingIntent pendingIntent = null;
        ArrayList arrayListF = null;
        zp3 zp3Var = null;
        bq3 bq3Var = null;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new z3(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 1:
                sp spVar = new sp(parcel);
                spVar.U = parcel.readByte() != 0;
                return spVar;
            case 2:
                return new sy(parcel);
            case 3:
                return new ty(parcel);
            case 4:
                BinderContainer binderContainer = new BinderContainer();
                binderContainer.U = parcel.readStrongBinder();
                return binderContainer;
            case 5:
                return new p92(parcel.readInt());
            case 6:
                o73 o73Var = new o73();
                o73Var.U = parcel.readString();
                o73Var.V = parcel.readInt();
                return o73Var;
            case 7:
                s73 s73Var = new s73();
                s73Var.Y = null;
                s73Var.Z = new ArrayList();
                s73Var.a0 = new ArrayList();
                s73Var.U = parcel.createStringArrayList();
                s73Var.V = parcel.createStringArrayList();
                s73Var.W = (sy[]) parcel.createTypedArray(sy.CREATOR);
                s73Var.X = parcel.readInt();
                s73Var.Y = parcel.readString();
                s73Var.Z = parcel.createStringArrayList();
                s73Var.a0 = parcel.createTypedArrayList(ty.CREATOR);
                s73Var.b0 = parcel.createTypedArrayList(o73.CREATOR);
                return s73Var;
            case 8:
                return new w73(parcel);
            case 9:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new py3((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 10:
                rm4 rm4Var = new rm4(parcel);
                rm4Var.U = ((Integer) parcel.readValue(rm4.class.getClassLoader())).intValue();
                return rm4Var;
            case 11:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new y3(11);
                    public final int U;
                    public final MediaDescriptionCompat V;

                    {
                        this.U = parcel.readInt();
                        this.V = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.U + ", mDescription=" + this.V + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeInt(this.U);
                        this.V.writeToParcel(parcel2, i);
                    }
                };
            case 12:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle bundleJ = do4.j(mediaDescription.getExtras());
                if (bundleJ != null) {
                    bundleJ = new Bundle(bundleJ);
                }
                Uri mediaUri = bundleJ != null ? (Uri) bundleJ.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (mediaUri == null) {
                    bundle = bundleJ;
                } else if (bundleJ.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleJ.size() == 2) {
                    bundle = null;
                } else {
                    bundleJ.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleJ.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = bundleJ;
                }
                if (mediaUri == null) {
                    mediaUri = mediaDescription.getMediaUri();
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
                mediaDescriptionCompat.c0 = mediaDescription;
                return mediaDescriptionCompat;
            case 13:
                return new MediaMetadataCompat(parcel);
            case 14:
                return new Parcelable(parcel) { // from class: android.support.v4.media.session.MediaSessionCompat$QueueItem
                    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new y3(14);
                    public final MediaDescriptionCompat U;
                    public final long V;

                    {
                        this.U = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        this.V = parcel.readLong();
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
                        sb.append(this.U);
                        sb.append(", Id=");
                        return j33.p(sb, this.V, " }");
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        this.U.writeToParcel(parcel2, i);
                        parcel2.writeLong(this.V);
                    }
                };
            case 15:
                final Parcelable parcelable2 = parcel.readParcelable(null);
                return new Parcelable(parcelable2) { // from class: android.support.v4.media.session.MediaSessionCompat$Token
                    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new y3(15);
                    public final Object U = new Object();
                    public final Object V;

                    {
                        this.V = parcelable2;
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof MediaSessionCompat$Token)) {
                            return false;
                        }
                        Object obj2 = ((MediaSessionCompat$Token) obj).V;
                        Object obj3 = this.V;
                        if (obj3 == null) {
                            return obj2 == null;
                        }
                        if (obj2 == null) {
                            return false;
                        }
                        return obj3.equals(obj2);
                    }

                    public final int hashCode() {
                        Object obj = this.V;
                        if (obj == null) {
                            return 0;
                        }
                        return obj.hashCode();
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeParcelable((Parcelable) this.V, i);
                    }
                };
            case 16:
                i25 i25Var = new i25(parcel);
                i25Var.U = parcel.readInt();
                return i25Var;
            case 17:
                return new ParcelImpl(parcel);
            case 18:
                return new fi5(parcel.readFloat());
            case 19:
                return new gi5(parcel.readInt());
            case 20:
                return new hi5(parcel.readLong());
            case 21:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.U = parcel.readInt();
                parcelableVolumeInfo.W = parcel.readInt();
                parcelableVolumeInfo.X = parcel.readInt();
                parcelableVolumeInfo.Y = parcel.readInt();
                parcelableVolumeInfo.V = parcel.readInt();
                return parcelableVolumeInfo;
            case 22:
                return new PlaybackStateCompat(parcel);
            case 23:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 24:
                l66 l66Var = new l66();
                IBinder strongBinder = parcel.readStrongBinder();
                int i = k66.e;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(bq3.c);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof bq3)) {
                        aq3 aq3Var = new aq3();
                        aq3Var.d = strongBinder;
                        bq3Var = aq3Var;
                    } else {
                        bq3Var = (bq3) iInterfaceQueryLocalInterface;
                    }
                }
                l66Var.U = bq3Var;
                return l66Var;
            case 25:
                br6 br6Var = new br6();
                IBinder strongBinder2 = parcel.readStrongBinder();
                int i2 = yp3.d;
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("moe.shizuku.server.IRemoteProcess");
                    if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof zp3)) {
                        xp3 xp3Var = new xp3();
                        xp3Var.d = strongBinder2;
                        zp3Var = xp3Var;
                    } else {
                        zp3Var = (zp3) iInterfaceQueryLocalInterface2;
                    }
                }
                br6Var.U = zp3Var;
                return br6Var;
            case 26:
                int iR = jz9.r(parcel);
                int iL3 = 0;
                while (parcel.dataPosition() < iR) {
                    int i3 = parcel.readInt();
                    char c = (char) i3;
                    if (c == 1) {
                        zJ = jz9.j(parcel, i3);
                    } else if (c != 2) {
                        jz9.q(parcel, i3);
                    } else {
                        iL3 = jz9.l(parcel, i3);
                    }
                }
                jz9.g(parcel, iR);
                return new ru4(iL3, zJ);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                int iR2 = jz9.r(parcel);
                while (parcel.dataPosition() < iR2) {
                    int i4 = parcel.readInt();
                    char c2 = (char) i4;
                    if (c2 == 1) {
                        iL2 = jz9.l(parcel, i4);
                    } else if (c2 != 2) {
                        jz9.q(parcel, i4);
                    } else {
                        arrayListF = jz9.f(parcel, i4, qr4.CREATOR);
                    }
                }
                jz9.g(parcel, iR2);
                return new w87(iL2, arrayListF);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                int iR3 = jz9.r(parcel);
                while (parcel.dataPosition() < iR3) {
                    int i5 = parcel.readInt();
                    if (((char) i5) != 1) {
                        jz9.q(parcel, i5);
                    } else {
                        pendingIntent = (PendingIntent) jz9.b(parcel, i5, PendingIntent.CREATOR);
                    }
                }
                jz9.g(parcel, iR3);
                return new su4(pendingIntent);
            default:
                int iR4 = jz9.r(parcel);
                Intent intent = null;
                int iL4 = 0;
                while (parcel.dataPosition() < iR4) {
                    int i6 = parcel.readInt();
                    char c3 = (char) i6;
                    if (c3 == 1) {
                        iL = jz9.l(parcel, i6);
                    } else if (c3 == 2) {
                        iL4 = jz9.l(parcel, i6);
                    } else if (c3 != 3) {
                        jz9.q(parcel, i6);
                    } else {
                        intent = (Intent) jz9.b(parcel, i6, Intent.CREATOR);
                    }
                }
                jz9.g(parcel, iR4);
                return new s28(iL, iL4, intent);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new z3[i];
            case 1:
                return new sp[i];
            case 2:
                return new sy[i];
            case 3:
                return new ty[i];
            case 4:
                return new BinderContainer[i];
            case 5:
                return new p92[i];
            case 6:
                return new o73[i];
            case 7:
                return new s73[i];
            case 8:
                return new w73[i];
            case 9:
                return new py3[i];
            case 10:
                return new rm4[i];
            case 11:
                return new MediaBrowserCompat$MediaItem[i];
            case 12:
                return new MediaDescriptionCompat[i];
            case 13:
                return new MediaMetadataCompat[i];
            case 14:
                return new MediaSessionCompat$QueueItem[i];
            case 15:
                return new MediaSessionCompat$Token[i];
            case 16:
                return new i25[i];
            case 17:
                return new ParcelImpl[i];
            case 18:
                return new fi5[i];
            case 19:
                return new gi5[i];
            case 20:
                return new hi5[i];
            case 21:
                return new ParcelableVolumeInfo[i];
            case 22:
                return new PlaybackStateCompat[i];
            case 23:
                return new RatingCompat[i];
            case 24:
                return new l66[i];
            case 25:
                return new br6[i];
            case 26:
                return new ru4[i];
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return new w87[i];
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return new su4[i];
            default:
                return new s28[i];
        }
    }
}
