package enums;

import java.util.HashMap;
import java.util.Map;

public enum PackageClass {
    // java.lang
    INTEGER("java.lang.Integer"),
    INT("java.lang.Integer"),
    SHORT("java.lang.Short"),
    SMALLINT("java.lang.Short"),
    BYTE("java.lang.Byte"),
    TINYINT("java.lang.Byte"),
    LONG("java.lang.Long"),
    BIGINT("java.lang.Long"),
    FLOAT("java.lang.Float"),
    REAL("java.lang.Float"),
    DOUBLE("java.lang.Double"),
    DOUBLE_PRECISION("java.lang.Double"),
    BOOLEAN("java.lang.Boolean"),
    BOOL("java.lang.Boolean"),
    BIT("java.lang.Boolean"),
    STRING("java.lang.String"),
    OBJECT("java.lang.Object"),

    // java.math
    BIGDECIMAL("java.math.BigDecimal"),

    // java.time
    LOCALDATE("java.time.LocalDate"),
    LOCALTIME("java.time.LocalTime"),
    LOCALDATETIME("java.time.LocalDateTime"),
    OFFSETDATETIME("java.time.OffsetDateTime"),
    DURATION("java.time.Duration"),

    // java.util
    UUID("java.util.UUID"),
    LIST("java.util.List"),
    MAP("java.util.Map"),

    // files and others
    BYTE_ARRAY("byte[]");


    private final String fullQualifiedName;

    private static final Map<String, PackageClass> LOOKUP = new HashMap<>();

    static {
        for (PackageClass type : values()) {
            LOOKUP.put(type.name(), type);
        }
    }

    PackageClass(String fullQualifiedName) {
        this.fullQualifiedName = fullQualifiedName;
    }

    /**
     * Returns the package using the variable type for example : Integer returns java.lang.Integer
     */
    public String getSimpleName() {
        return fullQualifiedName;
    }

    public static String getPackageByClass(String item){
        if(item == null) return "";
        PackageClass name = LOOKUP.get(item);
        return name != null ? name.getSimpleName() : "";
    }
}
