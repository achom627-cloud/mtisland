package defpackage;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.compat.quirk.InvalidVideoProfilesQuirk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zr2 implements yr2 {
    public final String b;
    public final cz5 c;
    public final boolean d;
    public final int e;
    public final LinkedHashMap f;

    public zr2(String str, cz5 cz5Var) {
        boolean z;
        int i;
        cz5Var.getClass();
        this.b = str;
        this.c = cz5Var;
        this.f = new LinkedHashMap();
        try {
            i = Integer.parseInt(str);
            z = true;
        } catch (NumberFormatException unused) {
            cba.g("EncoderProfilesProviderAdapter", "Camera id is not an integer:  " + this.b + ", unable to create EncoderProfilesProviderAdapter.");
            z = false;
            i = -1;
        }
        this.d = z;
        this.e = i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00df  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:60:0x011b  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x0070, please report this as an issue */
    @Override // defpackage.yr2
    public final lw a(int i) {
        lw lwVarA;
        CamcorderProfile camcorderProfile;
        int i2;
        String str;
        int i3;
        int i4;
        String str2;
        boolean zContains;
        lw lwVar = null;
        if (this.d) {
            int i5 = this.e;
            if (CamcorderProfile.hasProfile(i5, i)) {
                Integer numValueOf = Integer.valueOf(i);
                LinkedHashMap linkedHashMap = this.f;
                if (linkedHashMap.containsKey(numValueOf)) {
                    return (lw) linkedHashMap.get(Integer.valueOf(i));
                }
                EncoderProfiles all = CamcorderProfile.getAll(this.b, i);
                if (all != null) {
                    if (xc2.a().b(InvalidVideoProfilesQuirk.class) != null) {
                        cba.b("EncoderProfilesProviderAdapter", "EncoderProfiles contains invalid video profiles, use CamcorderProfile to create EncoderProfilesProxy.");
                    } else {
                        try {
                            lwVarA = ks9.a(all);
                        } catch (NullPointerException e) {
                            cba.h("EncoderProfilesProviderAdapter", "Failed to create EncoderProfilesProxy, EncoderProfiles might contain invalid video profiles. Use CamcorderProfile instead.", e);
                            camcorderProfile = CamcorderProfile.get(i5, i);
                            if (camcorderProfile != null) {
                                cba.g("EncoderProfilesProxyCompat", "Should use from(EncoderProfiles) on API " + Build.VERSION.SDK_INT + "instead. CamcorderProfile is deprecated on API 31.");
                                int i6 = camcorderProfile.duration;
                                int i7 = camcorderProfile.fileFormat;
                                ArrayList arrayList = new ArrayList();
                                i2 = camcorderProfile.audioCodec;
                                switch (i2) {
                                    case 1:
                                        str = "audio/3gpp";
                                        break;
                                    case 2:
                                        str = "audio/amr-wb";
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                        str = "audio/mp4a-latm";
                                        break;
                                    case 6:
                                        str = "audio/vorbis";
                                        break;
                                    case 7:
                                        str = "audio/opus";
                                        break;
                                    default:
                                        str = "audio/none";
                                        break;
                                }
                                String str3 = str;
                                int i8 = camcorderProfile.audioBitRate;
                                int i9 = camcorderProfile.audioSampleRate;
                                int i10 = camcorderProfile.audioChannels;
                                if (i2 != 3) {
                                    i3 = 5;
                                    if (i2 != 4) {
                                        if (i2 != 5) {
                                            i3 = -1;
                                        } else {
                                            i3 = 39;
                                        }
                                    }
                                } else {
                                    i3 = 2;
                                }
                                arrayList.add(new kw(i2, i8, i9, i10, i3, str3));
                                ArrayList arrayList2 = new ArrayList();
                                i4 = camcorderProfile.videoCodec;
                                switch (i4) {
                                    case 1:
                                        str2 = "video/3gpp";
                                        break;
                                    case 2:
                                        str2 = "video/avc";
                                        break;
                                    case 3:
                                        str2 = "video/mp4v-es";
                                        break;
                                    case 4:
                                        str2 = "video/x-vnd.on2.vp8";
                                        break;
                                    case 5:
                                        str2 = "video/hevc";
                                        break;
                                    case 6:
                                        str2 = "video/x-vnd.on2.vp9";
                                        break;
                                    case 7:
                                        str2 = "video/dolby-vision";
                                        break;
                                    case 8:
                                        str2 = "video/av01";
                                        break;
                                    default:
                                        str2 = "video/none";
                                        break;
                                }
                                arrayList2.add(new mw(i4, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                                lwVarA = lw.a(i6, i7, arrayList, arrayList2);
                            } else {
                                lwVarA = null;
                            }
                        }
                    }
                    try {
                        camcorderProfile = CamcorderProfile.get(i5, i);
                    } catch (RuntimeException e2) {
                        cba.h("EncoderProfilesProviderAdapter", "Unable to get CamcorderProfile by quality: " + i, e2);
                        camcorderProfile = null;
                    }
                    if (camcorderProfile != null) {
                        cba.g("EncoderProfilesProxyCompat", "Should use from(EncoderProfiles) on API " + Build.VERSION.SDK_INT + "instead. CamcorderProfile is deprecated on API 31.");
                        int i11 = camcorderProfile.duration;
                        int i12 = camcorderProfile.fileFormat;
                        ArrayList arrayList3 = new ArrayList();
                        i2 = camcorderProfile.audioCodec;
                        switch (i2) {
                            case 1:
                                str = "audio/3gpp";
                                break;
                            case 2:
                                str = "audio/amr-wb";
                                break;
                            case 3:
                            case 4:
                            case 5:
                                str = "audio/mp4a-latm";
                                break;
                            case 6:
                                str = "audio/vorbis";
                                break;
                            case 7:
                                str = "audio/opus";
                                break;
                            default:
                                str = "audio/none";
                                break;
                        }
                        String str4 = str;
                        int i13 = camcorderProfile.audioBitRate;
                        int i14 = camcorderProfile.audioSampleRate;
                        int i15 = camcorderProfile.audioChannels;
                        if (i2 != 3) {
                            i3 = 5;
                            if (i2 != 4) {
                                if (i2 != 5) {
                                    i3 = -1;
                                } else {
                                    i3 = 39;
                                }
                            }
                        } else {
                            i3 = 2;
                        }
                        arrayList3.add(new kw(i2, i13, i14, i15, i3, str4));
                        ArrayList arrayList4 = new ArrayList();
                        i4 = camcorderProfile.videoCodec;
                        switch (i4) {
                            case 1:
                                str2 = "video/3gpp";
                                break;
                            case 2:
                                str2 = "video/avc";
                                break;
                            case 3:
                                str2 = "video/mp4v-es";
                                break;
                            case 4:
                                str2 = "video/x-vnd.on2.vp8";
                                break;
                            case 5:
                                str2 = "video/hevc";
                                break;
                            case 6:
                                str2 = "video/x-vnd.on2.vp9";
                                break;
                            case 7:
                                str2 = "video/dolby-vision";
                                break;
                            case 8:
                                str2 = "video/av01";
                                break;
                            default:
                                str2 = "video/none";
                                break;
                        }
                        arrayList4.add(new mw(i4, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                        lwVarA = lw.a(i11, i12, arrayList3, arrayList4);
                    } else {
                        lwVarA = null;
                    }
                } else {
                    lwVarA = null;
                }
                if (lwVarA != null) {
                    CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk = (CamcorderProfileResolutionQuirk) this.c.b(CamcorderProfileResolutionQuirk.class);
                    if (camcorderProfileResolutionQuirk == null) {
                        zContains = true;
                    } else {
                        List list = lwVarA.d;
                        list.getClass();
                        if (list.isEmpty()) {
                            zContains = true;
                        } else {
                            mw mwVar = (mw) list.get(0);
                            List listM0 = df1.m0((List) camcorderProfileResolutionQuirk.b.getValue());
                            mwVar.getClass();
                            zContains = listM0.contains(new Size(mwVar.e, mwVar.f));
                        }
                    }
                    if (!zContains) {
                        List<Integer> list2 = yr2.a;
                        if (i == 0) {
                            list2.getClass();
                            for (int size = list2.size() - 1; -1 < size; size--) {
                                Object obj = list2.get(size);
                                obj.getClass();
                                lw lwVarA2 = a(((Number) obj).intValue());
                                if (lwVarA2 != null) {
                                    lwVar = lwVarA2;
                                }
                            }
                        } else if (i == 1) {
                            for (Integer num : list2) {
                                num.getClass();
                                lw lwVarA3 = a(num.intValue());
                                if (lwVarA3 != null) {
                                    lwVar = lwVarA3;
                                }
                            }
                        }
                        lwVarA = lwVar;
                    }
                }
                linkedHashMap.put(Integer.valueOf(i), lwVarA);
                return lwVarA;
            }
        }
        return null;
    }

    @Override // defpackage.yr2
    public final boolean b(int i) {
        return this.d && a(i) != null;
    }
}
