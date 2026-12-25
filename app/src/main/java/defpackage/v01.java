package defpackage;

import android.os.Build;
import android.util.Pair;
import androidx.camera.camera2.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.compat.quirk.CloseCameraDeviceOnCameraGraphCloseQuirk;
import androidx.camera.camera2.compat.quirk.ControlZoomRatioRangeAssertionErrorQuirk;
import androidx.camera.camera2.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopQuirk;
import androidx.camera.camera2.compat.quirk.DisableAbortCapturesOnStopWithSessionProcessorQuirk;
import androidx.camera.camera2.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.compat.quirk.PixelJpegRSupportedQuirk;
import androidx.camera.camera2.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.camera2.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.internal.compat.quirk.BackportedFixQuirk;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v01 implements on1 {
    public final /* synthetic */ int a;

    public /* synthetic */ v01(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:128:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:131:0x022b  */
    /* JADX WARN: Code duplicated, block: B:134:0x023d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0243  */
    /* JADX WARN: Code duplicated, block: B:139:0x0250  */
    /* JADX WARN: Code duplicated, block: B:142:0x0259  */
    /* JADX WARN: Code duplicated, block: B:145:0x026b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0276  */
    /* JADX WARN: Code duplicated, block: B:150:0x0283  */
    /* JADX WARN: Code duplicated, block: B:152:0x0292  */
    /* JADX WARN: Code duplicated, block: B:154:0x029d  */
    /* JADX WARN: Code duplicated, block: B:157:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:162:0x02be  */
    /* JADX WARN: Code duplicated, block: B:163:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:166:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:169:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:170:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:173:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:175:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:178:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:180:0x02ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:182:0x0302  */
    /* JADX WARN: Code duplicated, block: B:184:0x0311 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x031e  */
    /* JADX WARN: Code duplicated, block: B:192:0x032c  */
    /* JADX WARN: Code duplicated, block: B:210:0x035f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0368  */
    /* JADX WARN: Code duplicated, block: B:216:0x037e  */
    /* JADX WARN: Code duplicated, block: B:219:0x038e  */
    /* JADX WARN: Code duplicated, block: B:221:0x0399  */
    /* JADX WARN: Code duplicated, block: B:223:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:224:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:227:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:230:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:239:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:242:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:245:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:248:0x0402  */
    /* JADX WARN: Code duplicated, block: B:251:0x0412  */
    /* JADX WARN: Code duplicated, block: B:253:0x041d  */
    /* JADX WARN: Code duplicated, block: B:255:0x0436  */
    /* JADX WARN: Code duplicated, block: B:256:0x0438  */
    /* JADX WARN: Code duplicated, block: B:259:0x0441  */
    /* JADX WARN: Code duplicated, block: B:262:0x0451  */
    /* JADX WARN: Code duplicated, block: B:264:0x045c  */
    /* JADX WARN: Code duplicated, block: B:266:0x0464  */
    /* JADX WARN: Code duplicated, block: B:267:0x0466  */
    /* JADX WARN: Code duplicated, block: B:270:0x046f  */
    /* JADX WARN: Code duplicated, block: B:273:0x047d  */
    /* JADX WARN: Code duplicated, block: B:275:0x0488  */
    /* JADX WARN: Code duplicated, block: B:277:0x0498  */
    /* JADX WARN: Code duplicated, block: B:278:0x049a  */
    /* JADX WARN: Code duplicated, block: B:281:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:284:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:287:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:289:0x04db  */
    /* JADX WARN: Code duplicated, block: B:28:0x008f  */
    /* JADX WARN: Code duplicated, block: B:291:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:292:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:295:0x0501  */
    /* JADX WARN: Code duplicated, block: B:298:0x0512  */
    /* JADX WARN: Code duplicated, block: B:301:0x0522  */
    /* JADX WARN: Code duplicated, block: B:303:0x052d  */
    /* JADX WARN: Code duplicated, block: B:306:0x0536  */
    /* JADX WARN: Code duplicated, block: B:308:0x053c  */
    /* JADX WARN: Code duplicated, block: B:310:0x0547  */
    /* JADX WARN: Code duplicated, block: B:316:0x055a  */
    /* JADX WARN: Code duplicated, block: B:319:0x0577  */
    /* JADX WARN: Code duplicated, block: B:322:0x0589  */
    /* JADX WARN: Code duplicated, block: B:334:0x05da  */
    /* JADX WARN: Code duplicated, block: B:344:0x0601  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x0138  */
    /* JADX WARN: Code duplicated, block: B:73:0x0141  */
    /* JADX WARN: Code duplicated, block: B:75:0x0147  */
    /* JADX WARN: Code duplicated, block: B:77:0x0152  */
    /* JADX WARN: Code duplicated, block: B:79:0x015a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0163  */
    /* JADX WARN: Code duplicated, block: B:84:0x0169  */
    /* JADX WARN: Code duplicated, block: B:86:0x0174  */
    /* JADX WARN: Code duplicated, block: B:93:0x0188  */
    /* JADX WARN: Code duplicated, block: B:96:0x019a  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a6  */
    @Override // defpackage.on1
    public final void accept(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Set set;
        String lowerCase;
        String lowerCase2;
        boolean z7;
        String str;
        boolean z8;
        boolean z9;
        boolean z10;
        String str2;
        boolean z11;
        List list;
        String lowerCase3;
        boolean z12;
        boolean z13;
        String upperCase;
        boolean z14;
        List list2;
        String lowerCase4;
        List list3;
        String lowerCase5;
        boolean z15;
        boolean z16;
        Map map;
        String upperCase2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        List list4;
        String lowerCase6;
        boolean z17;
        boolean z18;
        List list5;
        String lowerCase7;
        List list6;
        String lowerCase8;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        switch (this.a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                saa.a();
                throw null;
            case 1:
                if (obj != null) {
                    throw new ClassCastException();
                }
                saa.a();
                throw null;
            case 2:
                saa.a();
                return;
            case 3:
                zy5 zy5Var = (zy5) obj;
                ArrayList arrayList = new ArrayList();
                String str20 = Build.BRAND;
                if (zy5Var.a(ImageCaptureRotationOptionQuirk.class, ("HUAWEI".equalsIgnoreCase(str20) && "SNE-LX1".equalsIgnoreCase(Build.MODEL)) || ("HONOR".equalsIgnoreCase(str20) && "STK-LX1".equalsIgnoreCase(Build.MODEL)))) {
                    arrayList.add(new ImageCaptureRotationOptionQuirk());
                }
                if (zy5Var.a(SurfaceOrderQuirk.class, true)) {
                    arrayList.add(new SurfaceOrderQuirk());
                }
                HashSet hashSet = CaptureFailedRetryQuirk.a;
                Locale locale = Locale.US;
                String upperCase3 = str20.toUpperCase(locale);
                String str21 = Build.MODEL;
                if (zy5Var.a(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.a.contains(Pair.create(upperCase3, str21.toUpperCase(locale))))) {
                    arrayList.add(new CaptureFailedRetryQuirk());
                }
                if (zy5Var.a(LowMemoryQuirk.class, LowMemoryQuirk.a.contains(str21.toUpperCase(locale)))) {
                    arrayList.add(new LowMemoryQuirk());
                }
                HashSet hashSet2 = LargeJpegImageQuirk.a;
                if (zy5Var.a(LargeJpegImageQuirk.class, "Samsung".equalsIgnoreCase(str20) || ("Vivo".equalsIgnoreCase(str20) && LargeJpegImageQuirk.a.contains(str21.toUpperCase(locale))))) {
                    arrayList.add(new LargeJpegImageQuirk());
                }
                HashSet hashSet3 = IncorrectJpegMetadataQuirk.a;
                if (zy5Var.a(IncorrectJpegMetadataQuirk.class, "Samsung".equalsIgnoreCase(str20) && IncorrectJpegMetadataQuirk.a.contains(Build.DEVICE.toUpperCase(locale)))) {
                    arrayList.add(new IncorrectJpegMetadataQuirk());
                }
                HashSet hashSet4 = ImageCaptureFailedForSpecificCombinationQuirk.a;
                if (zy5Var.a(ImageCaptureFailedForSpecificCombinationQuirk.class, ("oneplus".equalsIgnoreCase(str20) && "cph2583".equalsIgnoreCase(str21)) || ("google".equalsIgnoreCase(str20) && ImageCaptureFailedForSpecificCombinationQuirk.a.contains(str21.toLowerCase())))) {
                    arrayList.add(new ImageCaptureFailedForSpecificCombinationQuirk());
                }
                PreviewGreenTintQuirk previewGreenTintQuirk = PreviewGreenTintQuirk.a;
                if (zy5Var.a(PreviewGreenTintQuirk.class, "motorola".equalsIgnoreCase(str20) && "moto e20".equalsIgnoreCase(str21))) {
                    arrayList.add(previewGreenTintQuirk);
                }
                vc2.a = new cz5(arrayList);
                cba.b("DeviceQuirks", "core DeviceQuirks = " + cz5.d(vc2.a));
                return;
            case 4:
                zy5 zy5Var2 = (zy5) obj;
                ArrayList arrayList2 = new ArrayList();
                if (Build.VERSION.SDK_INT < 33) {
                    String str22 = Build.MANUFACTURER;
                    if ("SAMSUNG".equalsIgnoreCase(str22)) {
                        String str23 = Build.DEVICE;
                        if (!"F2Q".equalsIgnoreCase(str23) && !"Q2Q".equalsIgnoreCase(str23)) {
                            if (("OPPO".equalsIgnoreCase(str22) || !"OP4E75L1".equalsIgnoreCase(Build.DEVICE)) && (!"LENOVO".equalsIgnoreCase(str22) || !"Q706F".equalsIgnoreCase(Build.DEVICE))) {
                                z = false;
                            }
                        }
                        z = true;
                    } else if ("OPPO".equalsIgnoreCase(str22)) {
                        z = false;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (zy5Var2.a(SurfaceViewStretchedQuirk.class, z)) {
                    arrayList2.add(new SurfaceViewStretchedQuirk());
                }
                if (zy5Var2.a(SurfaceViewNotCroppedByParentQuirk.class, "XIAOMI".equalsIgnoreCase(Build.MANUFACTURER) && "M2101K7AG".equalsIgnoreCase(Build.MODEL))) {
                    arrayList2.add(new SurfaceViewNotCroppedByParentQuirk());
                }
                wc2.a = new cz5(arrayList2);
                cba.b("DeviceQuirks", "view DeviceQuirks = " + cz5.d(wc2.a));
                return;
            case 5:
                k07 k07Var = k07.U;
                zy5 zy5Var3 = (zy5) obj;
                zy5Var3.getClass();
                ArrayList arrayList3 = new ArrayList();
                int i = PixelJpegRSupportedQuirk.b;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 34) {
                    az azVar = (az) BackportedFixQuirk.a.getValue();
                    s44 s44Var = t44.a;
                    azVar.getClass();
                    s44Var.getClass();
                    if (!((Boolean) s44Var.c.c()).booleanValue()) {
                        k07Var = k07.V;
                    } else if (!s44Var.b.contains(Build.FINGERPRINT)) {
                        zm4 zm4Var = azVar.a;
                        zm4Var.getClass();
                        if (!((Set) ((g77) zm4Var.U).getValue()).contains(5)) {
                            k07Var = k07.W;
                        }
                    }
                    int iOrdinal = k07Var.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1 || iOrdinal == 2) {
                            z2 = false;
                        } else if (iOrdinal != 3) {
                            ev2.m();
                            return;
                        }
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (zy5Var3.a(PixelJpegRSupportedQuirk.class, z2)) {
                    arrayList3.add(new PixelJpegRSupportedQuirk());
                }
                if (CloseCameraDeviceOnCameraGraphCloseQuirk.a || CloseCameraDeviceOnCameraGraphCloseQuirk.b || (i2 < 34 && (xa9.b("Oppo") || xa9.b("OnePlus") || xa9.b("Realme")))) {
                    z3 = true;
                } else {
                    String str24 = Build.MANUFACTURER;
                    str24.getClass();
                    if (str24.equalsIgnoreCase("Vivo")) {
                        z3 = true;
                    } else {
                        String str25 = Build.BRAND;
                        str25.getClass();
                        if (str25.equalsIgnoreCase("Vivo") || CloseCameraDeviceOnCameraGraphCloseQuirk.c || CloseCameraDeviceOnCameraGraphCloseQuirk.e || CloseCameraDeviceOnCameraGraphCloseQuirk.d) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                }
                if (zy5Var3.a(CloseCameraDeviceOnCameraGraphCloseQuirk.class, z3)) {
                    arrayList3.add(new CloseCameraDeviceOnCameraGraphCloseQuirk());
                }
                List list7 = CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.a;
                String str26 = Build.MODEL;
                str26.getClass();
                Locale locale2 = Locale.ROOT;
                String upperCase4 = str26.toUpperCase(locale2);
                upperCase4.getClass();
                if (zy5Var3.a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, list7.contains(upperCase4))) {
                    arrayList3.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
                }
                String str27 = Build.MANUFACTURER;
                str27.getClass();
                if (str27.equalsIgnoreCase("Jio")) {
                    if (y27.t(str26, "LS1542QW", true)) {
                        if (!str27.equalsIgnoreCase("Samsung")) {
                            str19 = Build.BRAND;
                            str19.getClass();
                            if (!str19.equalsIgnoreCase("Samsung")) {
                                if (!str27.equalsIgnoreCase("Vivo")) {
                                    str18 = Build.BRAND;
                                    str18.getClass();
                                    if (str18.equalsIgnoreCase("Vivo")) {
                                        if (str26.equalsIgnoreCase("VIVO 2039")) {
                                        }
                                    }
                                } else if (str26.equalsIgnoreCase("VIVO 2039")) {
                                }
                                z4 = false;
                            } else if (y27.t(str26, "SM-A025", true)) {
                            }
                        } else if (y27.t(str26, "SM-A025", true)) {
                        }
                    }
                    if (zy5Var3.a(ControlZoomRatioRangeAssertionErrorQuirk.class, z4)) {
                        arrayList3.add(new ControlZoomRatioRangeAssertionErrorQuirk());
                    }
                    boolean z19 = DisableAbortCapturesOnStopQuirk.a;
                    if (str27.equalsIgnoreCase("Tecno")) {
                        z5 = true;
                    } else {
                        str17 = Build.BRAND;
                        str17.getClass();
                        if (!str17.equalsIgnoreCase("Tecno")) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                    if (zy5Var3.a(DisableAbortCapturesOnStopQuirk.class, z5)) {
                        arrayList3.add(new DisableAbortCapturesOnStopQuirk());
                    }
                    if (str27.equalsIgnoreCase("Samsung")) {
                        z6 = true;
                    } else {
                        str16 = Build.BRAND;
                        str16.getClass();
                        if (!str16.equalsIgnoreCase("Samsung")) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    }
                    if (zy5Var3.a(DisableAbortCapturesOnStopWithSessionProcessorQuirk.class, z6)) {
                        arrayList3.add(new DisableAbortCapturesOnStopWithSessionProcessorQuirk());
                    }
                    set = FlashAvailabilityBufferUnderflowQuirk.a;
                    Locale locale3 = Locale.US;
                    locale3.getClass();
                    lowerCase = str27.toLowerCase(locale3);
                    lowerCase.getClass();
                    lowerCase2 = str26.toLowerCase(locale3);
                    lowerCase2.getClass();
                    if (zy5Var3.a(FlashAvailabilityBufferUnderflowQuirk.class, set.contains(new j03(lowerCase, lowerCase2)))) {
                        arrayList3.add(new FlashAvailabilityBufferUnderflowQuirk());
                    }
                    if (ImageCapturePixelHDRPlusQuirk.a.contains(str26)) {
                        if (!str27.equalsIgnoreCase("Google")) {
                            str15 = Build.BRAND;
                            str15.getClass();
                            if (!str15.equalsIgnoreCase("Google")) {
                                z7 = false;
                            }
                        }
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (zy5Var3.a(ImageCapturePixelHDRPlusQuirk.class, z7)) {
                        arrayList3.add(new ImageCapturePixelHDRPlusQuirk());
                    }
                    List list8 = InvalidVideoProfilesQuirk.a;
                    if (str27.equalsIgnoreCase("Samsung")) {
                        str = Build.ID;
                        str.getClass();
                        if (y27.t(str, "TP1A", true)) {
                            list4 = InvalidVideoProfilesQuirk.a;
                            lowerCase6 = str26.toLowerCase(locale2);
                            lowerCase6.getClass();
                            if (list4.contains(lowerCase6)) {
                                str13 = Build.ID;
                                str13.getClass();
                                if (!y27.t(str13, "TP1A", true)) {
                                    str13.getClass();
                                    if (!y27.t(str13, "TD1A", true)) {
                                        if (str27.equalsIgnoreCase("Redmi")) {
                                            z17 = true;
                                        } else {
                                            str12 = Build.BRAND;
                                            str12.getClass();
                                            if (str12.equalsIgnoreCase("Redmi")) {
                                                z17 = true;
                                            } else {
                                                z17 = false;
                                            }
                                        }
                                        if (str27.equalsIgnoreCase("Xiaomi")) {
                                            z18 = true;
                                        } else {
                                            str11 = Build.BRAND;
                                            str11.getClass();
                                            if (str11.equalsIgnoreCase("Xiaomi")) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                        }
                                        if (z17 || z18) {
                                            str10 = Build.ID;
                                            str10.getClass();
                                            if (!y27.t(str10, "TKQ1", true)) {
                                                str10.getClass();
                                                if (y27.t(str10, "TP1A", true)) {
                                                    list5 = InvalidVideoProfilesQuirk.c;
                                                    lowerCase7 = str26.toLowerCase(locale2);
                                                    lowerCase7.getClass();
                                                    if (list5.contains(lowerCase7)) {
                                                        list6 = InvalidVideoProfilesQuirk.b;
                                                        lowerCase8 = str26.toLowerCase(locale2);
                                                        lowerCase8.getClass();
                                                        if (list6.contains(lowerCase8)) {
                                                        }
                                                        z8 = false;
                                                    } else {
                                                        list6 = InvalidVideoProfilesQuirk.b;
                                                        lowerCase8 = str26.toLowerCase(locale2);
                                                        lowerCase8.getClass();
                                                        if (list6.contains(lowerCase8)) {
                                                        }
                                                        z8 = false;
                                                    }
                                                }
                                            }
                                        } else {
                                            list5 = InvalidVideoProfilesQuirk.c;
                                            lowerCase7 = str26.toLowerCase(locale2);
                                            lowerCase7.getClass();
                                            if (list5.contains(lowerCase7)) {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            } else {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (str27.equalsIgnoreCase("Redmi")) {
                                    str12 = Build.BRAND;
                                    str12.getClass();
                                    if (str12.equalsIgnoreCase("Redmi")) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                } else {
                                    z17 = true;
                                }
                                if (str27.equalsIgnoreCase("Xiaomi")) {
                                    str11 = Build.BRAND;
                                    str11.getClass();
                                    if (str11.equalsIgnoreCase("Xiaomi")) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                } else {
                                    z18 = true;
                                }
                                if (z17 || z18) {
                                    str10 = Build.ID;
                                    str10.getClass();
                                    if (!y27.t(str10, "TKQ1", true)) {
                                        str10.getClass();
                                        if (y27.t(str10, "TP1A", true)) {
                                            list5 = InvalidVideoProfilesQuirk.c;
                                            lowerCase7 = str26.toLowerCase(locale2);
                                            lowerCase7.getClass();
                                            if (list5.contains(lowerCase7)) {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            } else {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            }
                                        }
                                    }
                                } else {
                                    list5 = InvalidVideoProfilesQuirk.c;
                                    lowerCase7 = str26.toLowerCase(locale2);
                                    lowerCase7.getClass();
                                    if (list5.contains(lowerCase7)) {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    } else {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    }
                                }
                            }
                        }
                        if (zy5Var3.a(InvalidVideoProfilesQuirk.class, z8)) {
                            arrayList3.add(new InvalidVideoProfilesQuirk());
                        }
                        if (hv9.c()) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (zy5Var3.a(ExcludedSupportedSizesQuirk.class, z9)) {
                            arrayList3.add(new ExcludedSupportedSizesQuirk());
                        }
                        LinkedHashMap linkedHashMap = ExtraCroppingQuirk.a;
                        if (zy5Var3.a(ExtraCroppingQuirk.class, qw9.b())) {
                            arrayList3.add(new ExtraCroppingQuirk());
                        }
                        if (!str27.equalsIgnoreCase("Motorola")) {
                            str9 = Build.BRAND;
                            str9.getClass();
                            if (!str9.equalsIgnoreCase("Motorola")) {
                                z10 = false;
                            } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (zy5Var3.a(ExtraSupportedOutputSizeQuirk.class, z10)) {
                            arrayList3.add(new ExtraSupportedOutputSizeQuirk());
                        }
                        v47 v47Var = ExtraSupportedSurfaceCombinationsQuirk.a;
                        str2 = Build.DEVICE;
                        if ("heroqltevzw".equalsIgnoreCase(str2)) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        if (zy5Var3.a(ExtraSupportedSurfaceCombinationsQuirk.class, z11)) {
                            arrayList3.add(new ExtraSupportedSurfaceCombinationsQuirk());
                        }
                        int i3 = Nexus4AndroidLTargetAspectRatioQuirk.a;
                        if (!str27.equalsIgnoreCase("Google")) {
                            String str28 = Build.BRAND;
                            str28.getClass();
                            str28.equalsIgnoreCase("Google");
                        }
                        if (zy5Var3.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                            arrayList3.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                        }
                        List list9 = PreviewPixelHDRnetQuirk.a;
                        if (str27.equalsIgnoreCase("Google")) {
                            list = PreviewPixelHDRnetQuirk.a;
                            str2.getClass();
                            Locale locale4 = Locale.getDefault();
                            locale4.getClass();
                            lowerCase3 = str2.toLowerCase(locale4);
                            lowerCase3.getClass();
                            if (list.contains(lowerCase3)) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                        } else {
                            str8 = Build.BRAND;
                            str8.getClass();
                            if (str8.equalsIgnoreCase("Google")) {
                                list = PreviewPixelHDRnetQuirk.a;
                                str2.getClass();
                                Locale locale5 = Locale.getDefault();
                                locale5.getClass();
                                lowerCase3 = str2.toLowerCase(locale5);
                                lowerCase3.getClass();
                                if (list.contains(lowerCase3)) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                            } else {
                                z12 = false;
                            }
                        }
                        if (zy5Var3.a(PreviewPixelHDRnetQuirk.class, z12)) {
                            arrayList3.add(new PreviewPixelHDRnetQuirk());
                        }
                        if (!str27.equalsIgnoreCase("Huawei")) {
                            str7 = Build.BRAND;
                            str7.getClass();
                            if (!str7.equalsIgnoreCase("Huawei")) {
                                z13 = false;
                            } else if ("mha-l29".equalsIgnoreCase(str26)) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                        } else if ("mha-l29".equalsIgnoreCase(str26)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (zy5Var3.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z13)) {
                            arrayList3.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                        }
                        if (str27.equalsIgnoreCase("Samsung")) {
                            upperCase = str26.toUpperCase(locale2);
                            upperCase.getClass();
                            if (y27.t(upperCase, "SM-A716", false)) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        } else {
                            str6 = Build.BRAND;
                            str6.getClass();
                            if (str6.equalsIgnoreCase("Samsung")) {
                                upperCase = str26.toUpperCase(locale2);
                                upperCase.getClass();
                                if (y27.t(upperCase, "SM-A716", false)) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                            } else {
                                z14 = false;
                            }
                        }
                        if (zy5Var3.a(StillCaptureFlashStopRepeatingQuirk.class, z14)) {
                            arrayList3.add(new StillCaptureFlashStopRepeatingQuirk());
                        }
                        list2 = TorchIsClosedAfterImageCapturingQuirk.a;
                        lowerCase4 = str26.toLowerCase(locale2);
                        lowerCase4.getClass();
                        if (zy5Var3.a(TorchIsClosedAfterImageCapturingQuirk.class, list2.contains(lowerCase4))) {
                            arrayList3.add(new TorchIsClosedAfterImageCapturingQuirk());
                        }
                        List list10 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                        if (str27.equalsIgnoreCase("Samsung")) {
                            list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                            String str29 = Build.HARDWARE;
                            str29.getClass();
                            Locale locale6 = Locale.getDefault();
                            locale6.getClass();
                            lowerCase5 = str29.toLowerCase(locale6);
                            lowerCase5.getClass();
                            if (list3.contains(lowerCase5)) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                        } else {
                            str5 = Build.BRAND;
                            str5.getClass();
                            if (str5.equalsIgnoreCase("Samsung")) {
                                list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                                String str210 = Build.HARDWARE;
                                str210.getClass();
                                Locale locale7 = Locale.getDefault();
                                locale7.getClass();
                                lowerCase5 = str210.toLowerCase(locale7);
                                lowerCase5.getClass();
                                if (list3.contains(lowerCase5)) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                            } else {
                                z15 = false;
                            }
                        }
                        if (zy5Var3.a(androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.class, z15)) {
                            arrayList3.add(new androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk());
                        }
                        if (zy5Var3.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                            arrayList3.add(new CaptureSessionOnClosedNotCalledQuirk());
                        }
                        List list11 = ZslDisablerQuirk.a;
                        if (str27.equalsIgnoreCase("Samsung")) {
                            if (w59.c(ZslDisablerQuirk.a)) {
                                if (!str27.equalsIgnoreCase("Xiaomi")) {
                                    str3 = Build.BRAND;
                                    str3.getClass();
                                    if (str3.equalsIgnoreCase("Xiaomi")) {
                                        if (w59.c(ZslDisablerQuirk.b)) {
                                        }
                                    }
                                } else if (w59.c(ZslDisablerQuirk.b)) {
                                }
                                z16 = false;
                            }
                            if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                                arrayList3.add(new ZslDisablerQuirk());
                            }
                            map = SmallDisplaySizeQuirk.a;
                            upperCase2 = str26.toUpperCase(locale2);
                            upperCase2.getClass();
                            if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                                arrayList3.add(new SmallDisplaySizeQuirk());
                            }
                            if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                                arrayList3.add(PreviewUnderExposureQuirk.a);
                            }
                            xc2.a = new cz5(arrayList3);
                            cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                            return;
                        }
                        str4 = Build.BRAND;
                        str4.getClass();
                        if (!str4.equalsIgnoreCase("Samsung")) {
                            if (!str27.equalsIgnoreCase("Xiaomi")) {
                                str3 = Build.BRAND;
                                str3.getClass();
                                if (str3.equalsIgnoreCase("Xiaomi")) {
                                    if (w59.c(ZslDisablerQuirk.b)) {
                                    }
                                }
                            } else if (w59.c(ZslDisablerQuirk.b)) {
                            }
                            z16 = false;
                        } else if (w59.c(ZslDisablerQuirk.a)) {
                            if (!str27.equalsIgnoreCase("Xiaomi")) {
                                str3 = Build.BRAND;
                                str3.getClass();
                                if (str3.equalsIgnoreCase("Xiaomi")) {
                                    if (w59.c(ZslDisablerQuirk.b)) {
                                    }
                                }
                            } else if (w59.c(ZslDisablerQuirk.b)) {
                            }
                            z16 = false;
                        }
                        if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                            arrayList3.add(new ZslDisablerQuirk());
                        }
                        map = SmallDisplaySizeQuirk.a;
                        upperCase2 = str26.toUpperCase(locale2);
                        upperCase2.getClass();
                        if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                            arrayList3.add(new SmallDisplaySizeQuirk());
                        }
                        if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                            arrayList3.add(PreviewUnderExposureQuirk.a);
                        }
                        xc2.a = new cz5(arrayList3);
                        cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                        return;
                        z16 = true;
                        if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                            arrayList3.add(new ZslDisablerQuirk());
                        }
                        map = SmallDisplaySizeQuirk.a;
                        upperCase2 = str26.toUpperCase(locale2);
                        upperCase2.getClass();
                        if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                            arrayList3.add(new SmallDisplaySizeQuirk());
                        }
                        if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                            arrayList3.add(PreviewUnderExposureQuirk.a);
                        }
                        xc2.a = new cz5(arrayList3);
                        cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                        return;
                    }
                    str14 = Build.BRAND;
                    str14.getClass();
                    if (str14.equalsIgnoreCase("Samsung")) {
                        str = Build.ID;
                        str.getClass();
                        if (y27.t(str, "TP1A", true)) {
                            list4 = InvalidVideoProfilesQuirk.a;
                            lowerCase6 = str26.toLowerCase(locale2);
                            lowerCase6.getClass();
                            if (list4.contains(lowerCase6)) {
                                str13 = Build.ID;
                                str13.getClass();
                                if (!y27.t(str13, "TP1A", true)) {
                                    str13.getClass();
                                    if (!y27.t(str13, "TD1A", true)) {
                                        if (str27.equalsIgnoreCase("Redmi")) {
                                            str12 = Build.BRAND;
                                            str12.getClass();
                                            if (str12.equalsIgnoreCase("Redmi")) {
                                                z17 = true;
                                            } else {
                                                z17 = false;
                                            }
                                        } else {
                                            z17 = true;
                                        }
                                        if (str27.equalsIgnoreCase("Xiaomi")) {
                                            str11 = Build.BRAND;
                                            str11.getClass();
                                            if (str11.equalsIgnoreCase("Xiaomi")) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                        } else {
                                            z18 = true;
                                        }
                                        if (z17 || z18) {
                                            str10 = Build.ID;
                                            str10.getClass();
                                            if (!y27.t(str10, "TKQ1", true)) {
                                                str10.getClass();
                                                if (y27.t(str10, "TP1A", true)) {
                                                    list5 = InvalidVideoProfilesQuirk.c;
                                                    lowerCase7 = str26.toLowerCase(locale2);
                                                    lowerCase7.getClass();
                                                    if (list5.contains(lowerCase7)) {
                                                        list6 = InvalidVideoProfilesQuirk.b;
                                                        lowerCase8 = str26.toLowerCase(locale2);
                                                        lowerCase8.getClass();
                                                        if (list6.contains(lowerCase8)) {
                                                        }
                                                        z8 = false;
                                                    } else {
                                                        list6 = InvalidVideoProfilesQuirk.b;
                                                        lowerCase8 = str26.toLowerCase(locale2);
                                                        lowerCase8.getClass();
                                                        if (list6.contains(lowerCase8)) {
                                                        }
                                                        z8 = false;
                                                    }
                                                }
                                            }
                                        } else {
                                            list5 = InvalidVideoProfilesQuirk.c;
                                            lowerCase7 = str26.toLowerCase(locale2);
                                            lowerCase7.getClass();
                                            if (list5.contains(lowerCase7)) {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            } else {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (str27.equalsIgnoreCase("Redmi")) {
                                    str12 = Build.BRAND;
                                    str12.getClass();
                                    if (str12.equalsIgnoreCase("Redmi")) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                } else {
                                    z17 = true;
                                }
                                if (str27.equalsIgnoreCase("Xiaomi")) {
                                    str11 = Build.BRAND;
                                    str11.getClass();
                                    if (str11.equalsIgnoreCase("Xiaomi")) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                } else {
                                    z18 = true;
                                }
                                if (z17 || z18) {
                                    str10 = Build.ID;
                                    str10.getClass();
                                    if (!y27.t(str10, "TKQ1", true)) {
                                        str10.getClass();
                                        if (y27.t(str10, "TP1A", true)) {
                                            list5 = InvalidVideoProfilesQuirk.c;
                                            lowerCase7 = str26.toLowerCase(locale2);
                                            lowerCase7.getClass();
                                            if (list5.contains(lowerCase7)) {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            } else {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            }
                                        }
                                    }
                                } else {
                                    list5 = InvalidVideoProfilesQuirk.c;
                                    lowerCase7 = str26.toLowerCase(locale2);
                                    lowerCase7.getClass();
                                    if (list5.contains(lowerCase7)) {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    } else {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    }
                                }
                            }
                        }
                    } else {
                        list4 = InvalidVideoProfilesQuirk.a;
                        lowerCase6 = str26.toLowerCase(locale2);
                        lowerCase6.getClass();
                        if (list4.contains(lowerCase6)) {
                            str13 = Build.ID;
                            str13.getClass();
                            if (!y27.t(str13, "TP1A", true)) {
                                str13.getClass();
                                if (!y27.t(str13, "TD1A", true)) {
                                    if (str27.equalsIgnoreCase("Redmi")) {
                                        str12 = Build.BRAND;
                                        str12.getClass();
                                        if (str12.equalsIgnoreCase("Redmi")) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                    } else {
                                        z17 = true;
                                    }
                                    if (str27.equalsIgnoreCase("Xiaomi")) {
                                        str11 = Build.BRAND;
                                        str11.getClass();
                                        if (str11.equalsIgnoreCase("Xiaomi")) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                    } else {
                                        z18 = true;
                                    }
                                    if (z17 || z18) {
                                        str10 = Build.ID;
                                        str10.getClass();
                                        if (!y27.t(str10, "TKQ1", true)) {
                                            str10.getClass();
                                            if (y27.t(str10, "TP1A", true)) {
                                                list5 = InvalidVideoProfilesQuirk.c;
                                                lowerCase7 = str26.toLowerCase(locale2);
                                                lowerCase7.getClass();
                                                if (list5.contains(lowerCase7)) {
                                                    list6 = InvalidVideoProfilesQuirk.b;
                                                    lowerCase8 = str26.toLowerCase(locale2);
                                                    lowerCase8.getClass();
                                                    if (list6.contains(lowerCase8)) {
                                                    }
                                                    z8 = false;
                                                } else {
                                                    list6 = InvalidVideoProfilesQuirk.b;
                                                    lowerCase8 = str26.toLowerCase(locale2);
                                                    lowerCase8.getClass();
                                                    if (list6.contains(lowerCase8)) {
                                                    }
                                                    z8 = false;
                                                }
                                            }
                                        }
                                    } else {
                                        list5 = InvalidVideoProfilesQuirk.c;
                                        lowerCase7 = str26.toLowerCase(locale2);
                                        lowerCase7.getClass();
                                        if (list5.contains(lowerCase7)) {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        } else {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (str27.equalsIgnoreCase("Redmi")) {
                                str12 = Build.BRAND;
                                str12.getClass();
                                if (str12.equalsIgnoreCase("Redmi")) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                            } else {
                                z17 = true;
                            }
                            if (str27.equalsIgnoreCase("Xiaomi")) {
                                str11 = Build.BRAND;
                                str11.getClass();
                                if (str11.equalsIgnoreCase("Xiaomi")) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                            } else {
                                z18 = true;
                            }
                            if (z17 || z18) {
                                str10 = Build.ID;
                                str10.getClass();
                                if (!y27.t(str10, "TKQ1", true)) {
                                    str10.getClass();
                                    if (y27.t(str10, "TP1A", true)) {
                                        list5 = InvalidVideoProfilesQuirk.c;
                                        lowerCase7 = str26.toLowerCase(locale2);
                                        lowerCase7.getClass();
                                        if (list5.contains(lowerCase7)) {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        } else {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        }
                                    }
                                }
                            } else {
                                list5 = InvalidVideoProfilesQuirk.c;
                                lowerCase7 = str26.toLowerCase(locale2);
                                lowerCase7.getClass();
                                if (list5.contains(lowerCase7)) {
                                    list6 = InvalidVideoProfilesQuirk.b;
                                    lowerCase8 = str26.toLowerCase(locale2);
                                    lowerCase8.getClass();
                                    if (list6.contains(lowerCase8)) {
                                    }
                                    z8 = false;
                                } else {
                                    list6 = InvalidVideoProfilesQuirk.b;
                                    lowerCase8 = str26.toLowerCase(locale2);
                                    lowerCase8.getClass();
                                    if (list6.contains(lowerCase8)) {
                                    }
                                    z8 = false;
                                }
                            }
                        }
                    }
                    if (zy5Var3.a(InvalidVideoProfilesQuirk.class, z8)) {
                        arrayList3.add(new InvalidVideoProfilesQuirk());
                    }
                    if (hv9.c()) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (zy5Var3.a(ExcludedSupportedSizesQuirk.class, z9)) {
                        arrayList3.add(new ExcludedSupportedSizesQuirk());
                    }
                    LinkedHashMap linkedHashMap2 = ExtraCroppingQuirk.a;
                    if (zy5Var3.a(ExtraCroppingQuirk.class, qw9.b())) {
                        arrayList3.add(new ExtraCroppingQuirk());
                    }
                    if (!str27.equalsIgnoreCase("Motorola")) {
                        str9 = Build.BRAND;
                        str9.getClass();
                        if (!str9.equalsIgnoreCase("Motorola")) {
                            z10 = false;
                        } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (zy5Var3.a(ExtraSupportedOutputSizeQuirk.class, z10)) {
                        arrayList3.add(new ExtraSupportedOutputSizeQuirk());
                    }
                    v47 v47Var2 = ExtraSupportedSurfaceCombinationsQuirk.a;
                    str2 = Build.DEVICE;
                    if ("heroqltevzw".equalsIgnoreCase(str2)) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (zy5Var3.a(ExtraSupportedSurfaceCombinationsQuirk.class, z11)) {
                        arrayList3.add(new ExtraSupportedSurfaceCombinationsQuirk());
                    }
                    int i4 = Nexus4AndroidLTargetAspectRatioQuirk.a;
                    if (!str27.equalsIgnoreCase("Google")) {
                        String str211 = Build.BRAND;
                        str211.getClass();
                        str211.equalsIgnoreCase("Google");
                    }
                    if (zy5Var3.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                        arrayList3.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                    }
                    List list12 = PreviewPixelHDRnetQuirk.a;
                    if (str27.equalsIgnoreCase("Google")) {
                        str8 = Build.BRAND;
                        str8.getClass();
                        if (str8.equalsIgnoreCase("Google")) {
                            list = PreviewPixelHDRnetQuirk.a;
                            str2.getClass();
                            Locale locale8 = Locale.getDefault();
                            locale8.getClass();
                            lowerCase3 = str2.toLowerCase(locale8);
                            lowerCase3.getClass();
                            if (list.contains(lowerCase3)) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                        } else {
                            z12 = false;
                        }
                    } else {
                        list = PreviewPixelHDRnetQuirk.a;
                        str2.getClass();
                        Locale locale9 = Locale.getDefault();
                        locale9.getClass();
                        lowerCase3 = str2.toLowerCase(locale9);
                        lowerCase3.getClass();
                        if (list.contains(lowerCase3)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    }
                    if (zy5Var3.a(PreviewPixelHDRnetQuirk.class, z12)) {
                        arrayList3.add(new PreviewPixelHDRnetQuirk());
                    }
                    if (!str27.equalsIgnoreCase("Huawei")) {
                        str7 = Build.BRAND;
                        str7.getClass();
                        if (!str7.equalsIgnoreCase("Huawei")) {
                            z13 = false;
                        } else if ("mha-l29".equalsIgnoreCase(str26)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                    } else if ("mha-l29".equalsIgnoreCase(str26)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (zy5Var3.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z13)) {
                        arrayList3.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                    }
                    if (str27.equalsIgnoreCase("Samsung")) {
                        str6 = Build.BRAND;
                        str6.getClass();
                        if (str6.equalsIgnoreCase("Samsung")) {
                            upperCase = str26.toUpperCase(locale2);
                            upperCase.getClass();
                            if (y27.t(upperCase, "SM-A716", false)) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        } else {
                            z14 = false;
                        }
                    } else {
                        upperCase = str26.toUpperCase(locale2);
                        upperCase.getClass();
                        if (y27.t(upperCase, "SM-A716", false)) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    }
                    if (zy5Var3.a(StillCaptureFlashStopRepeatingQuirk.class, z14)) {
                        arrayList3.add(new StillCaptureFlashStopRepeatingQuirk());
                    }
                    list2 = TorchIsClosedAfterImageCapturingQuirk.a;
                    lowerCase4 = str26.toLowerCase(locale2);
                    lowerCase4.getClass();
                    if (zy5Var3.a(TorchIsClosedAfterImageCapturingQuirk.class, list2.contains(lowerCase4))) {
                        arrayList3.add(new TorchIsClosedAfterImageCapturingQuirk());
                    }
                    List list13 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                    if (str27.equalsIgnoreCase("Samsung")) {
                        str5 = Build.BRAND;
                        str5.getClass();
                        if (str5.equalsIgnoreCase("Samsung")) {
                            list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                            String str212 = Build.HARDWARE;
                            str212.getClass();
                            Locale locale10 = Locale.getDefault();
                            locale10.getClass();
                            lowerCase5 = str212.toLowerCase(locale10);
                            lowerCase5.getClass();
                            if (list3.contains(lowerCase5)) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                        } else {
                            z15 = false;
                        }
                    } else {
                        list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                        String str213 = Build.HARDWARE;
                        str213.getClass();
                        Locale locale11 = Locale.getDefault();
                        locale11.getClass();
                        lowerCase5 = str213.toLowerCase(locale11);
                        lowerCase5.getClass();
                        if (list3.contains(lowerCase5)) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    }
                    if (zy5Var3.a(androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.class, z15)) {
                        arrayList3.add(new androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk());
                    }
                    if (zy5Var3.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                        arrayList3.add(new CaptureSessionOnClosedNotCalledQuirk());
                    }
                    List list14 = ZslDisablerQuirk.a;
                    if (str27.equalsIgnoreCase("Samsung")) {
                        if (w59.c(ZslDisablerQuirk.a)) {
                            if (!str27.equalsIgnoreCase("Xiaomi")) {
                                str3 = Build.BRAND;
                                str3.getClass();
                                if (str3.equalsIgnoreCase("Xiaomi")) {
                                    if (w59.c(ZslDisablerQuirk.b)) {
                                    }
                                }
                            } else if (w59.c(ZslDisablerQuirk.b)) {
                            }
                            z16 = false;
                        }
                        if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                            arrayList3.add(new ZslDisablerQuirk());
                        }
                        map = SmallDisplaySizeQuirk.a;
                        upperCase2 = str26.toUpperCase(locale2);
                        upperCase2.getClass();
                        if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                            arrayList3.add(new SmallDisplaySizeQuirk());
                        }
                        if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                            arrayList3.add(PreviewUnderExposureQuirk.a);
                        }
                        xc2.a = new cz5(arrayList3);
                        cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                        return;
                    }
                    str4 = Build.BRAND;
                    str4.getClass();
                    if (!str4.equalsIgnoreCase("Samsung")) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    } else if (w59.c(ZslDisablerQuirk.a)) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    }
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                    z16 = true;
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                    z8 = true;
                    if (zy5Var3.a(InvalidVideoProfilesQuirk.class, z8)) {
                        arrayList3.add(new InvalidVideoProfilesQuirk());
                    }
                    if (hv9.c()) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (zy5Var3.a(ExcludedSupportedSizesQuirk.class, z9)) {
                        arrayList3.add(new ExcludedSupportedSizesQuirk());
                    }
                    LinkedHashMap linkedHashMap3 = ExtraCroppingQuirk.a;
                    if (zy5Var3.a(ExtraCroppingQuirk.class, qw9.b())) {
                        arrayList3.add(new ExtraCroppingQuirk());
                    }
                    if (!str27.equalsIgnoreCase("Motorola")) {
                        str9 = Build.BRAND;
                        str9.getClass();
                        if (!str9.equalsIgnoreCase("Motorola")) {
                            z10 = false;
                        } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (zy5Var3.a(ExtraSupportedOutputSizeQuirk.class, z10)) {
                        arrayList3.add(new ExtraSupportedOutputSizeQuirk());
                    }
                    v47 v47Var3 = ExtraSupportedSurfaceCombinationsQuirk.a;
                    str2 = Build.DEVICE;
                    if ("heroqltevzw".equalsIgnoreCase(str2)) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (zy5Var3.a(ExtraSupportedSurfaceCombinationsQuirk.class, z11)) {
                        arrayList3.add(new ExtraSupportedSurfaceCombinationsQuirk());
                    }
                    int i5 = Nexus4AndroidLTargetAspectRatioQuirk.a;
                    if (!str27.equalsIgnoreCase("Google")) {
                        String str214 = Build.BRAND;
                        str214.getClass();
                        str214.equalsIgnoreCase("Google");
                    }
                    if (zy5Var3.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                        arrayList3.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                    }
                    List list15 = PreviewPixelHDRnetQuirk.a;
                    if (str27.equalsIgnoreCase("Google")) {
                        str8 = Build.BRAND;
                        str8.getClass();
                        if (str8.equalsIgnoreCase("Google")) {
                            list = PreviewPixelHDRnetQuirk.a;
                            str2.getClass();
                            Locale locale12 = Locale.getDefault();
                            locale12.getClass();
                            lowerCase3 = str2.toLowerCase(locale12);
                            lowerCase3.getClass();
                            if (list.contains(lowerCase3)) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                        } else {
                            z12 = false;
                        }
                    } else {
                        list = PreviewPixelHDRnetQuirk.a;
                        str2.getClass();
                        Locale locale13 = Locale.getDefault();
                        locale13.getClass();
                        lowerCase3 = str2.toLowerCase(locale13);
                        lowerCase3.getClass();
                        if (list.contains(lowerCase3)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    }
                    if (zy5Var3.a(PreviewPixelHDRnetQuirk.class, z12)) {
                        arrayList3.add(new PreviewPixelHDRnetQuirk());
                    }
                    if (!str27.equalsIgnoreCase("Huawei")) {
                        str7 = Build.BRAND;
                        str7.getClass();
                        if (!str7.equalsIgnoreCase("Huawei")) {
                            z13 = false;
                        } else if ("mha-l29".equalsIgnoreCase(str26)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                    } else if ("mha-l29".equalsIgnoreCase(str26)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (zy5Var3.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z13)) {
                        arrayList3.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                    }
                    if (str27.equalsIgnoreCase("Samsung")) {
                        str6 = Build.BRAND;
                        str6.getClass();
                        if (str6.equalsIgnoreCase("Samsung")) {
                            upperCase = str26.toUpperCase(locale2);
                            upperCase.getClass();
                            if (y27.t(upperCase, "SM-A716", false)) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        } else {
                            z14 = false;
                        }
                    } else {
                        upperCase = str26.toUpperCase(locale2);
                        upperCase.getClass();
                        if (y27.t(upperCase, "SM-A716", false)) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    }
                    if (zy5Var3.a(StillCaptureFlashStopRepeatingQuirk.class, z14)) {
                        arrayList3.add(new StillCaptureFlashStopRepeatingQuirk());
                    }
                    list2 = TorchIsClosedAfterImageCapturingQuirk.a;
                    lowerCase4 = str26.toLowerCase(locale2);
                    lowerCase4.getClass();
                    if (zy5Var3.a(TorchIsClosedAfterImageCapturingQuirk.class, list2.contains(lowerCase4))) {
                        arrayList3.add(new TorchIsClosedAfterImageCapturingQuirk());
                    }
                    List list16 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                    if (str27.equalsIgnoreCase("Samsung")) {
                        str5 = Build.BRAND;
                        str5.getClass();
                        if (str5.equalsIgnoreCase("Samsung")) {
                            list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                            String str215 = Build.HARDWARE;
                            str215.getClass();
                            Locale locale14 = Locale.getDefault();
                            locale14.getClass();
                            lowerCase5 = str215.toLowerCase(locale14);
                            lowerCase5.getClass();
                            if (list3.contains(lowerCase5)) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                        } else {
                            z15 = false;
                        }
                    } else {
                        list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                        String str216 = Build.HARDWARE;
                        str216.getClass();
                        Locale locale15 = Locale.getDefault();
                        locale15.getClass();
                        lowerCase5 = str216.toLowerCase(locale15);
                        lowerCase5.getClass();
                        if (list3.contains(lowerCase5)) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    }
                    if (zy5Var3.a(androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.class, z15)) {
                        arrayList3.add(new androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk());
                    }
                    if (zy5Var3.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                        arrayList3.add(new CaptureSessionOnClosedNotCalledQuirk());
                    }
                    List list17 = ZslDisablerQuirk.a;
                    if (str27.equalsIgnoreCase("Samsung")) {
                        if (w59.c(ZslDisablerQuirk.a)) {
                            if (!str27.equalsIgnoreCase("Xiaomi")) {
                                str3 = Build.BRAND;
                                str3.getClass();
                                if (str3.equalsIgnoreCase("Xiaomi")) {
                                    if (w59.c(ZslDisablerQuirk.b)) {
                                    }
                                }
                            } else if (w59.c(ZslDisablerQuirk.b)) {
                            }
                            z16 = false;
                        }
                        if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                            arrayList3.add(new ZslDisablerQuirk());
                        }
                        map = SmallDisplaySizeQuirk.a;
                        upperCase2 = str26.toUpperCase(locale2);
                        upperCase2.getClass();
                        if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                            arrayList3.add(new SmallDisplaySizeQuirk());
                        }
                        if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                            arrayList3.add(PreviewUnderExposureQuirk.a);
                        }
                        xc2.a = new cz5(arrayList3);
                        cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                        return;
                    }
                    str4 = Build.BRAND;
                    str4.getClass();
                    if (!str4.equalsIgnoreCase("Samsung")) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    } else if (w59.c(ZslDisablerQuirk.a)) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    }
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                    z16 = true;
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                }
                String str30 = Build.BRAND;
                str30.getClass();
                if (str30.equalsIgnoreCase("Jio")) {
                    if (y27.t(str26, "LS1542QW", true)) {
                        if (!str27.equalsIgnoreCase("Samsung")) {
                            str19 = Build.BRAND;
                            str19.getClass();
                            if (!str19.equalsIgnoreCase("Samsung")) {
                                if (!str27.equalsIgnoreCase("Vivo")) {
                                    str18 = Build.BRAND;
                                    str18.getClass();
                                    if (str18.equalsIgnoreCase("Vivo")) {
                                        if (str26.equalsIgnoreCase("VIVO 2039")) {
                                        }
                                    }
                                } else if (str26.equalsIgnoreCase("VIVO 2039")) {
                                }
                                z4 = false;
                            } else if (y27.t(str26, "SM-A025", true) && !str26.equalsIgnoreCase("SM-S124DL")) {
                                if (!str27.equalsIgnoreCase("Vivo")) {
                                    str18 = Build.BRAND;
                                    str18.getClass();
                                    if (str18.equalsIgnoreCase("Vivo")) {
                                        if (str26.equalsIgnoreCase("VIVO 2039")) {
                                        }
                                    }
                                } else if (str26.equalsIgnoreCase("VIVO 2039")) {
                                }
                                z4 = false;
                            }
                        } else if (y27.t(str26, "SM-A025", true)) {
                        }
                    }
                } else if (!str27.equalsIgnoreCase("Samsung")) {
                    str19 = Build.BRAND;
                    str19.getClass();
                    if (!str19.equalsIgnoreCase("Samsung")) {
                        if (!str27.equalsIgnoreCase("Vivo")) {
                            str18 = Build.BRAND;
                            str18.getClass();
                            if (str18.equalsIgnoreCase("Vivo")) {
                                if (str26.equalsIgnoreCase("VIVO 2039")) {
                                }
                            }
                        } else if (str26.equalsIgnoreCase("VIVO 2039")) {
                        }
                        z4 = false;
                    } else if (y27.t(str26, "SM-A025", true)) {
                    }
                } else if (y27.t(str26, "SM-A025", true)) {
                }
                if (zy5Var3.a(ControlZoomRatioRangeAssertionErrorQuirk.class, z4)) {
                    arrayList3.add(new ControlZoomRatioRangeAssertionErrorQuirk());
                }
                boolean z110 = DisableAbortCapturesOnStopQuirk.a;
                if (str27.equalsIgnoreCase("Tecno")) {
                    str17 = Build.BRAND;
                    str17.getClass();
                    if (!str17.equalsIgnoreCase("Tecno") || str27.equalsIgnoreCase("Tecno-mobile") || str17.equalsIgnoreCase("Tecno-mobile") || DisableAbortCapturesOnStopQuirk.a || DisableAbortCapturesOnStopQuirk.b) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = true;
                }
                if (zy5Var3.a(DisableAbortCapturesOnStopQuirk.class, z5)) {
                    arrayList3.add(new DisableAbortCapturesOnStopQuirk());
                }
                if (str27.equalsIgnoreCase("Samsung")) {
                    str16 = Build.BRAND;
                    str16.getClass();
                    if (!str16.equalsIgnoreCase("Samsung") || str27.equalsIgnoreCase("Xiaomi") || str16.equalsIgnoreCase("Xiaomi")) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } else {
                    z6 = true;
                }
                if (zy5Var3.a(DisableAbortCapturesOnStopWithSessionProcessorQuirk.class, z6)) {
                    arrayList3.add(new DisableAbortCapturesOnStopWithSessionProcessorQuirk());
                }
                set = FlashAvailabilityBufferUnderflowQuirk.a;
                Locale locale16 = Locale.US;
                locale16.getClass();
                lowerCase = str27.toLowerCase(locale16);
                lowerCase.getClass();
                lowerCase2 = str26.toLowerCase(locale16);
                lowerCase2.getClass();
                if (zy5Var3.a(FlashAvailabilityBufferUnderflowQuirk.class, set.contains(new j03(lowerCase, lowerCase2)))) {
                    arrayList3.add(new FlashAvailabilityBufferUnderflowQuirk());
                }
                if (ImageCapturePixelHDRPlusQuirk.a.contains(str26)) {
                    z7 = false;
                } else {
                    if (!str27.equalsIgnoreCase("Google")) {
                        str15 = Build.BRAND;
                        str15.getClass();
                        if (!str15.equalsIgnoreCase("Google")) {
                            z7 = false;
                        }
                    }
                    z7 = true;
                }
                if (zy5Var3.a(ImageCapturePixelHDRPlusQuirk.class, z7)) {
                    arrayList3.add(new ImageCapturePixelHDRPlusQuirk());
                }
                List list18 = InvalidVideoProfilesQuirk.a;
                if (str27.equalsIgnoreCase("Samsung")) {
                    str = Build.ID;
                    str.getClass();
                    if (y27.t(str, "TP1A", true)) {
                        list4 = InvalidVideoProfilesQuirk.a;
                        lowerCase6 = str26.toLowerCase(locale2);
                        lowerCase6.getClass();
                        if (list4.contains(lowerCase6)) {
                            str13 = Build.ID;
                            str13.getClass();
                            if (!y27.t(str13, "TP1A", true)) {
                                str13.getClass();
                                if (!y27.t(str13, "TD1A", true)) {
                                    if (str27.equalsIgnoreCase("Redmi")) {
                                        str12 = Build.BRAND;
                                        str12.getClass();
                                        if (str12.equalsIgnoreCase("Redmi")) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                    } else {
                                        z17 = true;
                                    }
                                    if (str27.equalsIgnoreCase("Xiaomi")) {
                                        str11 = Build.BRAND;
                                        str11.getClass();
                                        if (str11.equalsIgnoreCase("Xiaomi")) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                    } else {
                                        z18 = true;
                                    }
                                    if (z17 || z18) {
                                        str10 = Build.ID;
                                        str10.getClass();
                                        if (!y27.t(str10, "TKQ1", true)) {
                                            str10.getClass();
                                            if (y27.t(str10, "TP1A", true)) {
                                                list5 = InvalidVideoProfilesQuirk.c;
                                                lowerCase7 = str26.toLowerCase(locale2);
                                                lowerCase7.getClass();
                                                if (list5.contains(lowerCase7)) {
                                                    list6 = InvalidVideoProfilesQuirk.b;
                                                    lowerCase8 = str26.toLowerCase(locale2);
                                                    lowerCase8.getClass();
                                                    if (list6.contains(lowerCase8)) {
                                                    }
                                                    z8 = false;
                                                } else {
                                                    list6 = InvalidVideoProfilesQuirk.b;
                                                    lowerCase8 = str26.toLowerCase(locale2);
                                                    lowerCase8.getClass();
                                                    if (list6.contains(lowerCase8)) {
                                                    }
                                                    z8 = false;
                                                }
                                            }
                                        }
                                    } else {
                                        list5 = InvalidVideoProfilesQuirk.c;
                                        lowerCase7 = str26.toLowerCase(locale2);
                                        lowerCase7.getClass();
                                        if (list5.contains(lowerCase7)) {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        } else {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (str27.equalsIgnoreCase("Redmi")) {
                                str12 = Build.BRAND;
                                str12.getClass();
                                if (str12.equalsIgnoreCase("Redmi")) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                            } else {
                                z17 = true;
                            }
                            if (str27.equalsIgnoreCase("Xiaomi")) {
                                str11 = Build.BRAND;
                                str11.getClass();
                                if (str11.equalsIgnoreCase("Xiaomi")) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                            } else {
                                z18 = true;
                            }
                            if (z17 || z18) {
                                str10 = Build.ID;
                                str10.getClass();
                                if (!y27.t(str10, "TKQ1", true)) {
                                    str10.getClass();
                                    if (y27.t(str10, "TP1A", true)) {
                                        list5 = InvalidVideoProfilesQuirk.c;
                                        lowerCase7 = str26.toLowerCase(locale2);
                                        lowerCase7.getClass();
                                        if (list5.contains(lowerCase7)) {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        } else {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        }
                                    }
                                }
                            } else {
                                list5 = InvalidVideoProfilesQuirk.c;
                                lowerCase7 = str26.toLowerCase(locale2);
                                lowerCase7.getClass();
                                if (list5.contains(lowerCase7)) {
                                    list6 = InvalidVideoProfilesQuirk.b;
                                    lowerCase8 = str26.toLowerCase(locale2);
                                    lowerCase8.getClass();
                                    if (list6.contains(lowerCase8)) {
                                    }
                                    z8 = false;
                                } else {
                                    list6 = InvalidVideoProfilesQuirk.b;
                                    lowerCase8 = str26.toLowerCase(locale2);
                                    lowerCase8.getClass();
                                    if (list6.contains(lowerCase8)) {
                                    }
                                    z8 = false;
                                }
                            }
                        }
                    }
                    if (zy5Var3.a(InvalidVideoProfilesQuirk.class, z8)) {
                        arrayList3.add(new InvalidVideoProfilesQuirk());
                    }
                    if (hv9.c()) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (zy5Var3.a(ExcludedSupportedSizesQuirk.class, z9)) {
                        arrayList3.add(new ExcludedSupportedSizesQuirk());
                    }
                    LinkedHashMap linkedHashMap4 = ExtraCroppingQuirk.a;
                    if (zy5Var3.a(ExtraCroppingQuirk.class, qw9.b())) {
                        arrayList3.add(new ExtraCroppingQuirk());
                    }
                    if (!str27.equalsIgnoreCase("Motorola")) {
                        str9 = Build.BRAND;
                        str9.getClass();
                        if (!str9.equalsIgnoreCase("Motorola")) {
                            z10 = false;
                        } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (zy5Var3.a(ExtraSupportedOutputSizeQuirk.class, z10)) {
                        arrayList3.add(new ExtraSupportedOutputSizeQuirk());
                    }
                    v47 v47Var4 = ExtraSupportedSurfaceCombinationsQuirk.a;
                    str2 = Build.DEVICE;
                    if ("heroqltevzw".equalsIgnoreCase(str2)) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (zy5Var3.a(ExtraSupportedSurfaceCombinationsQuirk.class, z11)) {
                        arrayList3.add(new ExtraSupportedSurfaceCombinationsQuirk());
                    }
                    int i6 = Nexus4AndroidLTargetAspectRatioQuirk.a;
                    if (!str27.equalsIgnoreCase("Google")) {
                        String str217 = Build.BRAND;
                        str217.getClass();
                        str217.equalsIgnoreCase("Google");
                    }
                    if (zy5Var3.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                        arrayList3.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                    }
                    List list19 = PreviewPixelHDRnetQuirk.a;
                    if (str27.equalsIgnoreCase("Google")) {
                        str8 = Build.BRAND;
                        str8.getClass();
                        if (str8.equalsIgnoreCase("Google")) {
                            list = PreviewPixelHDRnetQuirk.a;
                            str2.getClass();
                            Locale locale17 = Locale.getDefault();
                            locale17.getClass();
                            lowerCase3 = str2.toLowerCase(locale17);
                            lowerCase3.getClass();
                            if (list.contains(lowerCase3)) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                        } else {
                            z12 = false;
                        }
                    } else {
                        list = PreviewPixelHDRnetQuirk.a;
                        str2.getClass();
                        Locale locale18 = Locale.getDefault();
                        locale18.getClass();
                        lowerCase3 = str2.toLowerCase(locale18);
                        lowerCase3.getClass();
                        if (list.contains(lowerCase3)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    }
                    if (zy5Var3.a(PreviewPixelHDRnetQuirk.class, z12)) {
                        arrayList3.add(new PreviewPixelHDRnetQuirk());
                    }
                    if (!str27.equalsIgnoreCase("Huawei")) {
                        str7 = Build.BRAND;
                        str7.getClass();
                        if (!str7.equalsIgnoreCase("Huawei")) {
                            z13 = false;
                        } else if ("mha-l29".equalsIgnoreCase(str26)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                    } else if ("mha-l29".equalsIgnoreCase(str26)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (zy5Var3.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z13)) {
                        arrayList3.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                    }
                    if (str27.equalsIgnoreCase("Samsung")) {
                        str6 = Build.BRAND;
                        str6.getClass();
                        if (str6.equalsIgnoreCase("Samsung")) {
                            upperCase = str26.toUpperCase(locale2);
                            upperCase.getClass();
                            if (y27.t(upperCase, "SM-A716", false)) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        } else {
                            z14 = false;
                        }
                    } else {
                        upperCase = str26.toUpperCase(locale2);
                        upperCase.getClass();
                        if (y27.t(upperCase, "SM-A716", false)) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    }
                    if (zy5Var3.a(StillCaptureFlashStopRepeatingQuirk.class, z14)) {
                        arrayList3.add(new StillCaptureFlashStopRepeatingQuirk());
                    }
                    list2 = TorchIsClosedAfterImageCapturingQuirk.a;
                    lowerCase4 = str26.toLowerCase(locale2);
                    lowerCase4.getClass();
                    if (zy5Var3.a(TorchIsClosedAfterImageCapturingQuirk.class, list2.contains(lowerCase4))) {
                        arrayList3.add(new TorchIsClosedAfterImageCapturingQuirk());
                    }
                    List list110 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                    if (str27.equalsIgnoreCase("Samsung")) {
                        str5 = Build.BRAND;
                        str5.getClass();
                        if (str5.equalsIgnoreCase("Samsung")) {
                            list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                            String str218 = Build.HARDWARE;
                            str218.getClass();
                            Locale locale19 = Locale.getDefault();
                            locale19.getClass();
                            lowerCase5 = str218.toLowerCase(locale19);
                            lowerCase5.getClass();
                            if (list3.contains(lowerCase5)) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                        } else {
                            z15 = false;
                        }
                    } else {
                        list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                        String str219 = Build.HARDWARE;
                        str219.getClass();
                        Locale locale110 = Locale.getDefault();
                        locale110.getClass();
                        lowerCase5 = str219.toLowerCase(locale110);
                        lowerCase5.getClass();
                        if (list3.contains(lowerCase5)) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    }
                    if (zy5Var3.a(androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.class, z15)) {
                        arrayList3.add(new androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk());
                    }
                    if (zy5Var3.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                        arrayList3.add(new CaptureSessionOnClosedNotCalledQuirk());
                    }
                    List list111 = ZslDisablerQuirk.a;
                    if (str27.equalsIgnoreCase("Samsung")) {
                        if (w59.c(ZslDisablerQuirk.a)) {
                            if (!str27.equalsIgnoreCase("Xiaomi")) {
                                str3 = Build.BRAND;
                                str3.getClass();
                                if (str3.equalsIgnoreCase("Xiaomi")) {
                                    if (w59.c(ZslDisablerQuirk.b)) {
                                    }
                                }
                            } else if (w59.c(ZslDisablerQuirk.b)) {
                            }
                            z16 = false;
                        }
                        if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                            arrayList3.add(new ZslDisablerQuirk());
                        }
                        map = SmallDisplaySizeQuirk.a;
                        upperCase2 = str26.toUpperCase(locale2);
                        upperCase2.getClass();
                        if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                            arrayList3.add(new SmallDisplaySizeQuirk());
                        }
                        if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                            arrayList3.add(PreviewUnderExposureQuirk.a);
                        }
                        xc2.a = new cz5(arrayList3);
                        cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                        return;
                    }
                    str4 = Build.BRAND;
                    str4.getClass();
                    if (!str4.equalsIgnoreCase("Samsung")) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    } else if (w59.c(ZslDisablerQuirk.a)) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    }
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                    z16 = true;
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                }
                str14 = Build.BRAND;
                str14.getClass();
                if (str14.equalsIgnoreCase("Samsung")) {
                    str = Build.ID;
                    str.getClass();
                    if (y27.t(str, "TP1A", true)) {
                        list4 = InvalidVideoProfilesQuirk.a;
                        lowerCase6 = str26.toLowerCase(locale2);
                        lowerCase6.getClass();
                        if (list4.contains(lowerCase6)) {
                            str13 = Build.ID;
                            str13.getClass();
                            if (!y27.t(str13, "TP1A", true)) {
                                str13.getClass();
                                if (!y27.t(str13, "TD1A", true)) {
                                    if (str27.equalsIgnoreCase("Redmi")) {
                                        str12 = Build.BRAND;
                                        str12.getClass();
                                        if (str12.equalsIgnoreCase("Redmi")) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                    } else {
                                        z17 = true;
                                    }
                                    if (str27.equalsIgnoreCase("Xiaomi")) {
                                        str11 = Build.BRAND;
                                        str11.getClass();
                                        if (str11.equalsIgnoreCase("Xiaomi")) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                    } else {
                                        z18 = true;
                                    }
                                    if (z17 || z18) {
                                        str10 = Build.ID;
                                        str10.getClass();
                                        if (!y27.t(str10, "TKQ1", true)) {
                                            str10.getClass();
                                            if (y27.t(str10, "TP1A", true)) {
                                                list5 = InvalidVideoProfilesQuirk.c;
                                                lowerCase7 = str26.toLowerCase(locale2);
                                                lowerCase7.getClass();
                                                if (list5.contains(lowerCase7) || i2 != 33) {
                                                    list6 = InvalidVideoProfilesQuirk.b;
                                                    lowerCase8 = str26.toLowerCase(locale2);
                                                    lowerCase8.getClass();
                                                    if (list6.contains(lowerCase8) || i2 != 33) {
                                                        z8 = false;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        list5 = InvalidVideoProfilesQuirk.c;
                                        lowerCase7 = str26.toLowerCase(locale2);
                                        lowerCase7.getClass();
                                        if (list5.contains(lowerCase7)) {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        } else {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (str27.equalsIgnoreCase("Redmi")) {
                                str12 = Build.BRAND;
                                str12.getClass();
                                if (str12.equalsIgnoreCase("Redmi")) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                            } else {
                                z17 = true;
                            }
                            if (str27.equalsIgnoreCase("Xiaomi")) {
                                str11 = Build.BRAND;
                                str11.getClass();
                                if (str11.equalsIgnoreCase("Xiaomi")) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                            } else {
                                z18 = true;
                            }
                            if (z17 || z18) {
                                str10 = Build.ID;
                                str10.getClass();
                                if (!y27.t(str10, "TKQ1", true)) {
                                    str10.getClass();
                                    if (y27.t(str10, "TP1A", true)) {
                                        list5 = InvalidVideoProfilesQuirk.c;
                                        lowerCase7 = str26.toLowerCase(locale2);
                                        lowerCase7.getClass();
                                        if (list5.contains(lowerCase7)) {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        } else {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        }
                                    }
                                }
                            } else {
                                list5 = InvalidVideoProfilesQuirk.c;
                                lowerCase7 = str26.toLowerCase(locale2);
                                lowerCase7.getClass();
                                if (list5.contains(lowerCase7)) {
                                    list6 = InvalidVideoProfilesQuirk.b;
                                    lowerCase8 = str26.toLowerCase(locale2);
                                    lowerCase8.getClass();
                                    if (list6.contains(lowerCase8)) {
                                    }
                                    z8 = false;
                                } else {
                                    list6 = InvalidVideoProfilesQuirk.b;
                                    lowerCase8 = str26.toLowerCase(locale2);
                                    lowerCase8.getClass();
                                    if (list6.contains(lowerCase8)) {
                                    }
                                    z8 = false;
                                }
                            }
                        }
                    }
                } else {
                    list4 = InvalidVideoProfilesQuirk.a;
                    lowerCase6 = str26.toLowerCase(locale2);
                    lowerCase6.getClass();
                    if (list4.contains(lowerCase6)) {
                        str13 = Build.ID;
                        str13.getClass();
                        if (!y27.t(str13, "TP1A", true)) {
                            str13.getClass();
                            if (!y27.t(str13, "TD1A", true)) {
                                if (str27.equalsIgnoreCase("Redmi")) {
                                    str12 = Build.BRAND;
                                    str12.getClass();
                                    if (str12.equalsIgnoreCase("Redmi")) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                } else {
                                    z17 = true;
                                }
                                if (str27.equalsIgnoreCase("Xiaomi")) {
                                    str11 = Build.BRAND;
                                    str11.getClass();
                                    if (str11.equalsIgnoreCase("Xiaomi")) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                } else {
                                    z18 = true;
                                }
                                if (z17 || z18) {
                                    str10 = Build.ID;
                                    str10.getClass();
                                    if (!y27.t(str10, "TKQ1", true)) {
                                        str10.getClass();
                                        if (y27.t(str10, "TP1A", true)) {
                                            list5 = InvalidVideoProfilesQuirk.c;
                                            lowerCase7 = str26.toLowerCase(locale2);
                                            lowerCase7.getClass();
                                            if (list5.contains(lowerCase7)) {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            } else {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            }
                                        }
                                    }
                                } else {
                                    list5 = InvalidVideoProfilesQuirk.c;
                                    lowerCase7 = str26.toLowerCase(locale2);
                                    lowerCase7.getClass();
                                    if (list5.contains(lowerCase7)) {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    } else {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    }
                                }
                            }
                        }
                    } else {
                        if (str27.equalsIgnoreCase("Redmi")) {
                            str12 = Build.BRAND;
                            str12.getClass();
                            if (str12.equalsIgnoreCase("Redmi")) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                        } else {
                            z17 = true;
                        }
                        if (str27.equalsIgnoreCase("Xiaomi")) {
                            str11 = Build.BRAND;
                            str11.getClass();
                            if (str11.equalsIgnoreCase("Xiaomi")) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                        } else {
                            z18 = true;
                        }
                        if (z17 || z18) {
                            str10 = Build.ID;
                            str10.getClass();
                            if (!y27.t(str10, "TKQ1", true)) {
                                str10.getClass();
                                if (y27.t(str10, "TP1A", true)) {
                                    list5 = InvalidVideoProfilesQuirk.c;
                                    lowerCase7 = str26.toLowerCase(locale2);
                                    lowerCase7.getClass();
                                    if (list5.contains(lowerCase7)) {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    } else {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    }
                                }
                            }
                        } else {
                            list5 = InvalidVideoProfilesQuirk.c;
                            lowerCase7 = str26.toLowerCase(locale2);
                            lowerCase7.getClass();
                            if (list5.contains(lowerCase7)) {
                                list6 = InvalidVideoProfilesQuirk.b;
                                lowerCase8 = str26.toLowerCase(locale2);
                                lowerCase8.getClass();
                                if (list6.contains(lowerCase8)) {
                                }
                                z8 = false;
                            } else {
                                list6 = InvalidVideoProfilesQuirk.b;
                                lowerCase8 = str26.toLowerCase(locale2);
                                lowerCase8.getClass();
                                if (list6.contains(lowerCase8)) {
                                }
                                z8 = false;
                            }
                        }
                    }
                }
                if (zy5Var3.a(InvalidVideoProfilesQuirk.class, z8)) {
                    arrayList3.add(new InvalidVideoProfilesQuirk());
                }
                if (hv9.c() || hv9.d() || hv9.a() || hv9.h() || hv9.g() || hv9.e() || hv9.f() || hv9.b() || hv9.i()) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (zy5Var3.a(ExcludedSupportedSizesQuirk.class, z9)) {
                    arrayList3.add(new ExcludedSupportedSizesQuirk());
                }
                LinkedHashMap linkedHashMap5 = ExtraCroppingQuirk.a;
                if (zy5Var3.a(ExtraCroppingQuirk.class, qw9.b())) {
                    arrayList3.add(new ExtraCroppingQuirk());
                }
                if (!str27.equalsIgnoreCase("Motorola")) {
                    str9 = Build.BRAND;
                    str9.getClass();
                    if (!str9.equalsIgnoreCase("Motorola")) {
                        z10 = false;
                    } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (zy5Var3.a(ExtraSupportedOutputSizeQuirk.class, z10)) {
                    arrayList3.add(new ExtraSupportedOutputSizeQuirk());
                }
                v47 v47Var5 = ExtraSupportedSurfaceCombinationsQuirk.a;
                str2 = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(str2) || "heroqltetmo".equalsIgnoreCase(str2) || sw9.b() || sw9.c()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (zy5Var3.a(ExtraSupportedSurfaceCombinationsQuirk.class, z11)) {
                    arrayList3.add(new ExtraSupportedSurfaceCombinationsQuirk());
                }
                int i7 = Nexus4AndroidLTargetAspectRatioQuirk.a;
                if (!str27.equalsIgnoreCase("Google")) {
                    String str2110 = Build.BRAND;
                    str2110.getClass();
                    str2110.equalsIgnoreCase("Google");
                }
                if (zy5Var3.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                    arrayList3.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                }
                List list112 = PreviewPixelHDRnetQuirk.a;
                if (str27.equalsIgnoreCase("Google")) {
                    str8 = Build.BRAND;
                    str8.getClass();
                    if (str8.equalsIgnoreCase("Google")) {
                        list = PreviewPixelHDRnetQuirk.a;
                        str2.getClass();
                        Locale locale111 = Locale.getDefault();
                        locale111.getClass();
                        lowerCase3 = str2.toLowerCase(locale111);
                        lowerCase3.getClass();
                        if (list.contains(lowerCase3)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    } else {
                        z12 = false;
                    }
                } else {
                    list = PreviewPixelHDRnetQuirk.a;
                    str2.getClass();
                    Locale locale112 = Locale.getDefault();
                    locale112.getClass();
                    lowerCase3 = str2.toLowerCase(locale112);
                    lowerCase3.getClass();
                    if (list.contains(lowerCase3)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
                if (zy5Var3.a(PreviewPixelHDRnetQuirk.class, z12)) {
                    arrayList3.add(new PreviewPixelHDRnetQuirk());
                }
                if (!str27.equalsIgnoreCase("Huawei")) {
                    str7 = Build.BRAND;
                    str7.getClass();
                    if (!str7.equalsIgnoreCase("Huawei")) {
                        z13 = false;
                    } else if ("mha-l29".equalsIgnoreCase(str26)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                } else if ("mha-l29".equalsIgnoreCase(str26)) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (zy5Var3.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z13)) {
                    arrayList3.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                }
                if (str27.equalsIgnoreCase("Samsung")) {
                    str6 = Build.BRAND;
                    str6.getClass();
                    if (str6.equalsIgnoreCase("Samsung")) {
                        upperCase = str26.toUpperCase(locale2);
                        upperCase.getClass();
                        if (y27.t(upperCase, "SM-A716", false)) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        z14 = false;
                    }
                } else {
                    upperCase = str26.toUpperCase(locale2);
                    upperCase.getClass();
                    if (y27.t(upperCase, "SM-A716", false)) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                }
                if (zy5Var3.a(StillCaptureFlashStopRepeatingQuirk.class, z14)) {
                    arrayList3.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                list2 = TorchIsClosedAfterImageCapturingQuirk.a;
                lowerCase4 = str26.toLowerCase(locale2);
                lowerCase4.getClass();
                if (zy5Var3.a(TorchIsClosedAfterImageCapturingQuirk.class, list2.contains(lowerCase4))) {
                    arrayList3.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                List list113 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                if (str27.equalsIgnoreCase("Samsung")) {
                    str5 = Build.BRAND;
                    str5.getClass();
                    if (str5.equalsIgnoreCase("Samsung")) {
                        list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                        String str2111 = Build.HARDWARE;
                        str2111.getClass();
                        Locale locale113 = Locale.getDefault();
                        locale113.getClass();
                        lowerCase5 = str2111.toLowerCase(locale113);
                        lowerCase5.getClass();
                        if (list3.contains(lowerCase5)) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    } else {
                        z15 = false;
                    }
                } else {
                    list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                    String str2112 = Build.HARDWARE;
                    str2112.getClass();
                    Locale locale114 = Locale.getDefault();
                    locale114.getClass();
                    lowerCase5 = str2112.toLowerCase(locale114);
                    lowerCase5.getClass();
                    if (list3.contains(lowerCase5)) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                if (zy5Var3.a(androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.class, z15)) {
                    arrayList3.add(new androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk());
                }
                if (zy5Var3.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList3.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                List list114 = ZslDisablerQuirk.a;
                if (str27.equalsIgnoreCase("Samsung")) {
                    if (w59.c(ZslDisablerQuirk.a)) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    }
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                }
                str4 = Build.BRAND;
                str4.getClass();
                if (!str4.equalsIgnoreCase("Samsung")) {
                    if (!str27.equalsIgnoreCase("Xiaomi")) {
                        str3 = Build.BRAND;
                        str3.getClass();
                        if (str3.equalsIgnoreCase("Xiaomi")) {
                            if (w59.c(ZslDisablerQuirk.b)) {
                            }
                        }
                    } else if (w59.c(ZslDisablerQuirk.b)) {
                    }
                    z16 = false;
                } else if (w59.c(ZslDisablerQuirk.a)) {
                    if (!str27.equalsIgnoreCase("Xiaomi")) {
                        str3 = Build.BRAND;
                        str3.getClass();
                        if (str3.equalsIgnoreCase("Xiaomi")) {
                            if (w59.c(ZslDisablerQuirk.b)) {
                            }
                        }
                    } else if (w59.c(ZslDisablerQuirk.b)) {
                    }
                    z16 = false;
                }
                if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                    arrayList3.add(new ZslDisablerQuirk());
                }
                map = SmallDisplaySizeQuirk.a;
                upperCase2 = str26.toUpperCase(locale2);
                upperCase2.getClass();
                if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                    arrayList3.add(new SmallDisplaySizeQuirk());
                }
                if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                    arrayList3.add(PreviewUnderExposureQuirk.a);
                }
                xc2.a = new cz5(arrayList3);
                cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                return;
                z16 = true;
                if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                    arrayList3.add(new ZslDisablerQuirk());
                }
                map = SmallDisplaySizeQuirk.a;
                upperCase2 = str26.toUpperCase(locale2);
                upperCase2.getClass();
                if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                    arrayList3.add(new SmallDisplaySizeQuirk());
                }
                if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                    arrayList3.add(PreviewUnderExposureQuirk.a);
                }
                xc2.a = new cz5(arrayList3);
                cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                return;
                z8 = true;
                if (zy5Var3.a(InvalidVideoProfilesQuirk.class, z8)) {
                    arrayList3.add(new InvalidVideoProfilesQuirk());
                }
                if (hv9.c()) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (zy5Var3.a(ExcludedSupportedSizesQuirk.class, z9)) {
                    arrayList3.add(new ExcludedSupportedSizesQuirk());
                }
                LinkedHashMap linkedHashMap6 = ExtraCroppingQuirk.a;
                if (zy5Var3.a(ExtraCroppingQuirk.class, qw9.b())) {
                    arrayList3.add(new ExtraCroppingQuirk());
                }
                if (!str27.equalsIgnoreCase("Motorola")) {
                    str9 = Build.BRAND;
                    str9.getClass();
                    if (!str9.equalsIgnoreCase("Motorola")) {
                        z10 = false;
                    } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (zy5Var3.a(ExtraSupportedOutputSizeQuirk.class, z10)) {
                    arrayList3.add(new ExtraSupportedOutputSizeQuirk());
                }
                v47 v47Var6 = ExtraSupportedSurfaceCombinationsQuirk.a;
                str2 = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(str2)) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (zy5Var3.a(ExtraSupportedSurfaceCombinationsQuirk.class, z11)) {
                    arrayList3.add(new ExtraSupportedSurfaceCombinationsQuirk());
                }
                int i8 = Nexus4AndroidLTargetAspectRatioQuirk.a;
                if (!str27.equalsIgnoreCase("Google")) {
                    String str2113 = Build.BRAND;
                    str2113.getClass();
                    str2113.equalsIgnoreCase("Google");
                }
                if (zy5Var3.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                    arrayList3.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                }
                List list115 = PreviewPixelHDRnetQuirk.a;
                if (str27.equalsIgnoreCase("Google")) {
                    str8 = Build.BRAND;
                    str8.getClass();
                    if (str8.equalsIgnoreCase("Google")) {
                        list = PreviewPixelHDRnetQuirk.a;
                        str2.getClass();
                        Locale locale115 = Locale.getDefault();
                        locale115.getClass();
                        lowerCase3 = str2.toLowerCase(locale115);
                        lowerCase3.getClass();
                        if (list.contains(lowerCase3)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    } else {
                        z12 = false;
                    }
                } else {
                    list = PreviewPixelHDRnetQuirk.a;
                    str2.getClass();
                    Locale locale116 = Locale.getDefault();
                    locale116.getClass();
                    lowerCase3 = str2.toLowerCase(locale116);
                    lowerCase3.getClass();
                    if (list.contains(lowerCase3)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
                if (zy5Var3.a(PreviewPixelHDRnetQuirk.class, z12)) {
                    arrayList3.add(new PreviewPixelHDRnetQuirk());
                }
                if (!str27.equalsIgnoreCase("Huawei")) {
                    str7 = Build.BRAND;
                    str7.getClass();
                    if (!str7.equalsIgnoreCase("Huawei")) {
                        z13 = false;
                    } else if ("mha-l29".equalsIgnoreCase(str26)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                } else if ("mha-l29".equalsIgnoreCase(str26)) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (zy5Var3.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z13)) {
                    arrayList3.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                }
                if (str27.equalsIgnoreCase("Samsung")) {
                    str6 = Build.BRAND;
                    str6.getClass();
                    if (str6.equalsIgnoreCase("Samsung")) {
                        upperCase = str26.toUpperCase(locale2);
                        upperCase.getClass();
                        if (y27.t(upperCase, "SM-A716", false)) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        z14 = false;
                    }
                } else {
                    upperCase = str26.toUpperCase(locale2);
                    upperCase.getClass();
                    if (y27.t(upperCase, "SM-A716", false)) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                }
                if (zy5Var3.a(StillCaptureFlashStopRepeatingQuirk.class, z14)) {
                    arrayList3.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                list2 = TorchIsClosedAfterImageCapturingQuirk.a;
                lowerCase4 = str26.toLowerCase(locale2);
                lowerCase4.getClass();
                if (zy5Var3.a(TorchIsClosedAfterImageCapturingQuirk.class, list2.contains(lowerCase4))) {
                    arrayList3.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                List list116 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                if (str27.equalsIgnoreCase("Samsung")) {
                    str5 = Build.BRAND;
                    str5.getClass();
                    if (str5.equalsIgnoreCase("Samsung")) {
                        list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                        String str2114 = Build.HARDWARE;
                        str2114.getClass();
                        Locale locale117 = Locale.getDefault();
                        locale117.getClass();
                        lowerCase5 = str2114.toLowerCase(locale117);
                        lowerCase5.getClass();
                        if (list3.contains(lowerCase5)) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    } else {
                        z15 = false;
                    }
                } else {
                    list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                    String str2115 = Build.HARDWARE;
                    str2115.getClass();
                    Locale locale118 = Locale.getDefault();
                    locale118.getClass();
                    lowerCase5 = str2115.toLowerCase(locale118);
                    lowerCase5.getClass();
                    if (list3.contains(lowerCase5)) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                if (zy5Var3.a(androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.class, z15)) {
                    arrayList3.add(new androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk());
                }
                if (zy5Var3.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList3.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                List list117 = ZslDisablerQuirk.a;
                if (str27.equalsIgnoreCase("Samsung")) {
                    if (w59.c(ZslDisablerQuirk.a)) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    }
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                }
                str4 = Build.BRAND;
                str4.getClass();
                if (!str4.equalsIgnoreCase("Samsung")) {
                    if (!str27.equalsIgnoreCase("Xiaomi")) {
                        str3 = Build.BRAND;
                        str3.getClass();
                        if (str3.equalsIgnoreCase("Xiaomi")) {
                            if (w59.c(ZslDisablerQuirk.b)) {
                            }
                        }
                    } else if (w59.c(ZslDisablerQuirk.b)) {
                    }
                    z16 = false;
                } else if (w59.c(ZslDisablerQuirk.a)) {
                    if (!str27.equalsIgnoreCase("Xiaomi")) {
                        str3 = Build.BRAND;
                        str3.getClass();
                        if (str3.equalsIgnoreCase("Xiaomi")) {
                            if (w59.c(ZslDisablerQuirk.b)) {
                            }
                        }
                    } else if (w59.c(ZslDisablerQuirk.b)) {
                    }
                    z16 = false;
                }
                if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                    arrayList3.add(new ZslDisablerQuirk());
                }
                map = SmallDisplaySizeQuirk.a;
                upperCase2 = str26.toUpperCase(locale2);
                upperCase2.getClass();
                if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                    arrayList3.add(new SmallDisplaySizeQuirk());
                }
                if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                    arrayList3.add(PreviewUnderExposureQuirk.a);
                }
                xc2.a = new cz5(arrayList3);
                cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                return;
                z16 = true;
                if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                    arrayList3.add(new ZslDisablerQuirk());
                }
                map = SmallDisplaySizeQuirk.a;
                upperCase2 = str26.toUpperCase(locale2);
                upperCase2.getClass();
                if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                    arrayList3.add(new SmallDisplaySizeQuirk());
                }
                if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                    arrayList3.add(PreviewUnderExposureQuirk.a);
                }
                xc2.a = new cz5(arrayList3);
                cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                return;
                z4 = true;
                if (zy5Var3.a(ControlZoomRatioRangeAssertionErrorQuirk.class, z4)) {
                    arrayList3.add(new ControlZoomRatioRangeAssertionErrorQuirk());
                }
                boolean z111 = DisableAbortCapturesOnStopQuirk.a;
                if (str27.equalsIgnoreCase("Tecno")) {
                    str17 = Build.BRAND;
                    str17.getClass();
                    if (!str17.equalsIgnoreCase("Tecno")) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = true;
                }
                if (zy5Var3.a(DisableAbortCapturesOnStopQuirk.class, z5)) {
                    arrayList3.add(new DisableAbortCapturesOnStopQuirk());
                }
                if (str27.equalsIgnoreCase("Samsung")) {
                    str16 = Build.BRAND;
                    str16.getClass();
                    if (!str16.equalsIgnoreCase("Samsung")) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } else {
                    z6 = true;
                }
                if (zy5Var3.a(DisableAbortCapturesOnStopWithSessionProcessorQuirk.class, z6)) {
                    arrayList3.add(new DisableAbortCapturesOnStopWithSessionProcessorQuirk());
                }
                set = FlashAvailabilityBufferUnderflowQuirk.a;
                Locale locale119 = Locale.US;
                locale119.getClass();
                lowerCase = str27.toLowerCase(locale119);
                lowerCase.getClass();
                lowerCase2 = str26.toLowerCase(locale119);
                lowerCase2.getClass();
                if (zy5Var3.a(FlashAvailabilityBufferUnderflowQuirk.class, set.contains(new j03(lowerCase, lowerCase2)))) {
                    arrayList3.add(new FlashAvailabilityBufferUnderflowQuirk());
                }
                if (ImageCapturePixelHDRPlusQuirk.a.contains(str26)) {
                    z7 = false;
                } else {
                    if (!str27.equalsIgnoreCase("Google")) {
                        str15 = Build.BRAND;
                        str15.getClass();
                        if (!str15.equalsIgnoreCase("Google")) {
                            z7 = false;
                        }
                    }
                    z7 = true;
                }
                if (zy5Var3.a(ImageCapturePixelHDRPlusQuirk.class, z7)) {
                    arrayList3.add(new ImageCapturePixelHDRPlusQuirk());
                }
                List list118 = InvalidVideoProfilesQuirk.a;
                if (str27.equalsIgnoreCase("Samsung")) {
                    str = Build.ID;
                    str.getClass();
                    if (y27.t(str, "TP1A", true)) {
                        list4 = InvalidVideoProfilesQuirk.a;
                        lowerCase6 = str26.toLowerCase(locale2);
                        lowerCase6.getClass();
                        if (list4.contains(lowerCase6)) {
                            str13 = Build.ID;
                            str13.getClass();
                            if (!y27.t(str13, "TP1A", true)) {
                                str13.getClass();
                                if (!y27.t(str13, "TD1A", true)) {
                                    if (str27.equalsIgnoreCase("Redmi")) {
                                        str12 = Build.BRAND;
                                        str12.getClass();
                                        if (str12.equalsIgnoreCase("Redmi")) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                    } else {
                                        z17 = true;
                                    }
                                    if (str27.equalsIgnoreCase("Xiaomi")) {
                                        str11 = Build.BRAND;
                                        str11.getClass();
                                        if (str11.equalsIgnoreCase("Xiaomi")) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                    } else {
                                        z18 = true;
                                    }
                                    if (z17 || z18) {
                                        str10 = Build.ID;
                                        str10.getClass();
                                        if (!y27.t(str10, "TKQ1", true)) {
                                            str10.getClass();
                                            if (y27.t(str10, "TP1A", true)) {
                                                list5 = InvalidVideoProfilesQuirk.c;
                                                lowerCase7 = str26.toLowerCase(locale2);
                                                lowerCase7.getClass();
                                                if (list5.contains(lowerCase7)) {
                                                    list6 = InvalidVideoProfilesQuirk.b;
                                                    lowerCase8 = str26.toLowerCase(locale2);
                                                    lowerCase8.getClass();
                                                    if (list6.contains(lowerCase8)) {
                                                    }
                                                    z8 = false;
                                                } else {
                                                    list6 = InvalidVideoProfilesQuirk.b;
                                                    lowerCase8 = str26.toLowerCase(locale2);
                                                    lowerCase8.getClass();
                                                    if (list6.contains(lowerCase8)) {
                                                    }
                                                    z8 = false;
                                                }
                                            }
                                        }
                                    } else {
                                        list5 = InvalidVideoProfilesQuirk.c;
                                        lowerCase7 = str26.toLowerCase(locale2);
                                        lowerCase7.getClass();
                                        if (list5.contains(lowerCase7)) {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        } else {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (str27.equalsIgnoreCase("Redmi")) {
                                str12 = Build.BRAND;
                                str12.getClass();
                                if (str12.equalsIgnoreCase("Redmi")) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                            } else {
                                z17 = true;
                            }
                            if (str27.equalsIgnoreCase("Xiaomi")) {
                                str11 = Build.BRAND;
                                str11.getClass();
                                if (str11.equalsIgnoreCase("Xiaomi")) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                            } else {
                                z18 = true;
                            }
                            if (z17 || z18) {
                                str10 = Build.ID;
                                str10.getClass();
                                if (!y27.t(str10, "TKQ1", true)) {
                                    str10.getClass();
                                    if (y27.t(str10, "TP1A", true)) {
                                        list5 = InvalidVideoProfilesQuirk.c;
                                        lowerCase7 = str26.toLowerCase(locale2);
                                        lowerCase7.getClass();
                                        if (list5.contains(lowerCase7)) {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        } else {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        }
                                    }
                                }
                            } else {
                                list5 = InvalidVideoProfilesQuirk.c;
                                lowerCase7 = str26.toLowerCase(locale2);
                                lowerCase7.getClass();
                                if (list5.contains(lowerCase7)) {
                                    list6 = InvalidVideoProfilesQuirk.b;
                                    lowerCase8 = str26.toLowerCase(locale2);
                                    lowerCase8.getClass();
                                    if (list6.contains(lowerCase8)) {
                                    }
                                    z8 = false;
                                } else {
                                    list6 = InvalidVideoProfilesQuirk.b;
                                    lowerCase8 = str26.toLowerCase(locale2);
                                    lowerCase8.getClass();
                                    if (list6.contains(lowerCase8)) {
                                    }
                                    z8 = false;
                                }
                            }
                        }
                    }
                    if (zy5Var3.a(InvalidVideoProfilesQuirk.class, z8)) {
                        arrayList3.add(new InvalidVideoProfilesQuirk());
                    }
                    if (hv9.c()) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (zy5Var3.a(ExcludedSupportedSizesQuirk.class, z9)) {
                        arrayList3.add(new ExcludedSupportedSizesQuirk());
                    }
                    LinkedHashMap linkedHashMap7 = ExtraCroppingQuirk.a;
                    if (zy5Var3.a(ExtraCroppingQuirk.class, qw9.b())) {
                        arrayList3.add(new ExtraCroppingQuirk());
                    }
                    if (!str27.equalsIgnoreCase("Motorola")) {
                        str9 = Build.BRAND;
                        str9.getClass();
                        if (!str9.equalsIgnoreCase("Motorola")) {
                            z10 = false;
                        } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (zy5Var3.a(ExtraSupportedOutputSizeQuirk.class, z10)) {
                        arrayList3.add(new ExtraSupportedOutputSizeQuirk());
                    }
                    v47 v47Var7 = ExtraSupportedSurfaceCombinationsQuirk.a;
                    str2 = Build.DEVICE;
                    if ("heroqltevzw".equalsIgnoreCase(str2)) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (zy5Var3.a(ExtraSupportedSurfaceCombinationsQuirk.class, z11)) {
                        arrayList3.add(new ExtraSupportedSurfaceCombinationsQuirk());
                    }
                    int i9 = Nexus4AndroidLTargetAspectRatioQuirk.a;
                    if (!str27.equalsIgnoreCase("Google")) {
                        String str2116 = Build.BRAND;
                        str2116.getClass();
                        str2116.equalsIgnoreCase("Google");
                    }
                    if (zy5Var3.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                        arrayList3.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                    }
                    List list119 = PreviewPixelHDRnetQuirk.a;
                    if (str27.equalsIgnoreCase("Google")) {
                        str8 = Build.BRAND;
                        str8.getClass();
                        if (str8.equalsIgnoreCase("Google")) {
                            list = PreviewPixelHDRnetQuirk.a;
                            str2.getClass();
                            Locale locale1110 = Locale.getDefault();
                            locale1110.getClass();
                            lowerCase3 = str2.toLowerCase(locale1110);
                            lowerCase3.getClass();
                            if (list.contains(lowerCase3)) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                        } else {
                            z12 = false;
                        }
                    } else {
                        list = PreviewPixelHDRnetQuirk.a;
                        str2.getClass();
                        Locale locale1111 = Locale.getDefault();
                        locale1111.getClass();
                        lowerCase3 = str2.toLowerCase(locale1111);
                        lowerCase3.getClass();
                        if (list.contains(lowerCase3)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    }
                    if (zy5Var3.a(PreviewPixelHDRnetQuirk.class, z12)) {
                        arrayList3.add(new PreviewPixelHDRnetQuirk());
                    }
                    if (!str27.equalsIgnoreCase("Huawei")) {
                        str7 = Build.BRAND;
                        str7.getClass();
                        if (!str7.equalsIgnoreCase("Huawei")) {
                            z13 = false;
                        } else if ("mha-l29".equalsIgnoreCase(str26)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                    } else if ("mha-l29".equalsIgnoreCase(str26)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (zy5Var3.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z13)) {
                        arrayList3.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                    }
                    if (str27.equalsIgnoreCase("Samsung")) {
                        str6 = Build.BRAND;
                        str6.getClass();
                        if (str6.equalsIgnoreCase("Samsung")) {
                            upperCase = str26.toUpperCase(locale2);
                            upperCase.getClass();
                            if (y27.t(upperCase, "SM-A716", false)) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        } else {
                            z14 = false;
                        }
                    } else {
                        upperCase = str26.toUpperCase(locale2);
                        upperCase.getClass();
                        if (y27.t(upperCase, "SM-A716", false)) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    }
                    if (zy5Var3.a(StillCaptureFlashStopRepeatingQuirk.class, z14)) {
                        arrayList3.add(new StillCaptureFlashStopRepeatingQuirk());
                    }
                    list2 = TorchIsClosedAfterImageCapturingQuirk.a;
                    lowerCase4 = str26.toLowerCase(locale2);
                    lowerCase4.getClass();
                    if (zy5Var3.a(TorchIsClosedAfterImageCapturingQuirk.class, list2.contains(lowerCase4))) {
                        arrayList3.add(new TorchIsClosedAfterImageCapturingQuirk());
                    }
                    List list1110 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                    if (str27.equalsIgnoreCase("Samsung")) {
                        str5 = Build.BRAND;
                        str5.getClass();
                        if (str5.equalsIgnoreCase("Samsung")) {
                            list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                            String str2117 = Build.HARDWARE;
                            str2117.getClass();
                            Locale locale1112 = Locale.getDefault();
                            locale1112.getClass();
                            lowerCase5 = str2117.toLowerCase(locale1112);
                            lowerCase5.getClass();
                            if (list3.contains(lowerCase5)) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                        } else {
                            z15 = false;
                        }
                    } else {
                        list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                        String str2118 = Build.HARDWARE;
                        str2118.getClass();
                        Locale locale1113 = Locale.getDefault();
                        locale1113.getClass();
                        lowerCase5 = str2118.toLowerCase(locale1113);
                        lowerCase5.getClass();
                        if (list3.contains(lowerCase5)) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    }
                    if (zy5Var3.a(androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.class, z15)) {
                        arrayList3.add(new androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk());
                    }
                    if (zy5Var3.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                        arrayList3.add(new CaptureSessionOnClosedNotCalledQuirk());
                    }
                    List list1111 = ZslDisablerQuirk.a;
                    if (str27.equalsIgnoreCase("Samsung")) {
                        if (w59.c(ZslDisablerQuirk.a)) {
                            if (!str27.equalsIgnoreCase("Xiaomi")) {
                                str3 = Build.BRAND;
                                str3.getClass();
                                if (str3.equalsIgnoreCase("Xiaomi")) {
                                    if (w59.c(ZslDisablerQuirk.b)) {
                                    }
                                }
                            } else if (w59.c(ZslDisablerQuirk.b)) {
                            }
                            z16 = false;
                        }
                        if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                            arrayList3.add(new ZslDisablerQuirk());
                        }
                        map = SmallDisplaySizeQuirk.a;
                        upperCase2 = str26.toUpperCase(locale2);
                        upperCase2.getClass();
                        if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                            arrayList3.add(new SmallDisplaySizeQuirk());
                        }
                        if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                            arrayList3.add(PreviewUnderExposureQuirk.a);
                        }
                        xc2.a = new cz5(arrayList3);
                        cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                        return;
                    }
                    str4 = Build.BRAND;
                    str4.getClass();
                    if (!str4.equalsIgnoreCase("Samsung")) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    } else if (w59.c(ZslDisablerQuirk.a)) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    }
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                    z16 = true;
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                }
                str14 = Build.BRAND;
                str14.getClass();
                if (str14.equalsIgnoreCase("Samsung")) {
                    str = Build.ID;
                    str.getClass();
                    if (y27.t(str, "TP1A", true)) {
                        list4 = InvalidVideoProfilesQuirk.a;
                        lowerCase6 = str26.toLowerCase(locale2);
                        lowerCase6.getClass();
                        if (list4.contains(lowerCase6)) {
                            str13 = Build.ID;
                            str13.getClass();
                            if (!y27.t(str13, "TP1A", true)) {
                                str13.getClass();
                                if (!y27.t(str13, "TD1A", true)) {
                                    if (str27.equalsIgnoreCase("Redmi")) {
                                        str12 = Build.BRAND;
                                        str12.getClass();
                                        if (str12.equalsIgnoreCase("Redmi")) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                    } else {
                                        z17 = true;
                                    }
                                    if (str27.equalsIgnoreCase("Xiaomi")) {
                                        str11 = Build.BRAND;
                                        str11.getClass();
                                        if (str11.equalsIgnoreCase("Xiaomi")) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                    } else {
                                        z18 = true;
                                    }
                                    if (z17 || z18) {
                                        str10 = Build.ID;
                                        str10.getClass();
                                        if (!y27.t(str10, "TKQ1", true)) {
                                            str10.getClass();
                                            if (y27.t(str10, "TP1A", true)) {
                                                list5 = InvalidVideoProfilesQuirk.c;
                                                lowerCase7 = str26.toLowerCase(locale2);
                                                lowerCase7.getClass();
                                                if (list5.contains(lowerCase7)) {
                                                    list6 = InvalidVideoProfilesQuirk.b;
                                                    lowerCase8 = str26.toLowerCase(locale2);
                                                    lowerCase8.getClass();
                                                    if (list6.contains(lowerCase8)) {
                                                    }
                                                    z8 = false;
                                                } else {
                                                    list6 = InvalidVideoProfilesQuirk.b;
                                                    lowerCase8 = str26.toLowerCase(locale2);
                                                    lowerCase8.getClass();
                                                    if (list6.contains(lowerCase8)) {
                                                    }
                                                    z8 = false;
                                                }
                                            }
                                        }
                                    } else {
                                        list5 = InvalidVideoProfilesQuirk.c;
                                        lowerCase7 = str26.toLowerCase(locale2);
                                        lowerCase7.getClass();
                                        if (list5.contains(lowerCase7)) {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        } else {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (str27.equalsIgnoreCase("Redmi")) {
                                str12 = Build.BRAND;
                                str12.getClass();
                                if (str12.equalsIgnoreCase("Redmi")) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                            } else {
                                z17 = true;
                            }
                            if (str27.equalsIgnoreCase("Xiaomi")) {
                                str11 = Build.BRAND;
                                str11.getClass();
                                if (str11.equalsIgnoreCase("Xiaomi")) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                            } else {
                                z18 = true;
                            }
                            if (z17 || z18) {
                                str10 = Build.ID;
                                str10.getClass();
                                if (!y27.t(str10, "TKQ1", true)) {
                                    str10.getClass();
                                    if (y27.t(str10, "TP1A", true)) {
                                        list5 = InvalidVideoProfilesQuirk.c;
                                        lowerCase7 = str26.toLowerCase(locale2);
                                        lowerCase7.getClass();
                                        if (list5.contains(lowerCase7)) {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        } else {
                                            list6 = InvalidVideoProfilesQuirk.b;
                                            lowerCase8 = str26.toLowerCase(locale2);
                                            lowerCase8.getClass();
                                            if (list6.contains(lowerCase8)) {
                                            }
                                            z8 = false;
                                        }
                                    }
                                }
                            } else {
                                list5 = InvalidVideoProfilesQuirk.c;
                                lowerCase7 = str26.toLowerCase(locale2);
                                lowerCase7.getClass();
                                if (list5.contains(lowerCase7)) {
                                    list6 = InvalidVideoProfilesQuirk.b;
                                    lowerCase8 = str26.toLowerCase(locale2);
                                    lowerCase8.getClass();
                                    if (list6.contains(lowerCase8)) {
                                    }
                                    z8 = false;
                                } else {
                                    list6 = InvalidVideoProfilesQuirk.b;
                                    lowerCase8 = str26.toLowerCase(locale2);
                                    lowerCase8.getClass();
                                    if (list6.contains(lowerCase8)) {
                                    }
                                    z8 = false;
                                }
                            }
                        }
                    }
                } else {
                    list4 = InvalidVideoProfilesQuirk.a;
                    lowerCase6 = str26.toLowerCase(locale2);
                    lowerCase6.getClass();
                    if (list4.contains(lowerCase6)) {
                        str13 = Build.ID;
                        str13.getClass();
                        if (!y27.t(str13, "TP1A", true)) {
                            str13.getClass();
                            if (!y27.t(str13, "TD1A", true)) {
                                if (str27.equalsIgnoreCase("Redmi")) {
                                    str12 = Build.BRAND;
                                    str12.getClass();
                                    if (str12.equalsIgnoreCase("Redmi")) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                } else {
                                    z17 = true;
                                }
                                if (str27.equalsIgnoreCase("Xiaomi")) {
                                    str11 = Build.BRAND;
                                    str11.getClass();
                                    if (str11.equalsIgnoreCase("Xiaomi")) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                } else {
                                    z18 = true;
                                }
                                if (z17 || z18) {
                                    str10 = Build.ID;
                                    str10.getClass();
                                    if (!y27.t(str10, "TKQ1", true)) {
                                        str10.getClass();
                                        if (y27.t(str10, "TP1A", true)) {
                                            list5 = InvalidVideoProfilesQuirk.c;
                                            lowerCase7 = str26.toLowerCase(locale2);
                                            lowerCase7.getClass();
                                            if (list5.contains(lowerCase7)) {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            } else {
                                                list6 = InvalidVideoProfilesQuirk.b;
                                                lowerCase8 = str26.toLowerCase(locale2);
                                                lowerCase8.getClass();
                                                if (list6.contains(lowerCase8)) {
                                                }
                                                z8 = false;
                                            }
                                        }
                                    }
                                } else {
                                    list5 = InvalidVideoProfilesQuirk.c;
                                    lowerCase7 = str26.toLowerCase(locale2);
                                    lowerCase7.getClass();
                                    if (list5.contains(lowerCase7)) {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    } else {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    }
                                }
                            }
                        }
                    } else {
                        if (str27.equalsIgnoreCase("Redmi")) {
                            str12 = Build.BRAND;
                            str12.getClass();
                            if (str12.equalsIgnoreCase("Redmi")) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                        } else {
                            z17 = true;
                        }
                        if (str27.equalsIgnoreCase("Xiaomi")) {
                            str11 = Build.BRAND;
                            str11.getClass();
                            if (str11.equalsIgnoreCase("Xiaomi")) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                        } else {
                            z18 = true;
                        }
                        if (z17 || z18) {
                            str10 = Build.ID;
                            str10.getClass();
                            if (!y27.t(str10, "TKQ1", true)) {
                                str10.getClass();
                                if (y27.t(str10, "TP1A", true)) {
                                    list5 = InvalidVideoProfilesQuirk.c;
                                    lowerCase7 = str26.toLowerCase(locale2);
                                    lowerCase7.getClass();
                                    if (list5.contains(lowerCase7)) {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    } else {
                                        list6 = InvalidVideoProfilesQuirk.b;
                                        lowerCase8 = str26.toLowerCase(locale2);
                                        lowerCase8.getClass();
                                        if (list6.contains(lowerCase8)) {
                                        }
                                        z8 = false;
                                    }
                                }
                            }
                        } else {
                            list5 = InvalidVideoProfilesQuirk.c;
                            lowerCase7 = str26.toLowerCase(locale2);
                            lowerCase7.getClass();
                            if (list5.contains(lowerCase7)) {
                                list6 = InvalidVideoProfilesQuirk.b;
                                lowerCase8 = str26.toLowerCase(locale2);
                                lowerCase8.getClass();
                                if (list6.contains(lowerCase8)) {
                                }
                                z8 = false;
                            } else {
                                list6 = InvalidVideoProfilesQuirk.b;
                                lowerCase8 = str26.toLowerCase(locale2);
                                lowerCase8.getClass();
                                if (list6.contains(lowerCase8)) {
                                }
                                z8 = false;
                            }
                        }
                    }
                }
                if (zy5Var3.a(InvalidVideoProfilesQuirk.class, z8)) {
                    arrayList3.add(new InvalidVideoProfilesQuirk());
                }
                if (hv9.c()) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (zy5Var3.a(ExcludedSupportedSizesQuirk.class, z9)) {
                    arrayList3.add(new ExcludedSupportedSizesQuirk());
                }
                LinkedHashMap linkedHashMap8 = ExtraCroppingQuirk.a;
                if (zy5Var3.a(ExtraCroppingQuirk.class, qw9.b())) {
                    arrayList3.add(new ExtraCroppingQuirk());
                }
                if (!str27.equalsIgnoreCase("Motorola")) {
                    str9 = Build.BRAND;
                    str9.getClass();
                    if (!str9.equalsIgnoreCase("Motorola")) {
                        z10 = false;
                    } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (zy5Var3.a(ExtraSupportedOutputSizeQuirk.class, z10)) {
                    arrayList3.add(new ExtraSupportedOutputSizeQuirk());
                }
                v47 v47Var8 = ExtraSupportedSurfaceCombinationsQuirk.a;
                str2 = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(str2)) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (zy5Var3.a(ExtraSupportedSurfaceCombinationsQuirk.class, z11)) {
                    arrayList3.add(new ExtraSupportedSurfaceCombinationsQuirk());
                }
                int i10 = Nexus4AndroidLTargetAspectRatioQuirk.a;
                if (!str27.equalsIgnoreCase("Google")) {
                    String str2119 = Build.BRAND;
                    str2119.getClass();
                    str2119.equalsIgnoreCase("Google");
                }
                if (zy5Var3.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                    arrayList3.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                }
                List list1112 = PreviewPixelHDRnetQuirk.a;
                if (str27.equalsIgnoreCase("Google")) {
                    str8 = Build.BRAND;
                    str8.getClass();
                    if (str8.equalsIgnoreCase("Google")) {
                        list = PreviewPixelHDRnetQuirk.a;
                        str2.getClass();
                        Locale locale1114 = Locale.getDefault();
                        locale1114.getClass();
                        lowerCase3 = str2.toLowerCase(locale1114);
                        lowerCase3.getClass();
                        if (list.contains(lowerCase3)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    } else {
                        z12 = false;
                    }
                } else {
                    list = PreviewPixelHDRnetQuirk.a;
                    str2.getClass();
                    Locale locale1115 = Locale.getDefault();
                    locale1115.getClass();
                    lowerCase3 = str2.toLowerCase(locale1115);
                    lowerCase3.getClass();
                    if (list.contains(lowerCase3)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
                if (zy5Var3.a(PreviewPixelHDRnetQuirk.class, z12)) {
                    arrayList3.add(new PreviewPixelHDRnetQuirk());
                }
                if (!str27.equalsIgnoreCase("Huawei")) {
                    str7 = Build.BRAND;
                    str7.getClass();
                    if (!str7.equalsIgnoreCase("Huawei")) {
                        z13 = false;
                    } else if ("mha-l29".equalsIgnoreCase(str26)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                } else if ("mha-l29".equalsIgnoreCase(str26)) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (zy5Var3.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z13)) {
                    arrayList3.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                }
                if (str27.equalsIgnoreCase("Samsung")) {
                    str6 = Build.BRAND;
                    str6.getClass();
                    if (str6.equalsIgnoreCase("Samsung")) {
                        upperCase = str26.toUpperCase(locale2);
                        upperCase.getClass();
                        if (y27.t(upperCase, "SM-A716", false)) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        z14 = false;
                    }
                } else {
                    upperCase = str26.toUpperCase(locale2);
                    upperCase.getClass();
                    if (y27.t(upperCase, "SM-A716", false)) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                }
                if (zy5Var3.a(StillCaptureFlashStopRepeatingQuirk.class, z14)) {
                    arrayList3.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                list2 = TorchIsClosedAfterImageCapturingQuirk.a;
                lowerCase4 = str26.toLowerCase(locale2);
                lowerCase4.getClass();
                if (zy5Var3.a(TorchIsClosedAfterImageCapturingQuirk.class, list2.contains(lowerCase4))) {
                    arrayList3.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                List list1113 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                if (str27.equalsIgnoreCase("Samsung")) {
                    str5 = Build.BRAND;
                    str5.getClass();
                    if (str5.equalsIgnoreCase("Samsung")) {
                        list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                        String str21110 = Build.HARDWARE;
                        str21110.getClass();
                        Locale locale1116 = Locale.getDefault();
                        locale1116.getClass();
                        lowerCase5 = str21110.toLowerCase(locale1116);
                        lowerCase5.getClass();
                        if (list3.contains(lowerCase5)) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    } else {
                        z15 = false;
                    }
                } else {
                    list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                    String str21111 = Build.HARDWARE;
                    str21111.getClass();
                    Locale locale1117 = Locale.getDefault();
                    locale1117.getClass();
                    lowerCase5 = str21111.toLowerCase(locale1117);
                    lowerCase5.getClass();
                    if (list3.contains(lowerCase5)) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                if (zy5Var3.a(androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.class, z15)) {
                    arrayList3.add(new androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk());
                }
                if (zy5Var3.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList3.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                List list1114 = ZslDisablerQuirk.a;
                if (str27.equalsIgnoreCase("Samsung")) {
                    if (w59.c(ZslDisablerQuirk.a)) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    }
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                }
                str4 = Build.BRAND;
                str4.getClass();
                if (!str4.equalsIgnoreCase("Samsung")) {
                    if (!str27.equalsIgnoreCase("Xiaomi")) {
                        str3 = Build.BRAND;
                        str3.getClass();
                        if (str3.equalsIgnoreCase("Xiaomi")) {
                            if (w59.c(ZslDisablerQuirk.b)) {
                            }
                        }
                    } else if (w59.c(ZslDisablerQuirk.b)) {
                    }
                    z16 = false;
                } else if (w59.c(ZslDisablerQuirk.a)) {
                    if (!str27.equalsIgnoreCase("Xiaomi")) {
                        str3 = Build.BRAND;
                        str3.getClass();
                        if (str3.equalsIgnoreCase("Xiaomi")) {
                            if (w59.c(ZslDisablerQuirk.b)) {
                            }
                        }
                    } else if (w59.c(ZslDisablerQuirk.b)) {
                    }
                    z16 = false;
                }
                if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                    arrayList3.add(new ZslDisablerQuirk());
                }
                map = SmallDisplaySizeQuirk.a;
                upperCase2 = str26.toUpperCase(locale2);
                upperCase2.getClass();
                if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                    arrayList3.add(new SmallDisplaySizeQuirk());
                }
                if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                    arrayList3.add(PreviewUnderExposureQuirk.a);
                }
                xc2.a = new cz5(arrayList3);
                cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                return;
                z16 = true;
                if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                    arrayList3.add(new ZslDisablerQuirk());
                }
                map = SmallDisplaySizeQuirk.a;
                upperCase2 = str26.toUpperCase(locale2);
                upperCase2.getClass();
                if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                    arrayList3.add(new SmallDisplaySizeQuirk());
                }
                if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                    arrayList3.add(PreviewUnderExposureQuirk.a);
                }
                xc2.a = new cz5(arrayList3);
                cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                return;
                z8 = true;
                if (zy5Var3.a(InvalidVideoProfilesQuirk.class, z8)) {
                    arrayList3.add(new InvalidVideoProfilesQuirk());
                }
                if (hv9.c()) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (zy5Var3.a(ExcludedSupportedSizesQuirk.class, z9)) {
                    arrayList3.add(new ExcludedSupportedSizesQuirk());
                }
                LinkedHashMap linkedHashMap9 = ExtraCroppingQuirk.a;
                if (zy5Var3.a(ExtraCroppingQuirk.class, qw9.b())) {
                    arrayList3.add(new ExtraCroppingQuirk());
                }
                if (!str27.equalsIgnoreCase("Motorola")) {
                    str9 = Build.BRAND;
                    str9.getClass();
                    if (!str9.equalsIgnoreCase("Motorola")) {
                        z10 = false;
                    } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else if ("moto e5 play".equalsIgnoreCase(str26)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (zy5Var3.a(ExtraSupportedOutputSizeQuirk.class, z10)) {
                    arrayList3.add(new ExtraSupportedOutputSizeQuirk());
                }
                v47 v47Var9 = ExtraSupportedSurfaceCombinationsQuirk.a;
                str2 = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(str2)) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (zy5Var3.a(ExtraSupportedSurfaceCombinationsQuirk.class, z11)) {
                    arrayList3.add(new ExtraSupportedSurfaceCombinationsQuirk());
                }
                int i11 = Nexus4AndroidLTargetAspectRatioQuirk.a;
                if (!str27.equalsIgnoreCase("Google")) {
                    String str21112 = Build.BRAND;
                    str21112.getClass();
                    str21112.equalsIgnoreCase("Google");
                }
                if (zy5Var3.a(Nexus4AndroidLTargetAspectRatioQuirk.class, false)) {
                    arrayList3.add(new Nexus4AndroidLTargetAspectRatioQuirk());
                }
                List list1115 = PreviewPixelHDRnetQuirk.a;
                if (str27.equalsIgnoreCase("Google")) {
                    str8 = Build.BRAND;
                    str8.getClass();
                    if (str8.equalsIgnoreCase("Google")) {
                        list = PreviewPixelHDRnetQuirk.a;
                        str2.getClass();
                        Locale locale1118 = Locale.getDefault();
                        locale1118.getClass();
                        lowerCase3 = str2.toLowerCase(locale1118);
                        lowerCase3.getClass();
                        if (list.contains(lowerCase3)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    } else {
                        z12 = false;
                    }
                } else {
                    list = PreviewPixelHDRnetQuirk.a;
                    str2.getClass();
                    Locale locale1119 = Locale.getDefault();
                    locale1119.getClass();
                    lowerCase3 = str2.toLowerCase(locale1119);
                    lowerCase3.getClass();
                    if (list.contains(lowerCase3)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
                if (zy5Var3.a(PreviewPixelHDRnetQuirk.class, z12)) {
                    arrayList3.add(new PreviewPixelHDRnetQuirk());
                }
                if (!str27.equalsIgnoreCase("Huawei")) {
                    str7 = Build.BRAND;
                    str7.getClass();
                    if (!str7.equalsIgnoreCase("Huawei")) {
                        z13 = false;
                    } else if ("mha-l29".equalsIgnoreCase(str26)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                } else if ("mha-l29".equalsIgnoreCase(str26)) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (zy5Var3.a(RepeatingStreamConstraintForVideoRecordingQuirk.class, z13)) {
                    arrayList3.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
                }
                if (str27.equalsIgnoreCase("Samsung")) {
                    str6 = Build.BRAND;
                    str6.getClass();
                    if (str6.equalsIgnoreCase("Samsung")) {
                        upperCase = str26.toUpperCase(locale2);
                        upperCase.getClass();
                        if (y27.t(upperCase, "SM-A716", false)) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        z14 = false;
                    }
                } else {
                    upperCase = str26.toUpperCase(locale2);
                    upperCase.getClass();
                    if (y27.t(upperCase, "SM-A716", false)) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                }
                if (zy5Var3.a(StillCaptureFlashStopRepeatingQuirk.class, z14)) {
                    arrayList3.add(new StillCaptureFlashStopRepeatingQuirk());
                }
                list2 = TorchIsClosedAfterImageCapturingQuirk.a;
                lowerCase4 = str26.toLowerCase(locale2);
                lowerCase4.getClass();
                if (zy5Var3.a(TorchIsClosedAfterImageCapturingQuirk.class, list2.contains(lowerCase4))) {
                    arrayList3.add(new TorchIsClosedAfterImageCapturingQuirk());
                }
                List list1116 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                if (str27.equalsIgnoreCase("Samsung")) {
                    str5 = Build.BRAND;
                    str5.getClass();
                    if (str5.equalsIgnoreCase("Samsung")) {
                        list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                        String str21113 = Build.HARDWARE;
                        str21113.getClass();
                        Locale locale11110 = Locale.getDefault();
                        locale11110.getClass();
                        lowerCase5 = str21113.toLowerCase(locale11110);
                        lowerCase5.getClass();
                        if (list3.contains(lowerCase5)) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    } else {
                        z15 = false;
                    }
                } else {
                    list3 = androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.a;
                    String str21114 = Build.HARDWARE;
                    str21114.getClass();
                    Locale locale11111 = Locale.getDefault();
                    locale11111.getClass();
                    lowerCase5 = str21114.toLowerCase(locale11111);
                    lowerCase5.getClass();
                    if (list3.contains(lowerCase5)) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                if (zy5Var3.a(androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk.class, z15)) {
                    arrayList3.add(new androidx.camera.camera2.compat.quirk.SurfaceOrderQuirk());
                }
                if (zy5Var3.a(CaptureSessionOnClosedNotCalledQuirk.class, false)) {
                    arrayList3.add(new CaptureSessionOnClosedNotCalledQuirk());
                }
                List list1117 = ZslDisablerQuirk.a;
                if (str27.equalsIgnoreCase("Samsung")) {
                    if (w59.c(ZslDisablerQuirk.a)) {
                        if (!str27.equalsIgnoreCase("Xiaomi")) {
                            str3 = Build.BRAND;
                            str3.getClass();
                            if (str3.equalsIgnoreCase("Xiaomi")) {
                                if (w59.c(ZslDisablerQuirk.b)) {
                                }
                            }
                        } else if (w59.c(ZslDisablerQuirk.b)) {
                        }
                        z16 = false;
                    }
                    if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                        arrayList3.add(new ZslDisablerQuirk());
                    }
                    map = SmallDisplaySizeQuirk.a;
                    upperCase2 = str26.toUpperCase(locale2);
                    upperCase2.getClass();
                    if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                        arrayList3.add(new SmallDisplaySizeQuirk());
                    }
                    if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                        arrayList3.add(PreviewUnderExposureQuirk.a);
                    }
                    xc2.a = new cz5(arrayList3);
                    cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                    return;
                }
                str4 = Build.BRAND;
                str4.getClass();
                if (!str4.equalsIgnoreCase("Samsung")) {
                    if (!str27.equalsIgnoreCase("Xiaomi")) {
                        str3 = Build.BRAND;
                        str3.getClass();
                        if (str3.equalsIgnoreCase("Xiaomi")) {
                            if (w59.c(ZslDisablerQuirk.b)) {
                            }
                        }
                    } else if (w59.c(ZslDisablerQuirk.b)) {
                    }
                    z16 = false;
                } else if (w59.c(ZslDisablerQuirk.a)) {
                    if (!str27.equalsIgnoreCase("Xiaomi")) {
                        str3 = Build.BRAND;
                        str3.getClass();
                        if (str3.equalsIgnoreCase("Xiaomi")) {
                            if (w59.c(ZslDisablerQuirk.b)) {
                            }
                        }
                    } else if (w59.c(ZslDisablerQuirk.b)) {
                    }
                    z16 = false;
                }
                if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                    arrayList3.add(new ZslDisablerQuirk());
                }
                map = SmallDisplaySizeQuirk.a;
                upperCase2 = str26.toUpperCase(locale2);
                upperCase2.getClass();
                if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                    arrayList3.add(new SmallDisplaySizeQuirk());
                }
                if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                    arrayList3.add(PreviewUnderExposureQuirk.a);
                }
                xc2.a = new cz5(arrayList3);
                cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                return;
                z16 = true;
                if (zy5Var3.a(ZslDisablerQuirk.class, z16)) {
                    arrayList3.add(new ZslDisablerQuirk());
                }
                map = SmallDisplaySizeQuirk.a;
                upperCase2 = str26.toUpperCase(locale2);
                upperCase2.getClass();
                if (zy5Var3.a(SmallDisplaySizeQuirk.class, map.containsKey(upperCase2))) {
                    arrayList3.add(new SmallDisplaySizeQuirk());
                }
                if (zy5Var3.a(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.b)) {
                    arrayList3.add(PreviewUnderExposureQuirk.a);
                }
                xc2.a = new cz5(arrayList3);
                cba.b("DeviceQuirks", "camera2 DeviceQuirks = " + cz5.d(xc2.a()));
                return;
            default:
                return;
        }
    }

    public /* synthetic */ v01(ic1 ic1Var, int i) {
        this.a = i;
    }
}
