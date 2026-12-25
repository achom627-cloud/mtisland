package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vw2 {
    public static final byte[] A;
    public static final byte[] B;
    public static final byte[] C;
    public static final byte[] D;
    public static final String[] E;
    public static final int[] F;
    public static final byte[] G;
    public static final sw2 H;
    public static final sw2[][] I;
    public static final sw2[] J;
    public static final HashMap[] K;
    public static final HashMap[] L;
    public static final Set M;
    public static final HashMap N;
    public static final Charset O;
    public static final byte[] P;
    public static final byte[] Q;
    public static final boolean o = Log.isLoggable("ExifInterface", 3);
    public static final int[] p;
    public static final int[] q;
    public static final byte[] r;
    public static final byte[] s;
    public static final byte[] t;
    public static final byte[] u;
    public static final byte[] v;
    public static final byte[] w;
    public static final byte[] x;
    public static final byte[] y;
    public static final byte[] z;
    public final String a;
    public final FileDescriptor b;
    public final AssetManager.AssetInputStream c;
    public int d;
    public final boolean e;
    public final HashMap[] f;
    public final HashSet g;
    public ByteOrder h;
    public boolean i;
    public int j;
    public int k;
    public int l;
    public int m;
    public rw2 n;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        p = new int[]{8, 8, 8};
        q = new int[]{8};
        r = new byte[]{-1, -40, -1};
        s = new byte[]{102, 116, 121, 112};
        t = new byte[]{109, 105, 102, 49};
        u = new byte[]{104, 101, 105, 99};
        v = new byte[]{97, 118, 105, 102};
        w = new byte[]{97, 118, 105, 115};
        x = new byte[]{79, 76, 89, 77, 80, 0};
        y = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        z = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        A = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        B = new byte[]{82, 73, 70, 70};
        C = new byte[]{87, 69, 66, 80};
        D = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        E = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        F = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        G = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        sw2[] sw2VarArr = {new sw2(254, 4, "NewSubfileType"), new sw2(255, 4, "SubfileType"), new sw2(256, 3, 4, "ImageWidth"), new sw2(257, 3, 4, "ImageLength"), new sw2(258, 3, "BitsPerSample"), new sw2(259, 3, "Compression"), new sw2(262, 3, "PhotometricInterpretation"), new sw2(270, 2, "ImageDescription"), new sw2(271, 2, "Make"), new sw2(272, 2, "Model"), new sw2(273, 3, 4, "StripOffsets"), new sw2(274, 3, "Orientation"), new sw2(277, 3, "SamplesPerPixel"), new sw2(278, 3, 4, "RowsPerStrip"), new sw2(279, 3, 4, "StripByteCounts"), new sw2(282, 5, "XResolution"), new sw2(283, 5, "YResolution"), new sw2(284, 3, "PlanarConfiguration"), new sw2(296, 3, "ResolutionUnit"), new sw2(301, 3, "TransferFunction"), new sw2(305, 2, "Software"), new sw2(306, 2, "DateTime"), new sw2(315, 2, "Artist"), new sw2(318, 5, "WhitePoint"), new sw2(319, 5, "PrimaryChromaticities"), new sw2(330, 4, "SubIFDPointer"), new sw2(513, 4, "JPEGInterchangeFormat"), new sw2(514, 4, "JPEGInterchangeFormatLength"), new sw2(529, 5, "YCbCrCoefficients"), new sw2(530, 3, "YCbCrSubSampling"), new sw2(531, 3, "YCbCrPositioning"), new sw2(532, 5, "ReferenceBlackWhite"), new sw2(33432, 2, "Copyright"), new sw2(34665, 4, "ExifIFDPointer"), new sw2(34853, 4, "GPSInfoIFDPointer"), new sw2(4, 4, "SensorTopBorder"), new sw2(5, 4, "SensorLeftBorder"), new sw2(6, 4, "SensorBottomBorder"), new sw2(7, 4, "SensorRightBorder"), new sw2(23, 3, "ISO"), new sw2(46, 7, "JpgFromRaw"), new sw2(700, 1, "Xmp")};
        sw2[] sw2VarArr2 = {new sw2(33434, 5, "ExposureTime"), new sw2(33437, 5, "FNumber"), new sw2(34850, 3, "ExposureProgram"), new sw2(34852, 2, "SpectralSensitivity"), new sw2(34855, 3, "PhotographicSensitivity"), new sw2(34856, 7, "OECF"), new sw2(34864, 3, "SensitivityType"), new sw2(34865, 4, "StandardOutputSensitivity"), new sw2(34866, 4, "RecommendedExposureIndex"), new sw2(34867, 4, "ISOSpeed"), new sw2(34868, 4, "ISOSpeedLatitudeyyy"), new sw2(34869, 4, "ISOSpeedLatitudezzz"), new sw2(36864, 2, "ExifVersion"), new sw2(36867, 2, "DateTimeOriginal"), new sw2(36868, 2, "DateTimeDigitized"), new sw2(36880, 2, "OffsetTime"), new sw2(36881, 2, "OffsetTimeOriginal"), new sw2(36882, 2, "OffsetTimeDigitized"), new sw2(37121, 7, "ComponentsConfiguration"), new sw2(37122, 5, "CompressedBitsPerPixel"), new sw2(37377, 10, "ShutterSpeedValue"), new sw2(37378, 5, "ApertureValue"), new sw2(37379, 10, "BrightnessValue"), new sw2(37380, 10, "ExposureBiasValue"), new sw2(37381, 5, "MaxApertureValue"), new sw2(37382, 5, "SubjectDistance"), new sw2(37383, 3, "MeteringMode"), new sw2(37384, 3, "LightSource"), new sw2(37385, 3, "Flash"), new sw2(37386, 5, "FocalLength"), new sw2(37396, 3, "SubjectArea"), new sw2(37500, 7, "MakerNote"), new sw2(37510, 7, "UserComment"), new sw2(37520, 2, "SubSecTime"), new sw2(37521, 2, "SubSecTimeOriginal"), new sw2(37522, 2, "SubSecTimeDigitized"), new sw2(40960, 7, "FlashpixVersion"), new sw2(40961, 3, "ColorSpace"), new sw2(40962, 3, 4, "PixelXDimension"), new sw2(40963, 3, 4, "PixelYDimension"), new sw2(40964, 2, "RelatedSoundFile"), new sw2(40965, 4, "InteroperabilityIFDPointer"), new sw2(41483, 5, "FlashEnergy"), new sw2(41484, 7, "SpatialFrequencyResponse"), new sw2(41486, 5, "FocalPlaneXResolution"), new sw2(41487, 5, "FocalPlaneYResolution"), new sw2(41488, 3, "FocalPlaneResolutionUnit"), new sw2(41492, 3, "SubjectLocation"), new sw2(41493, 5, "ExposureIndex"), new sw2(41495, 3, "SensingMethod"), new sw2(41728, 7, "FileSource"), new sw2(41729, 7, "SceneType"), new sw2(41730, 7, "CFAPattern"), new sw2(41985, 3, "CustomRendered"), new sw2(41986, 3, "ExposureMode"), new sw2(41987, 3, "WhiteBalance"), new sw2(41988, 5, "DigitalZoomRatio"), new sw2(41989, 3, "FocalLengthIn35mmFilm"), new sw2(41990, 3, "SceneCaptureType"), new sw2(41991, 3, "GainControl"), new sw2(41992, 3, "Contrast"), new sw2(41993, 3, "Saturation"), new sw2(41994, 3, "Sharpness"), new sw2(41995, 7, "DeviceSettingDescription"), new sw2(41996, 3, "SubjectDistanceRange"), new sw2(42016, 2, "ImageUniqueID"), new sw2(42032, 2, "CameraOwnerName"), new sw2(42033, 2, "BodySerialNumber"), new sw2(42034, 5, "LensSpecification"), new sw2(42035, 2, "LensMake"), new sw2(42036, 2, "LensModel"), new sw2(42240, 5, "Gamma"), new sw2(50706, 1, "DNGVersion"), new sw2(50720, 3, 4, "DefaultCropSize")};
        sw2[] sw2VarArr3 = {new sw2(0, 1, "GPSVersionID"), new sw2(1, 2, "GPSLatitudeRef"), new sw2(2, 5, 10, "GPSLatitude"), new sw2(3, 2, "GPSLongitudeRef"), new sw2(4, 5, 10, "GPSLongitude"), new sw2(5, 1, "GPSAltitudeRef"), new sw2(6, 5, "GPSAltitude"), new sw2(7, 5, "GPSTimeStamp"), new sw2(8, 2, "GPSSatellites"), new sw2(9, 2, "GPSStatus"), new sw2(10, 2, "GPSMeasureMode"), new sw2(11, 5, "GPSDOP"), new sw2(12, 2, "GPSSpeedRef"), new sw2(13, 5, "GPSSpeed"), new sw2(14, 2, "GPSTrackRef"), new sw2(15, 5, "GPSTrack"), new sw2(16, 2, "GPSImgDirectionRef"), new sw2(17, 5, "GPSImgDirection"), new sw2(18, 2, "GPSMapDatum"), new sw2(19, 2, "GPSDestLatitudeRef"), new sw2(20, 5, "GPSDestLatitude"), new sw2(21, 2, "GPSDestLongitudeRef"), new sw2(22, 5, "GPSDestLongitude"), new sw2(23, 2, "GPSDestBearingRef"), new sw2(24, 5, "GPSDestBearing"), new sw2(25, 2, "GPSDestDistanceRef"), new sw2(26, 5, "GPSDestDistance"), new sw2(27, 7, "GPSProcessingMethod"), new sw2(28, 7, "GPSAreaInformation"), new sw2(29, 2, "GPSDateStamp"), new sw2(30, 3, "GPSDifferential"), new sw2(31, 5, "GPSHPositioningError")};
        sw2[] sw2VarArr4 = {new sw2(1, 2, "InteroperabilityIndex")};
        sw2[] sw2VarArr5 = {new sw2(254, 4, "NewSubfileType"), new sw2(255, 4, "SubfileType"), new sw2(256, 3, 4, "ThumbnailImageWidth"), new sw2(257, 3, 4, "ThumbnailImageLength"), new sw2(258, 3, "BitsPerSample"), new sw2(259, 3, "Compression"), new sw2(262, 3, "PhotometricInterpretation"), new sw2(270, 2, "ImageDescription"), new sw2(271, 2, "Make"), new sw2(272, 2, "Model"), new sw2(273, 3, 4, "StripOffsets"), new sw2(274, 3, "ThumbnailOrientation"), new sw2(277, 3, "SamplesPerPixel"), new sw2(278, 3, 4, "RowsPerStrip"), new sw2(279, 3, 4, "StripByteCounts"), new sw2(282, 5, "XResolution"), new sw2(283, 5, "YResolution"), new sw2(284, 3, "PlanarConfiguration"), new sw2(296, 3, "ResolutionUnit"), new sw2(301, 3, "TransferFunction"), new sw2(305, 2, "Software"), new sw2(306, 2, "DateTime"), new sw2(315, 2, "Artist"), new sw2(318, 5, "WhitePoint"), new sw2(319, 5, "PrimaryChromaticities"), new sw2(330, 4, "SubIFDPointer"), new sw2(513, 4, "JPEGInterchangeFormat"), new sw2(514, 4, "JPEGInterchangeFormatLength"), new sw2(529, 5, "YCbCrCoefficients"), new sw2(530, 3, "YCbCrSubSampling"), new sw2(531, 3, "YCbCrPositioning"), new sw2(532, 5, "ReferenceBlackWhite"), new sw2(33432, 2, "Copyright"), new sw2(34665, 4, "ExifIFDPointer"), new sw2(34853, 4, "GPSInfoIFDPointer"), new sw2(50706, 1, "DNGVersion"), new sw2(50720, 3, 4, "DefaultCropSize")};
        H = new sw2(273, 3, "StripOffsets");
        I = new sw2[][]{sw2VarArr, sw2VarArr2, sw2VarArr3, sw2VarArr4, sw2VarArr5, sw2VarArr, new sw2[]{new sw2(256, 7, "ThumbnailImage"), new sw2(8224, 4, "CameraSettingsIFDPointer"), new sw2(8256, 4, "ImageProcessingIFDPointer")}, new sw2[]{new sw2(257, 4, "PreviewImageStart"), new sw2(258, 4, "PreviewImageLength")}, new sw2[]{new sw2(4371, 3, "AspectFrame")}, new sw2[]{new sw2(55, 3, "ColorSpace")}};
        J = new sw2[]{new sw2(330, 4, "SubIFDPointer"), new sw2(34665, 4, "ExifIFDPointer"), new sw2(34853, 4, "GPSInfoIFDPointer"), new sw2(40965, 4, "InteroperabilityIFDPointer"), new sw2(8224, 1, "CameraSettingsIFDPointer"), new sw2(8256, 1, "ImageProcessingIFDPointer")};
        K = new HashMap[10];
        L = new HashMap[10];
        M = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        N = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        O = charsetForName;
        P = "Exif\u0000\u0000".getBytes(charsetForName);
        Q = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            sw2[][] sw2VarArr6 = I;
            if (i >= sw2VarArr6.length) {
                HashMap map = N;
                sw2[] sw2VarArr7 = J;
                map.put(Integer.valueOf(sw2VarArr7[0].a), 5);
                map.put(Integer.valueOf(sw2VarArr7[1].a), 1);
                map.put(Integer.valueOf(sw2VarArr7[2].a), 2);
                map.put(Integer.valueOf(sw2VarArr7[3].a), 3);
                map.put(Integer.valueOf(sw2VarArr7[4].a), 7);
                map.put(Integer.valueOf(sw2VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            K[i] = new HashMap();
            L[i] = new HashMap();
            for (sw2 sw2Var : sw2VarArr6[i]) {
                K[i].put(Integer.valueOf(sw2Var.a), sw2Var);
                L[i].put(sw2Var.b, sw2Var);
            }
            i++;
        }
    }

    public vw2(InputStream inputStream) throws IOException {
        sw2[][] sw2VarArr = I;
        this.f = new HashMap[sw2VarArr.length];
        this.g = new HashSet(sw2VarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        this.a = null;
        this.e = false;
        boolean z2 = inputStream instanceof AssetManager.AssetInputStream;
        boolean z3 = o;
        if (z2) {
            this.c = (AssetManager.AssetInputStream) inputStream;
            this.b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.c = null;
                this.b = fileInputStream.getFD();
            } catch (Exception unused) {
                if (z3) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                this.c = null;
                this.b = null;
            }
        } else {
            this.c = null;
            this.b = null;
        }
        boolean z4 = this.e;
        for (int i = 0; i < sw2VarArr.length; i++) {
            try {
                try {
                    this.f[i] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z3) {
                        r();
                    }
                    throw th;
                }
            } catch (IOException | UnsupportedOperationException e) {
                if (z3) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z3) {
                    return;
                }
            }
        }
        if (!z4) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.d = g(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i2 = this.d;
        if (i2 == 4 || i2 == 9 || i2 == 13 || i2 == 14) {
            qw2 qw2Var = new qw2(inputStream);
            int i3 = this.d;
            if (i3 == 4) {
                f(qw2Var, 0, 0);
            } else if (i3 == 13) {
                i(qw2Var);
            } else if (i3 == 9) {
                j(qw2Var);
            } else if (i3 == 14) {
                n(qw2Var);
            }
        } else {
            uw2 uw2Var = new uw2(inputStream);
            if (z4) {
                if (!m(uw2Var)) {
                    a();
                    if (!z3) {
                        return;
                    }
                }
                r();
            }
            int i4 = this.d;
            if (i4 == 12 || i4 == 15) {
                e(uw2Var);
            } else if (i4 == 7) {
                h(uw2Var);
            } else if (i4 == 10) {
                l(uw2Var);
            } else {
                k(uw2Var);
            }
            uw2Var.h(this.j);
            w(uw2Var);
        }
        a();
        if (!z3) {
            return;
        }
        r();
    }

    public static ByteOrder s(qw2 qw2Var) throws IOException {
        short s2 = qw2Var.readShort();
        boolean z2 = o;
        if (s2 == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 != 19789) {
            e83.h(Integer.toHexString(s2), "Invalid byte order: ");
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.f;
        if (strB != null && b("DateTime") == null) {
            mapArr[0].put("DateTime", rw2.a(strB));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", rw2.b(0L, this.h));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", rw2.b(0L, this.h));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", rw2.b(0L, this.h));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", rw2.b(0L, this.h));
        }
    }

    public final String b(String str) {
        if (str == null) {
            b66.d("tag shouldn't be null");
            return null;
        }
        rw2 rw2VarD = d(str);
        if (rw2VarD != null) {
            int i = rw2VarD.a;
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                tw2[] tw2VarArr = (tw2[]) rw2VarD.h(this.h);
                if (tw2VarArr == null || tw2VarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(tw2VarArr));
                    return null;
                }
                tw2 tw2Var = tw2VarArr[0];
                Integer numValueOf = Integer.valueOf((int) (tw2Var.a / tw2Var.b));
                tw2 tw2Var2 = tw2VarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (tw2Var2.a / tw2Var2.b));
                tw2 tw2Var3 = tw2VarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (tw2Var3.a / tw2Var3.b)));
            }
            boolean zContains = M.contains(str);
            ByteOrder byteOrder = this.h;
            if (!zContains) {
                return rw2VarD.g(byteOrder);
            }
            try {
                return Double.toString(rw2VarD.e(byteOrder));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int c(String str, int i) {
        rw2 rw2VarD = d(str);
        if (rw2VarD != null) {
            try {
                return rw2VarD.f(this.h);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    public final rw2 d(String str) {
        rw2 rw2Var;
        int i;
        rw2 rw2Var2;
        if (str == null) {
            b66.d("tag shouldn't be null");
            return null;
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (o) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i = this.d) != 4 && ((i == 9 || i == 15 || i == 12 || i == 13) && (rw2Var2 = this.n) != null)) {
            return rw2Var2;
        }
        for (int i2 = 0; i2 < I.length; i2++) {
            rw2 rw2Var3 = (rw2) this.f[i2].get(str);
            if (rw2Var3 != null) {
                return rw2Var3;
            }
        }
        if (!"Xmp".equals(str) || (rw2Var = this.n) == null) {
            return null;
        }
        return rw2Var;
    }

    public final void e(uw2 uw2Var) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new pw2(uw2Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", rw2.d(Integer.parseInt(strExtractMetadata), this.h));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", rw2.d(Integer.parseInt(strExtractMetadata2), this.h));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = i2 != 270 ? 1 : 8;
                    } else {
                        i = 3;
                    }
                    mapArr[0].put("Orientation", rw2.d(i, this.h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    uw2Var.h(i3);
                    byte[] bArr = new byte[6];
                    uw2Var.readFully(bArr);
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, P)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    uw2Var.readFully(bArr2);
                    this.j = i5;
                    t(0, bArr2);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i7 = Integer.parseInt(strExtractMetadata8);
                    int i8 = Integer.parseInt(strExtractMetadata9);
                    long j = i7;
                    uw2Var.h(j);
                    byte[] bArr3 = new byte[i8];
                    uw2Var.readFully(bArr3);
                    this.n = new rw2(j, bArr3, 1, i8);
                }
                if (o) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
                throw th;
            } catch (IOException unused2) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00af A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b A[LOOP:0: B:10:0x0033->B:56:0x014b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a1. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a4. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x00a7. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void f(defpackage.qw2 r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vw2.f(qw2, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:146:0x01a5  */
    public final int g(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        qw2 qw2Var;
        int i2;
        qw2 qw2Var2;
        int i3;
        int i4;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i5 = 0;
        while (true) {
            byte[] bArr2 = r;
            if (i5 >= bArr2.length) {
                return 4;
            }
            if (bArr[i5] != bArr2[i5]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i6 = 0; i6 < bytes.length; i6++) {
                    if (bArr[i6] != bytes[i6]) {
                        qw2 qw2Var3 = null;
                        try {
                            qw2Var = new qw2(bArr);
                            try {
                                try {
                                    long j2 = qw2Var.readInt();
                                    byte[] bArr3 = new byte[4];
                                    qw2Var.readFully(bArr3);
                                    if (Arrays.equals(bArr3, s)) {
                                        if (j2 == 1) {
                                            j2 = qw2Var.readLong();
                                            j = 16;
                                            if (j2 < 16) {
                                            }
                                            qw2Var.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            j = 8;
                                        }
                                        if (j2 > 5000) {
                                            j2 = 5000;
                                        }
                                        long j3 = j2 - j;
                                        if (j3 < 8) {
                                            qw2Var.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            byte[] bArr4 = new byte[4];
                                            long j4 = 0;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            boolean z4 = false;
                                            while (true) {
                                                if (j4 < j3 / 4) {
                                                    try {
                                                        qw2Var.readFully(bArr4);
                                                        if (j4 != 1) {
                                                            i = 0;
                                                            try {
                                                                if (Arrays.equals(bArr4, t)) {
                                                                    z2 = true;
                                                                } else if (Arrays.equals(bArr4, u)) {
                                                                    z3 = true;
                                                                } else if (Arrays.equals(bArr4, v) || Arrays.equals(bArr4, w)) {
                                                                    z4 = true;
                                                                }
                                                                if (!z2) {
                                                                    continue;
                                                                } else if (z3) {
                                                                    qw2Var.close();
                                                                    i2 = 12;
                                                                } else if (z4) {
                                                                    qw2Var.close();
                                                                    i2 = 15;
                                                                }
                                                            } catch (Exception e) {
                                                                e = e;
                                                                if (o) {
                                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                                }
                                                                if (qw2Var != null) {
                                                                    qw2Var.close();
                                                                }
                                                                i2 = i;
                                                            }
                                                        }
                                                        j4++;
                                                    } catch (EOFException unused) {
                                                        i = 0;
                                                        qw2Var.close();
                                                        i2 = i;
                                                    }
                                                } else {
                                                    i = 0;
                                                }
                                                qw2Var.close();
                                                i2 = i;
                                            }
                                        }
                                    } else {
                                        qw2Var.close();
                                        i = 0;
                                        i2 = 0;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    i = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                qw2Var3 = qw2Var;
                                if (qw2Var3 != null) {
                                    qw2Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i = 0;
                            qw2Var = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (qw2Var3 != null) {
                                qw2Var3.close();
                            }
                            throw th;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        try {
                            qw2Var2 = new qw2(bArr);
                            try {
                                ByteOrder byteOrderS = s(qw2Var2);
                                this.h = byteOrderS;
                                qw2Var2.W = byteOrderS;
                                short s2 = qw2Var2.readShort();
                                i3 = (s2 == 20306 || s2 == 21330) ? 1 : i;
                                qw2Var2.close();
                            } catch (Exception unused2) {
                                if (qw2Var2 != null) {
                                    qw2Var2.close();
                                }
                                i3 = i;
                            } catch (Throwable th3) {
                                th = th3;
                                qw2Var3 = qw2Var2;
                                if (qw2Var3 != null) {
                                    qw2Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            qw2Var2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (i3 != 0) {
                            return 7;
                        }
                        try {
                            qw2 qw2Var4 = new qw2(bArr);
                            try {
                                ByteOrder byteOrderS2 = s(qw2Var4);
                                this.h = byteOrderS2;
                                qw2Var4.W = byteOrderS2;
                                i4 = qw2Var4.readShort() != 85 ? i : 1;
                                qw2Var4.close();
                            } catch (Exception unused4) {
                                qw2Var3 = qw2Var4;
                                if (qw2Var3 != null) {
                                    qw2Var3.close();
                                }
                                i4 = i;
                            } catch (Throwable th5) {
                                th = th5;
                                qw2Var3 = qw2Var4;
                                if (qw2Var3 != null) {
                                    qw2Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused5) {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i4 != 0) {
                            return 10;
                        }
                        int i7 = i;
                        while (true) {
                            byte[] bArr5 = z;
                            if (i7 >= bArr5.length) {
                                return 13;
                            }
                            if (bArr[i7] != bArr5[i7]) {
                                int i8 = i;
                                while (true) {
                                    byte[] bArr6 = B;
                                    if (i8 >= bArr6.length) {
                                        int i9 = i;
                                        while (true) {
                                            byte[] bArr7 = C;
                                            if (i9 >= bArr7.length) {
                                                return 14;
                                            }
                                            if (bArr[bArr6.length + i9 + 4] != bArr7[i9]) {
                                                break;
                                            }
                                            i9++;
                                        }
                                    } else {
                                        if (bArr[i8] != bArr6[i8]) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                return i;
                            }
                            i7++;
                        }
                    }
                }
                return 9;
            }
            i5++;
        }
    }

    public final void h(uw2 uw2Var) throws Throwable {
        int i;
        int i2;
        k(uw2Var);
        HashMap[] mapArr = this.f;
        rw2 rw2Var = (rw2) mapArr[1].get("MakerNote");
        if (rw2Var != null) {
            uw2 uw2Var2 = new uw2(rw2Var.d);
            uw2Var2.W = this.h;
            byte[] bArr = x;
            byte[] bArr2 = new byte[bArr.length];
            uw2Var2.readFully(bArr2);
            uw2Var2.h(0L);
            byte[] bArr3 = y;
            byte[] bArr4 = new byte[bArr3.length];
            uw2Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                uw2Var2.h(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                uw2Var2.h(12L);
            }
            u(uw2Var2, 6);
            rw2 rw2Var2 = (rw2) mapArr[7].get("PreviewImageStart");
            rw2 rw2Var3 = (rw2) mapArr[7].get("PreviewImageLength");
            if (rw2Var2 != null && rw2Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", rw2Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", rw2Var3);
            }
            rw2 rw2Var4 = (rw2) mapArr[8].get("AspectFrame");
            if (rw2Var4 != null) {
                int[] iArr = (int[]) rw2Var4.h(this.h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                rw2 rw2VarD = rw2.d(i5, this.h);
                rw2 rw2VarD2 = rw2.d(i6, this.h);
                mapArr[0].put("ImageWidth", rw2VarD);
                mapArr[0].put("ImageLength", rw2VarD2);
            }
        }
    }

    public final void i(qw2 qw2Var) throws Throwable {
        if (o) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + qw2Var);
        }
        qw2Var.W = ByteOrder.BIG_ENDIAN;
        int i = qw2Var.V;
        qw2Var.g(z.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (z2 && z3) {
                return;
            }
            try {
                int i2 = qw2Var.readInt();
                int i3 = qw2Var.readInt();
                int i4 = qw2Var.V;
                int i5 = i4 + i2 + 4;
                int i6 = i4 - i;
                if (i6 == 16 && i3 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i3 == 1229278788) {
                    return;
                }
                if (i3 == 1700284774 && !z2) {
                    this.j = i6;
                    byte[] bArr = new byte[i2];
                    qw2Var.readFully(bArr);
                    int i7 = qw2Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i3 >>> 24);
                    crc32.update(i3 >>> 16);
                    crc32.update(i3 >>> 8);
                    crc32.update(i3);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i7) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i7 + ", calculated CRC value: " + crc32.getValue());
                    }
                    t(0, bArr);
                    z();
                    w(new qw2(bArr));
                    z2 = true;
                } else if (i3 == 1767135348 && !z3) {
                    byte[] bArr2 = A;
                    if (i2 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        qw2Var.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i8 = qw2Var.V - i;
                            int i9 = i2 - length;
                            byte[] bArr4 = new byte[i9];
                            qw2Var.readFully(bArr4);
                            this.n = new rw2(i8, bArr4, 1, i9);
                            z3 = true;
                        }
                    }
                }
                qw2Var.g(i5 - qw2Var.V);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
    }

    public final void j(qw2 qw2Var) throws Throwable {
        boolean z2 = o;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + qw2Var);
        }
        qw2Var.g(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        qw2Var.readFully(bArr);
        qw2Var.readFully(bArr2);
        qw2Var.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        qw2Var.g(i - qw2Var.V);
        qw2Var.readFully(bArr4);
        f(new qw2(bArr4), i, 5);
        qw2Var.g(i3 - qw2Var.V);
        qw2Var.W = ByteOrder.BIG_ENDIAN;
        int i4 = qw2Var.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = qw2Var.readUnsignedShort();
            int unsignedShort2 = qw2Var.readUnsignedShort();
            if (unsignedShort == H.a) {
                short s2 = qw2Var.readShort();
                short s3 = qw2Var.readShort();
                rw2 rw2VarD = rw2.d(s2, this.h);
                rw2 rw2VarD2 = rw2.d(s3, this.h);
                HashMap[] mapArr = this.f;
                mapArr[0].put("ImageLength", rw2VarD);
                mapArr[0].put("ImageWidth", rw2VarD2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s2) + ", width: " + ((int) s3));
                    return;
                }
                return;
            }
            qw2Var.g(unsignedShort2);
        }
    }

    public final void k(uw2 uw2Var) throws Throwable {
        q(uw2Var);
        u(uw2Var, 0);
        y(uw2Var, 0);
        y(uw2Var, 5);
        y(uw2Var, 4);
        z();
        if (this.d == 8) {
            HashMap[] mapArr = this.f;
            rw2 rw2Var = (rw2) mapArr[1].get("MakerNote");
            if (rw2Var != null) {
                uw2 uw2Var2 = new uw2(rw2Var.d);
                uw2Var2.W = this.h;
                uw2Var2.g(6);
                u(uw2Var2, 9);
                rw2 rw2Var2 = (rw2) mapArr[9].get("ColorSpace");
                if (rw2Var2 != null) {
                    mapArr[1].put("ColorSpace", rw2Var2);
                }
            }
        }
    }

    public final void l(uw2 uw2Var) throws Throwable {
        if (o) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + uw2Var);
        }
        k(uw2Var);
        HashMap[] mapArr = this.f;
        rw2 rw2Var = (rw2) mapArr[0].get("JpgFromRaw");
        if (rw2Var != null) {
            f(new qw2(rw2Var.d), (int) rw2Var.c, 5);
        }
        rw2 rw2Var2 = (rw2) mapArr[0].get("ISO");
        rw2 rw2Var3 = (rw2) mapArr[1].get("PhotographicSensitivity");
        if (rw2Var2 == null || rw2Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", rw2Var2);
    }

    public final boolean m(uw2 uw2Var) throws IOException {
        byte[] bArr = P;
        byte[] bArr2 = new byte[bArr.length];
        uw2Var.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i = 0;
        while (true) {
            if (i == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            int i2 = uw2Var.U.read(bArrCopyOf, i, bArrCopyOf.length - i);
            if (i2 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i);
                this.j = bArr.length;
                t(0, bArrCopyOf2);
                return true;
            }
            i += i2;
            uw2Var.V += i2;
        }
    }

    public final void n(qw2 qw2Var) throws Throwable {
        if (o) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + qw2Var);
        }
        qw2Var.W = ByteOrder.LITTLE_ENDIAN;
        qw2Var.g(B.length);
        int i = qw2Var.readInt() + 8;
        byte[] bArr = C;
        qw2Var.g(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                qw2Var.readFully(bArr2);
                int i2 = qw2Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(D, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i2];
                    qw2Var.readFully(bArrCopyOfRange);
                    byte[] bArr3 = P;
                    if (lv9.c(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i2);
                    }
                    this.j = i3;
                    t(0, bArrCopyOfRange);
                    w(new qw2(bArrCopyOfRange));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                qw2Var.g(i2);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    public final void o(qw2 qw2Var, HashMap map) throws Throwable {
        rw2 rw2Var = (rw2) map.get("JPEGInterchangeFormat");
        rw2 rw2Var2 = (rw2) map.get("JPEGInterchangeFormatLength");
        if (rw2Var == null || rw2Var2 == null) {
            return;
        }
        int iF = rw2Var.f(this.h);
        int iF2 = rw2Var2.f(this.h);
        if (this.d == 7) {
            iF += this.k;
        }
        if (iF > 0 && iF2 > 0 && this.a == null && this.c == null && this.b == null) {
            qw2Var.g(iF);
            qw2Var.readFully(new byte[iF2]);
        }
        if (o) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iF + ", length: " + iF2);
        }
    }

    public final boolean p(HashMap map) {
        rw2 rw2Var = (rw2) map.get("ImageLength");
        rw2 rw2Var2 = (rw2) map.get("ImageWidth");
        if (rw2Var == null || rw2Var2 == null) {
            return false;
        }
        return rw2Var.f(this.h) <= 512 && rw2Var2.f(this.h) <= 512;
    }

    public final void q(uw2 uw2Var) throws IOException {
        ByteOrder byteOrderS = s(uw2Var);
        this.h = byteOrderS;
        uw2Var.W = byteOrderS;
        int unsignedShort = uw2Var.readUnsignedShort();
        int i = this.d;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            e83.h(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i2 = uw2Var.readInt();
        if (i2 < 8) {
            e83.i(kq5.n("Invalid first Ifd offset: ", i2));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            uw2Var.g(i3);
        }
    }

    public final void r() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.f;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sbO = hi0.o(i, "The size of tag group[", "]: ");
            sbO.append(mapArr[i].size());
            Log.d("ExifInterface", sbO.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                rw2 rw2Var = (rw2) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + rw2Var.toString() + ", tagValue: '" + rw2Var.g(this.h) + "'");
            }
            i++;
        }
    }

    public final void t(int i, byte[] bArr) throws IOException {
        uw2 uw2Var = new uw2(bArr);
        q(uw2Var);
        u(uw2Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:103:0x0214  */
    /* JADX WARN: Code duplicated, block: B:108:0x0221  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:110:0x0232  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:115:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0299  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:139:0x0301  */
    /* JADX WARN: Code duplicated, block: B:148:0x032b  */
    /* JADX WARN: Code duplicated, block: B:175:0x032e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0158  */
    /* JADX WARN: Code duplicated, block: B:74:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x0194  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209  */
    /* JADX WARN: Code duplicated, block: B:99:0x020c  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0166, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01eb, please report this as an issue */
    public final void u(uw2 uw2Var, int i) throws IOException {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z2;
        int i2;
        long j3;
        Integer num;
        HashSet hashSet;
        long j4;
        String str;
        int unsignedShort;
        long j5;
        String strN;
        int i3;
        int i4 = uw2Var.V;
        int i5 = uw2Var.Y;
        Integer numValueOf = Integer.valueOf(i4);
        HashSet hashSet2 = this.g;
        hashSet2.add(numValueOf);
        short s2 = uw2Var.readShort();
        boolean z3 = o;
        if (z3) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s2));
        }
        if (s2 <= 0) {
            return;
        }
        short s3 = 0;
        while (true) {
            mapArr = this.f;
            if (s3 >= s2) {
                break;
            }
            int unsignedShort2 = uw2Var.readUnsignedShort();
            int unsignedShort3 = uw2Var.readUnsignedShort();
            int i6 = uw2Var.readInt();
            long j6 = ((long) uw2Var.V) + 4;
            short s4 = s2;
            sw2 sw2Var = (sw2) K[i].get(Integer.valueOf(unsignedShort2));
            if (z3) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), sw2Var != null ? sw2Var.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i6)));
            }
            if (sw2Var != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = F;
                    if (unsignedShort3 < iArr.length) {
                        int i7 = sw2Var.c;
                        if (i7 == 7 || unsignedShort3 == 7 || i7 == unsignedShort3 || (i2 = sw2Var.d) == unsignedShort3 || (((i7 == 4 || i2 == 4) && unsignedShort3 == 3) || (((i7 == 9 || i2 == 9) && unsignedShort3 == 8) || ((i7 == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i7;
                            }
                            j = j6;
                            j2 = ((long) i6) * ((long) iArr[unsignedShort3]);
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z3 != 0) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i6);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z3 != 0) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + E[unsignedShort3] + ") is unexpected for tag: " + sw2Var.b);
                        }
                    }
                    if (z2) {
                        j3 = j;
                        if (j2 > 4) {
                            i3 = uw2Var.readInt();
                            if (z3 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i3);
                            }
                            if (this.d == 7) {
                                if ("MakerNote".equals(sw2Var.b)) {
                                    this.k = i3;
                                } else if (i != 6 && "ThumbnailImage".equals(sw2Var.b)) {
                                    this.l = i3;
                                    this.m = i6;
                                    rw2 rw2VarD = rw2.d(6, this.h);
                                    rw2 rw2VarB = rw2.b(this.l, this.h);
                                    rw2 rw2VarB2 = rw2.b(this.m, this.h);
                                    mapArr[4].put("Compression", rw2VarD);
                                    mapArr[4].put("JPEGInterchangeFormat", rw2VarB);
                                    mapArr[4].put("JPEGInterchangeFormatLength", rw2VarB2);
                                }
                            }
                            uw2Var.h(i3);
                        } else {
                            j3 = j3;
                            unsignedShort2 = unsignedShort2;
                            sw2Var = sw2Var;
                        }
                        num = (Integer) N.get(Integer.valueOf(unsignedShort2));
                        if (z3 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j5 = ((long) uw2Var.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = uw2Var.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = uw2Var.readInt();
                                } else {
                                    j5 = -1;
                                }
                                if (z3 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), sw2Var.b));
                                }
                                if (j5 > 0 || (i5 != -1 && j5 >= i5)) {
                                    hashSet = hashSet2;
                                    if (z3 != 0) {
                                        strN = j33.n(j5, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i5 != -1) {
                                            strN = strN + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strN);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                        uw2Var.h(j5);
                                        u(uw2Var, num.intValue());
                                    } else if (z3 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                    }
                                }
                                uw2Var.h(j3);
                            } else {
                                unsignedShort = uw2Var.readUnsignedShort();
                            }
                            j5 = unsignedShort;
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), sw2Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strN = j33.n(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strN = strN + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strN);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strN = j33.n(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strN = strN + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strN);
                                }
                            }
                            uw2Var.h(j3);
                        } else {
                            hashSet = hashSet2;
                            j4 = j3;
                            int i8 = uw2Var.V + this.j;
                            byte[] bArr = new byte[(int) j2];
                            uw2Var.readFully(bArr);
                            rw2 rw2Var = new rw2(i8, bArr, unsignedShort3, i6);
                            HashMap map = mapArr[i];
                            str = sw2Var.b;
                            map.put(str, rw2Var);
                            if ("DNGVersion".equals(str)) {
                                this.d = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && rw2Var.g(this.h).contains("PENTAX")) || ("Compression".equals(str) && rw2Var.f(this.h) == 65535)) {
                                this.d = 8;
                            }
                            if (uw2Var.V != j4) {
                                uw2Var.h(j4);
                            }
                        }
                    } else {
                        uw2Var.h(j);
                        hashSet = hashSet2;
                    }
                    s3 = (short) (s3 + 1);
                    hashSet2 = hashSet;
                    s2 = s4;
                    z3 = z3;
                }
                j = j6;
                if (z3 != 0) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j2 = 0;
                z2 = false;
                if (z2) {
                    uw2Var.h(j);
                    hashSet = hashSet2;
                } else {
                    j3 = j;
                    if (j2 > 4) {
                        i3 = uw2Var.readInt();
                        if (z3 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i3);
                        }
                        if (this.d == 7) {
                            if ("MakerNote".equals(sw2Var.b)) {
                                this.k = i3;
                            } else if (i != 6) {
                            }
                        }
                        uw2Var.h(i3);
                    } else {
                        j3 = j3;
                        unsignedShort2 = unsignedShort2;
                        sw2Var = sw2Var;
                    }
                    num = (Integer) N.get(Integer.valueOf(unsignedShort2));
                    if (z3 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j5 = ((long) uw2Var.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = uw2Var.readInt();
                            } else {
                                unsignedShort = uw2Var.readShort();
                            }
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), sw2Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strN = j33.n(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strN = strN + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strN);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strN = j33.n(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strN = strN + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strN);
                                }
                            }
                            uw2Var.h(j3);
                        } else {
                            unsignedShort = uw2Var.readUnsignedShort();
                        }
                        j5 = unsignedShort;
                        if (z3 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), sw2Var.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strN = j33.n(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strN = strN + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strN);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strN = j33.n(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strN = strN + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strN);
                            }
                        }
                        uw2Var.h(j3);
                    } else {
                        hashSet = hashSet2;
                        j4 = j3;
                        int i9 = uw2Var.V + this.j;
                        byte[] bArr2 = new byte[(int) j2];
                        uw2Var.readFully(bArr2);
                        rw2 rw2Var2 = new rw2(i9, bArr2, unsignedShort3, i6);
                        HashMap map2 = mapArr[i];
                        str = sw2Var.b;
                        map2.put(str, rw2Var2);
                        if ("DNGVersion".equals(str)) {
                            this.d = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.d = 8;
                        if (uw2Var.V != j4) {
                            uw2Var.h(j4);
                        }
                    }
                }
                s3 = (short) (s3 + 1);
                hashSet2 = hashSet;
                s2 = s4;
                z3 = z3;
            } else if (z3) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j = j6;
            j2 = 0;
            z2 = false;
            if (z2) {
                uw2Var.h(j);
                hashSet = hashSet2;
            } else {
                j3 = j;
                if (j2 > 4) {
                    i3 = uw2Var.readInt();
                    if (z3 != 0) {
                        Log.d("ExifInterface", "seek to data offset: " + i3);
                    }
                    if (this.d == 7) {
                        if ("MakerNote".equals(sw2Var.b)) {
                            this.k = i3;
                        } else if (i != 6) {
                        }
                    }
                    uw2Var.h(i3);
                } else {
                    j3 = j3;
                    unsignedShort2 = unsignedShort2;
                    sw2Var = sw2Var;
                }
                num = (Integer) N.get(Integer.valueOf(unsignedShort2));
                if (z3 != 0) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j5 = ((long) uw2Var.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = uw2Var.readInt();
                        } else {
                            unsignedShort = uw2Var.readShort();
                        }
                        if (z3 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), sw2Var.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strN = j33.n(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strN = strN + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strN);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strN = j33.n(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strN = strN + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strN);
                            }
                        }
                        uw2Var.h(j3);
                    } else {
                        unsignedShort = uw2Var.readUnsignedShort();
                    }
                    j5 = unsignedShort;
                    if (z3 != 0) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), sw2Var.b));
                    }
                    if (j5 > 0) {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strN = j33.n(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strN = strN + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strN);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strN = j33.n(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strN = strN + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strN);
                        }
                    }
                    uw2Var.h(j3);
                } else {
                    hashSet = hashSet2;
                    j4 = j3;
                    int i10 = uw2Var.V + this.j;
                    byte[] bArr3 = new byte[(int) j2];
                    uw2Var.readFully(bArr3);
                    rw2 rw2Var3 = new rw2(i10, bArr3, unsignedShort3, i6);
                    HashMap map3 = mapArr[i];
                    str = sw2Var.b;
                    map3.put(str, rw2Var3);
                    if ("DNGVersion".equals(str)) {
                        this.d = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.d = 8;
                    if (uw2Var.V != j4) {
                        uw2Var.h(j4);
                    }
                }
            }
            s3 = (short) (s3 + 1);
            hashSet2 = hashSet;
            s2 = s4;
            z3 = z3;
        }
        HashSet hashSet3 = hashSet2;
        boolean z4 = z3;
        int i11 = uw2Var.readInt();
        if (z4) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i11)));
        }
        long j7 = i11;
        if (j7 <= 0) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i11);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i11))) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i11);
                return;
            }
            return;
        }
        uw2Var.h(j7);
        if (mapArr[4].isEmpty()) {
            u(uw2Var, 4);
        } else if (mapArr[5].isEmpty()) {
            u(uw2Var, 5);
        }
    }

    public final void v(int i, String str, String str2) {
        HashMap[] mapArr = this.f;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, (rw2) map.get(str));
        mapArr[i].remove(str);
    }

    public final void w(qw2 qw2Var) throws Throwable {
        rw2 rw2Var;
        int iF;
        HashMap map = this.f[4];
        rw2 rw2Var2 = (rw2) map.get("Compression");
        if (rw2Var2 == null) {
            o(qw2Var, map);
            return;
        }
        int iF2 = rw2Var2.f(this.h);
        if (iF2 != 1) {
            if (iF2 == 6) {
                o(qw2Var, map);
                return;
            } else if (iF2 != 7) {
                return;
            }
        }
        rw2 rw2Var3 = (rw2) map.get("BitsPerSample");
        if (rw2Var3 != null) {
            int[] iArr = (int[]) rw2Var3.h(this.h);
            int[] iArr2 = p;
            if (Arrays.equals(iArr2, iArr) || (this.d == 3 && (rw2Var = (rw2) map.get("PhotometricInterpretation")) != null && (((iF = rw2Var.f(this.h)) == 1 && Arrays.equals(iArr, q)) || (iF == 6 && Arrays.equals(iArr, iArr2))))) {
                rw2 rw2Var4 = (rw2) map.get("StripOffsets");
                rw2 rw2Var5 = (rw2) map.get("StripByteCounts");
                if (rw2Var4 == null || rw2Var5 == null) {
                    return;
                }
                long[] jArrA = lv9.a(rw2Var4.h(this.h));
                long[] jArrA2 = lv9.a(rw2Var5.h(this.h));
                if (jArrA == null || jArrA.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrA2 == null || jArrA2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrA.length != jArrA2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrA2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.i = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < jArrA.length; i3++) {
                    int i4 = (int) jArrA[i3];
                    int i5 = (int) jArrA2[i3];
                    if (i3 < jArrA.length - 1 && i4 + i5 != jArrA[i3 + 1]) {
                        this.i = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        qw2Var.g(i6);
                        int i7 = i + i6;
                        byte[] bArr2 = new byte[i5];
                        try {
                            qw2Var.readFully(bArr2);
                            i = i7 + i5;
                            System.arraycopy(bArr2, 0, bArr, i2, i5);
                            i2 += i5;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                }
                if (this.i) {
                    long j3 = jArrA[0];
                    return;
                }
                return;
            }
        }
        if (o) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void x(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.f;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z2 = o;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        rw2 rw2Var = (rw2) mapArr[i].get("ImageLength");
        rw2 rw2Var2 = (rw2) mapArr[i].get("ImageWidth");
        rw2 rw2Var3 = (rw2) mapArr[i2].get("ImageLength");
        rw2 rw2Var4 = (rw2) mapArr[i2].get("ImageWidth");
        if (rw2Var == null || rw2Var2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (rw2Var3 == null || rw2Var4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iF = rw2Var.f(this.h);
        int iF2 = rw2Var2.f(this.h);
        int iF3 = rw2Var3.f(this.h);
        int iF4 = rw2Var4.f(this.h);
        if (iF >= iF3 || iF2 >= iF4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void y(uw2 uw2Var, int i) throws Throwable {
        rw2 rw2VarD;
        rw2 rw2VarD2;
        HashMap[] mapArr = this.f;
        rw2 rw2Var = (rw2) mapArr[i].get("DefaultCropSize");
        rw2 rw2Var2 = (rw2) mapArr[i].get("SensorTopBorder");
        rw2 rw2Var3 = (rw2) mapArr[i].get("SensorLeftBorder");
        rw2 rw2Var4 = (rw2) mapArr[i].get("SensorBottomBorder");
        rw2 rw2Var5 = (rw2) mapArr[i].get("SensorRightBorder");
        if (rw2Var != null) {
            int i2 = rw2Var.a;
            ByteOrder byteOrder = this.h;
            if (i2 == 5) {
                tw2[] tw2VarArr = (tw2[]) rw2Var.h(byteOrder);
                if (tw2VarArr == null || tw2VarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(tw2VarArr));
                    return;
                } else {
                    rw2VarD = rw2.c(new tw2[]{tw2VarArr[0]}, this.h);
                    rw2VarD2 = rw2.c(new tw2[]{tw2VarArr[1]}, this.h);
                }
            } else {
                int[] iArr = (int[]) rw2Var.h(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                rw2VarD = rw2.d(iArr[0], this.h);
                rw2VarD2 = rw2.d(iArr[1], this.h);
            }
            mapArr[i].put("ImageWidth", rw2VarD);
            mapArr[i].put("ImageLength", rw2VarD2);
            return;
        }
        if (rw2Var2 != null && rw2Var3 != null && rw2Var4 != null && rw2Var5 != null) {
            int iF = rw2Var2.f(this.h);
            int iF2 = rw2Var4.f(this.h);
            int iF3 = rw2Var5.f(this.h);
            int iF4 = rw2Var3.f(this.h);
            if (iF2 <= iF || iF3 <= iF4) {
                return;
            }
            rw2 rw2VarD3 = rw2.d(iF2 - iF, this.h);
            rw2 rw2VarD4 = rw2.d(iF3 - iF4, this.h);
            mapArr[i].put("ImageLength", rw2VarD3);
            mapArr[i].put("ImageWidth", rw2VarD4);
            return;
        }
        rw2 rw2Var6 = (rw2) mapArr[i].get("ImageLength");
        rw2 rw2Var7 = (rw2) mapArr[i].get("ImageWidth");
        if (rw2Var6 == null || rw2Var7 == null) {
            rw2 rw2Var8 = (rw2) mapArr[i].get("JPEGInterchangeFormat");
            rw2 rw2Var9 = (rw2) mapArr[i].get("JPEGInterchangeFormatLength");
            if (rw2Var8 == null || rw2Var9 == null) {
                return;
            }
            int iF5 = rw2Var8.f(this.h);
            int iF6 = rw2Var8.f(this.h);
            uw2Var.h(iF5);
            byte[] bArr = new byte[iF6];
            uw2Var.readFully(bArr);
            f(new qw2(bArr), iF5, i);
        }
    }

    public final void z() throws Throwable {
        x(0, 5);
        x(0, 4);
        x(5, 4);
        HashMap[] mapArr = this.f;
        rw2 rw2Var = (rw2) mapArr[1].get("PixelXDimension");
        rw2 rw2Var2 = (rw2) mapArr[1].get("PixelYDimension");
        if (rw2Var != null && rw2Var2 != null) {
            mapArr[0].put("ImageWidth", rw2Var);
            mapArr[0].put("ImageLength", rw2Var2);
        }
        if (mapArr[4].isEmpty() && p(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!p(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        v(0, "ThumbnailOrientation", "Orientation");
        v(0, "ThumbnailImageLength", "ImageLength");
        v(0, "ThumbnailImageWidth", "ImageWidth");
        v(5, "ThumbnailOrientation", "Orientation");
        v(5, "ThumbnailImageLength", "ImageLength");
        v(5, "ThumbnailImageWidth", "ImageWidth");
        v(4, "Orientation", "ThumbnailOrientation");
        v(4, "ImageLength", "ThumbnailImageLength");
        v(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
